package com.example.midterm_cinema.backend;

import com.example.midterm_cinema.backend.config.HibernateUtil;
import com.example.midterm_cinema.backend.entity.User;
import org.hibernate.Session;
import org.springframework.context.annotation.*;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.http.HttpMethod;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration @EnableMethodSecurity
public class BackendSecurity {
    @Bean PasswordEncoder passwordEncoder(){
        return new PasswordEncoder() {
            public String encode(CharSequence raw) {
                return com.example.midterm_cinema.backend.security.PasswordUtil.hash(raw.toString());
            }
            public boolean matches(CharSequence raw,String encoded) {
                return com.example.midterm_cinema.backend.security.PasswordUtil.verify(raw.toString(),encoded);
            }
        };
    }

    @Bean UserDetailsService cinemaUsers(){
        return username->{
            try(Session s=HibernateUtil.getSessionFactory().openSession()){
                User u=s.createQuery("from User where username=:name",User.class).setParameter("name",username).uniqueResult();
                if (u==null) throw new UsernameNotFoundException("Unknown account");
                return org.springframework.security.core.userdetails.User.
                        withUsername(u.getUsername()).
                        password(u.getPasswordHash()).
                        roles(u.getRole().name())
                        .build();
            }
        };
    }

    @Bean SecurityFilterChain cinemaFilter(HttpSecurity http)throws Exception{
        return http.csrf(c->c.disable())
                .authorizeHttpRequests(a->a.requestMatchers(
                        "/api/auth/login",
                                "/api/auth/signup",
                                "/error")
                        .permitAll()
                        .requestMatchers(HttpMethod.GET,
                                "/api/movies",
                                "/api/movies/**",
                                "/api/rooms/*/seats",
                                "/api/screenings/*/seats",
                                "/api/screenings/*/reserved-seats")
                        .permitAll()
                        .anyRequest()
                        .authenticated())
                .httpBasic(Customizer.withDefaults())
                .build();
    }
}



