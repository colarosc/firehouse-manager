package com.volytica.security;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.ldap.authentication.ad.ActiveDirectoryLdapAuthenticationProvider;
import org.springframework.security.ldap.userdetails.UserDetailsContextMapper;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(securedEnabled = true)
public class SecurityConfig extends WebSecurityConfigurerAdapter {
	
	@Autowired
	private CustomAuthenticationSuccessHandler authHandler;

	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Bean
	@Profile("!local-login")
	public ActiveDirectoryLdapAuthenticationProvider activeDirectoryLdapAuthenticationProvider(
			@Value("${FHM_AD_DOMAIN}") String domain,
			@Value("${FHM_LDAP_URL}") String ldapProvider) {
		ActiveDirectoryLdapAuthenticationProvider ldap = new ActiveDirectoryLdapAuthenticationProvider(domain, ldapProvider);
		ldap.setUserDetailsContextMapper(userDetailsContextMapper());

		return ldap;
	}
	
	@Bean
	public UserDetailsContextMapper userDetailsContextMapper() {
	     return new CustomUserDetailsContextMapper();
	}
	
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http
			.authorizeRequests()
				.anyRequest().fullyAuthenticated()
				.and()
			.formLogin()
			.failureUrl("/UserLogin?error=1")
			.loginPage("/UserLogin")
    		.loginProcessingUrl("/AuthenticateUser")
    		.defaultSuccessUrl("/")
    		.successHandler(authHandler)
    		.permitAll()
    		.and()
    		.logout()
    		.and().
    		csrf().disable()
    		;
	}
}
