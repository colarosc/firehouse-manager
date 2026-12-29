package com.volytica.security;

import static org.junit.Assert.*;

import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.UUID;
import org.junit.Test;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.volytica.model.storedprocedure.*;
import com.volytica.model.table.User;
import com.volytica.user.service.UserService;

public class LocalLoginTest {
    private static final String URL = LocalLoginProvider.URL;

    @Test
    public void credentialsPrecedeStationLookup() {
        String password = UUID.randomUUID().toString();
        String hash = new BCryptPasswordEncoder(12).encode(password);
        UserService users = (UserService) Proxy.newProxyInstance(UserService.class.getClassLoader(),
            new Class<?>[]{UserService.class}, (proxy, method, args) -> {
                if ("getUserDetails".equals(method.getName())) {
                    assertEquals("developer", args[0]);
                    UserGetUserDetails details = new UserGetUserDetails();
                    details.setUserID(4);
                    details.setDefaultStationId(9);
                    return details;
                }
                assertEquals("getUserPermissions", method.getName());
                assertArrayEquals(new Object[]{4, 9}, args);
                UserGetUserPermissions permission = new UserGetUserPermissions();
                permission.setPermissionName("ROLE_STAFF_READ");
                return Collections.singletonList(permission);
            });
        assertThrows(IllegalStateException.class, () -> new LocalLoginProvider(users, hash, URL, "other"));
        assertThrows(IllegalStateException.class, () -> new LocalLoginProvider(users, hash, "other", URL));
        assertThrows(IllegalStateException.class, () -> new LocalLoginProvider(users, "", URL, URL));
        String populated = LocalLoginProvider.POPULATED_URL;
        String original = URL.replace("FirehouseManager_Dev;", "FirehouseManager;");
        assertThrows(IllegalStateException.class, () -> new LocalLoginProvider(users, hash, original, original));
        assertThrows(IllegalStateException.class, () -> new LocalLoginProvider(users, hash, populated, URL));
        assertNotNull(new LocalLoginProvider(users, hash, populated, populated));
        LocalLoginProvider provider = new LocalLoginProvider(users, hash, URL, URL);
        assertThrows(BadCredentialsException.class, () -> provider.authenticate(
                new UsernamePasswordAuthenticationToken("developer", password + "x")));
        assertThrows(BadCredentialsException.class, () -> provider.authenticate(
                new UsernamePasswordAuthenticationToken("admin", password)));
        Authentication result = provider.authenticate(new UsernamePasswordAuthenticationToken("developer", password));
        assertTrue(result.isAuthenticated());
        assertNull(result.getCredentials());
        assertEquals(Integer.valueOf(9), ((User) result.getPrincipal()).getDefaultStation());
        assertEquals("[ROLE_STAFF_READ]", result.getAuthorities().toString());
    }

    @Test
    public void emptySandboxDisplaysZeroTotals() {
        LoginStatistics stats = new LoginStatistics();
        assertEquals("0", stats.getIncidentCount());
        assertEquals("0", stats.getStaffMemberResponses());
    }
}
