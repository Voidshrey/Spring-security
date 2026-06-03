package com.springRest.demo.configration;

import com.springRest.demo.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.aspectj.EnableSpringConfigured;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableSpringConfigured
public class SpringSecurityConfig {


    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    public SpringSecurityConfig(UserDetailsService userDetailsService, JwtService jwtService) {
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }


    @Bean
    public JwtFilter jwtFilter() {
        // Pass the interface bean down if your filter needs it
        return new JwtFilter(jwtService,userDetailsService);
    }

    @Bean
    public FilterRegistrationBean<jakarta.servlet.Filter> tenantFilterRegistration() {
        FilterRegistrationBean<jakarta.servlet.Filter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(jwtFilter());
        registrationBean.setEnabled(false); // Prevents duplicate container execution
        return registrationBean;
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){

        httpSecurity.csrf(AbstractHttpConfigurer::disable);
        httpSecurity.authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
                authorizationManagerRequestMatcherRegistry.requestMatchers("/user/register", "/user/login").permitAll());
        httpSecurity.authorizeHttpRequests(AbstractRequestMatcherRegistry ->AbstractRequestMatcherRegistry.anyRequest().authenticated());
        httpSecurity.formLogin(AbstractHttpConfigurer::disable);
       // httpSecurity.httpBasic(Customizer.withDefaults());
        httpSecurity.sessionManagement(Customizer ->Customizer.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        httpSecurity.addFilterBefore(jwtFilter(), UsernamePasswordAuthenticationFilter.class);
       return httpSecurity.build();
    }



//    @Bean
//   public UserDetailsService userDetailsService(){
//        UserDetails admin = User.builder()
//                .username("sgaaj")
//                .password("12345").roles("ADMIN").build();
//
//        return new InMemoryUserDetailsManager(admin);
//    }

    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(userDetailsService);
        //this is for plain password
       // authenticationProvider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
        authenticationProvider.setPasswordEncoder(new BCryptPasswordEncoder(10));
        return authenticationProvider;
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration){

        return configuration.getAuthenticationManager();
    }
}
