package com.volytica.security;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserPermissions;
import com.volytica.model.table.User;
import com.volytica.user.service.UserService;

// Only copied to the disposable Tomcat instance by dev/local-login.ps1.
@Component
@Profile("local-login")
public final class LocalLoginProvider implements AuthenticationProvider {
    static final String URL = "jdbc:sqlserver://127.0.0.1:1433;databaseName=FirehouseManager_Dev;"
            + "encrypt=true;trustServerCertificate=true";
    static final String POPULATED_URL = URL.replace("FirehouseManager_Dev;", "FirehouseManager_DevData;");
    private static final String NAME = "developer";
    private final UserService users;
    private final String hash;

    public LocalLoginProvider(UserService users, @Value("${FHM_LOCAL_HASH}") String hash,
            @Value("${FHM_DB_URL}") String database, @Value("${FHM_REPORT_DB_URL}") String reports) {
        if ((!URL.equals(database) && !POPULATED_URL.equals(database)) || !database.equals(reports)
                || !hash.matches("[$]2a[$]12[$][./A-Za-z0-9]{53}")) {
            throw new IllegalStateException("Local login requires the sandbox and a valid password hash");
        }
        this.users = users;
        this.hash = hash;
    }

    @Override
    public boolean supports(Class<?> type) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(type);
    }

    @Override
    public Authentication authenticate(Authentication request) {
        Object password = request.getCredentials();
        if (!NAME.equals(request.getName()) || !(password instanceof String)
                || !validLength((String) password)
                || !new BCryptPasswordEncoder().matches((String) password, hash)) {
            throw new BadCredentialsException("Invalid local login");
        }
        UserGetUserDetails details = users.getUserDetails(NAME);
        if (details == null || details.getUserID() <= 0 || details.getDefaultStationId() <= 0) {
            throw new BadCredentialsException("Missing local user or station");
        }
        List<SimpleGrantedAuthority> roles = new ArrayList<>();
        for (UserGetUserPermissions permission :
                users.getUserPermissions(details.getUserID(), details.getDefaultStationId())) {
            roles.add(new SimpleGrantedAuthority(permission.getPermissionName()));
        }
        if (roles.isEmpty()) {
            throw new BadCredentialsException("No local station permissions");
        }
        User user = new User();
        user.setUsername(NAME);
        user.setExternalId("developer@local.invalid");
        user.setUserId(details.getUserID());
        user.setDefaultStation(details.getDefaultStationId());
        user.setAuthorities(roles);
        return new UsernamePasswordAuthenticationToken(user, null, roles);
    }

    private static boolean validLength(String password) {
        return password.length() >= 12 && !password.trim().isEmpty()
                && password.getBytes(StandardCharsets.UTF_8).length <= 72;
    }

    // The launcher pipes a password here so Tomcat receives only the hash.
    public static void main(String[] args) throws Exception {
        String password = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8)).readLine();
        if (password == null || !validLength(password)) {
            throw new IllegalArgumentException("Use at least 12 characters and at most 72 UTF-8 bytes");
        }
        System.out.println(new BCryptPasswordEncoder(12).encode(password));
    }
}
