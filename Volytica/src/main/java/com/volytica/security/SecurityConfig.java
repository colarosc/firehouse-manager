package com.volytica.security;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.ldap.authentication.ad.ActiveDirectoryLdapAuthenticationProvider;

@Configuration
@EnableWebSecurity(debug = true)
public class SecurityConfig extends WebSecurityConfigurerAdapter {
	
	private String domain = "csfire.net";
	
	private String ldapProvider = "ldap://csfire.net:389/";

	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	/*
	@Autowired
    public void configureGlobalSecurity(AuthenticationManagerBuilder auth) throws Exception {
        auth.inMemoryAuthentication().withUser("bill").password("{noop}abc123").roles("USER");
        auth.inMemoryAuthentication().withUser("admin").password("{noop}admin").roles("ADMIN");
        auth.inMemoryAuthentication().withUser("dba").password("{noop}root123").roles("ADMIN","DBA");//dba have two roles.
    }
	*/
	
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
    		.permitAll()
    		.and()
    		.logout()
    		.permitAll()
    			.and().
    		csrf().disable();
	}
}
