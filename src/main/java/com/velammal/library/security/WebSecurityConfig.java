package com.velammal.library.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.velammal.library.jwt.AuthEntryPointJwt;
import com.velammal.library.jwt.AuthTokenFilter;
import com.velammal.library.serviceImpl.UserDetailsServiceImpl;

@Configuration // source of bean creation or definition
@EnableMethodSecurity // enables the method level security
public class WebSecurityConfig {

	@Autowired
	UserDetailsServiceImpl userDetailsService; // A service that loads user details from a database

	@Autowired
	private AuthEntryPointJwt unauthorizedHandler; // handles unauthorized access (401)
	
	@Bean
	public AuthTokenFilter authenticationJwtTokenFilter() {
		return new AuthTokenFilter();
	}

	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();

		authProvider.setUserDetailsService(userDetailsService);
		authProvider.setPasswordEncoder(passwordEncoder());

		return authProvider;
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
		return authConfig.getAuthenticationManager();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()) // disable csrf protection
				.exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler)) // handles unauthorized access
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // jwt - based
				.authorizeHttpRequests(auth -> auth.requestMatchers("/api/auth/**").permitAll()
						.requestMatchers("/api/test/**").permitAll()
						.requestMatchers("/login").permitAll()
						.requestMatchers("/WEB-INF/view/user/**").permitAll()
						 .requestMatchers(
					                "/resources/**",
					                "/css/**",
					                "/js/**",
					                "/images/**",
					                "/jquery/**",
					                "/bookDetails"
					            ).permitAll()
					// .requestMatchers("/**").permitAll()
						.anyRequest().authenticated());

		http.authenticationProvider(authenticationProvider());

		http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

}
