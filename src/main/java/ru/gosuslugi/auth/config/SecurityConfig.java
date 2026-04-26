package ru.gosuslugi.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import ru.gosuslugi.auth.security.EsiaAuthFilter;

@Configuration
@EnableConfigurationProperties(EsiaFilterProperties.class)
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            EsiaFilterProperties esiaFilterProperties
    ) throws Exception {
        EsiaAuthFilter esiaAuthFilter = new EsiaAuthFilter(esiaFilterProperties.getExcludeUrls());

        http
                .csrf(csrf -> csrf.disable())
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(esiaFilterProperties.getExcludeUrls().toArray(new String[0])).permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(esiaAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
