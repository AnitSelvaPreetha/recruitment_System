package com.anit.project.recruitment_management_system.config;

import com.anit.project.recruitment_management_system.service.AppUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
public class WebSecurityConfig {

	private final AppUserDetailsService appUserDetailsService;

	public WebSecurityConfig(AppUserDetailsService appUserDetailsService) {
		this.appUserDetailsService = appUserDetailsService;
	}

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public SessionRegistry sessionRegistry() {
		return new SessionRegistryImpl();
	}

	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider provider =
				new DaoAuthenticationProvider(appUserDetailsService);
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}

	@Bean
	public AuthenticationManager authenticationManager(
			AuthenticationConfiguration configuration) throws Exception {
		return configuration.getAuthenticationManager();
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http
				.csrf(csrf -> csrf.disable())

				.authorizeHttpRequests(auth -> auth
						.requestMatchers(
								"/",
								"/signin",
								"/404",
								"/403",
								"/error-page",
								"/candidate/**",
								"/validate-email",
								"/send-reset-mail",
								"/resend-reset-mail",
								"/validate-reset-token",
								"/reset-password",
								"/connection-timeout-exception",
								"/javascripts/**"
						).permitAll()

						.requestMatchers("/hr/**", "/profile/**")
						.hasAnyAuthority("Junior-HR", "Senior-HR", "Admin", "Default-Admin")

						.requestMatchers("/department/**")
						.hasAnyAuthority("Department-head", "Interviewer")

						.requestMatchers("/department-head/**")
						.hasAnyAuthority("Department-head", "Admin", "Default-Admin")

						.requestMatchers("/admin/**")
						.hasAnyAuthority("Admin", "Default-Admin")

						.requestMatchers("/interviewer/**")
						.hasAnyAuthority(
								"Interviewer",
								"Admin",
								"Department-head",
								"Default-Admin"
						)

						.requestMatchers("/senior-hr/**")
						.hasAnyAuthority(
								"Senior-HR",
								"Admin",
								"Default-Admin"
						)

						.anyRequest().authenticated()
				)

				.formLogin(form -> form
						.loginPage("/signin")
						.loginProcessingUrl("/login")
						.defaultSuccessUrl("/", true)
						.successHandler(myCustomAuthenticationSuccessHandler())
						.permitAll())

				.logout(logout -> logout
						.logoutUrl("/logout")
						.permitAll())

				.rememberMe(remember -> remember
						.key("1122121")
						.rememberMeParameter("remember-me")
						.rememberMeCookieName("remember-me")
						.userDetailsService(appUserDetailsService)
						.tokenValiditySeconds(30 * 24 * 60 * 60))

				.sessionManagement(session -> session
						.maximumSessions(-1)
						.sessionRegistry(sessionRegistry()));

		return http.build();
	}

	@Bean
	public AuthenticationSuccessHandler myCustomAuthenticationSuccessHandler() {
		return new CustomAuthenticationSuccessHandler();
	}

	@Bean
	public WebSecurityCustomizer webSecurityCustomizer() {
		return web -> web.ignoring().requestMatchers(
				"/static/**",
				"/css/**",
				"/js/**",
				"/scss/**",
				"/fonts/**",
				"/images/**",
				"/vendors/**",
				"/javascripts/**"
		);
	}
}