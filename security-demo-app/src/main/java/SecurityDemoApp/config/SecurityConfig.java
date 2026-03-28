package SecurityDemoApp.config;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // Classe de configuration Spring
public class SecurityConfig {

    /**
     * 🔐 Définition des utilisateurs en mémoire (InMemory)
     */
    @Bean
    public UserDetailsService userDetailsService() {

        // 👑 Utilisateur ADMIN
        UserDetails admin = User.withUsername("admin")
                .password("{noop}1234") // {noop} = mot de passe non encodé (pour test seulement)
                .roles("ADMIN") // rôle ADMIN
                .build();

        // 👤 Utilisateur simple
        UserDetails user = User.withUsername("user")
                .password("{noop}1111")
                .roles("USER") // rôle USER
                .build();

        // Stockage des utilisateurs en mémoire
        return new InMemoryUserDetailsManager(admin, user);
    }

    /**
     * 🔒 Configuration de la sécurité HTTP
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // 🔐 Gestion des autorisations
                .authorizeHttpRequests(auth -> auth

                        // Accès uniquement pour ADMIN
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // Accès pour USER ou ADMIN
                        .requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")

                        // Toutes les autres requêtes nécessitent une authentification
                        .anyRequest().authenticated()
                )

                // 🧾 Formulaire de login par défaut de Spring
                .formLogin(form -> form
                        .loginPage("/login") // 📌 page personnalisée
                        .permitAll()         // autoriser tout le monde à accéder à /login
                )

                // 🚪 Configuration du logout
                .logout(logout -> logout
                        .permitAll() // tout le monde peut se déconnecter
                );

        return http.build();
    }
}