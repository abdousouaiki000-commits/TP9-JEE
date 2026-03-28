package SecurityDemoApp.web;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Indique que cette classe expose des endpoints REST
public class HomeController {

    /**
     * 🏠 Page d'accueil
     * Accessible uniquement après authentification (login obligatoire)
     */
    @GetMapping("/")
    public String home() {
        return "Page d'accueil accessible après connexion.";
    }

    /**
     * 👤 Dashboard utilisateur
     * Accessible aux rôles USER et ADMIN
     */
    @GetMapping("/user/dashboard")
    public String userDashboard() {
        return "Espace utilisateur - accessible aux rôles USER et ADMIN.";
    }

    /**
     * 👑 Dashboard administrateur
     * Accessible uniquement au rôle ADMIN
     */
    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "Espace administrateur - réservé au rôle ADMIN.";
    }
}