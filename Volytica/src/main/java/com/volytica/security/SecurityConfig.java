package com.volytica.security;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.ldap.authentication.ad.ActiveDirectoryLdapAuthenticationProvider;

@Configuration
@EnableWebSecurity(debug = true)
@EnableGlobalMethodSecurity(securedEnabled = true)
public class SecurityConfig extends WebSecurityConfigurerAdapter {
	
	private String domain = "csfire.net";
	
	private String ldapProvider = "ldap://csfire.net:389/";
	
	@Autowired
	private CustomAuthenticationSuccessHandler authHandler;

	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Bean
	public ActiveDirectoryLdapAuthenticationProvider activeDirectoryLdapAuthenticationProvider(){
		ActiveDirectoryLdapAuthenticationProvider ldap = new ActiveDirectoryLdapAuthenticationProvider(domain, ldapProvider);

		return ldap;
	}
	
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http
			.authorizeRequests()
				.anyRequest().fullyAuthenticated()
				.and()
			.formLogin()
			.loginPage("/UserLogin")
    		.loginProcessingUrl("/AuthenticateUser")
    		.defaultSuccessUrl("/")
    		.successHandler(authHandler)
    		.permitAll()
    		.and()
    		.logout()
    		.permitAll()
    			.and().
    		csrf().disable();
	}
}
