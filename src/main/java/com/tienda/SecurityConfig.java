package com.tienda;
import com.tienda.domain.Ruta;
import com.tienda.service.RutaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean public SecurityFilterChain securityFilterChain(HttpSecurity http,@Lazy RutaService rutas) throws Exception{
  var lista=rutas.getRutas();
  http.authorizeHttpRequests(auth->{
   auth.requestMatchers("/","/login","/acceso_denegado","/fav/**","/css/**","/js/**","/img/**","/audios/**","/videos/**","/uploads/**","/webjars/**","/consultas/**").permitAll();
   for(Ruta r:lista){if(r.isRequiereRol()&&r.getRol()!=null)auth.requestMatchers(r.getRuta()).hasRole(r.getRol().getRol());else auth.requestMatchers(r.getRuta()).permitAll();}
   auth.anyRequest().authenticated();
  }).formLogin(f->f.loginPage("/login").loginProcessingUrl("/login").defaultSuccessUrl("/",true).failureUrl("/login?error=true").permitAll())
    .logout(l->l.logoutUrl("/logout").logoutSuccessUrl("/login?logout=true").invalidateHttpSession(true).deleteCookies("JSESSIONID").permitAll())
    .exceptionHandling(e->e.accessDeniedPage("/acceso_denegado"));
  return http.build();
 }
 @Bean public PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Autowired public void configure(AuthenticationManagerBuilder b,@Lazy PasswordEncoder p,@Lazy UserDetailsService u) throws Exception{b.userDetailsService(u).passwordEncoder(p);}
}