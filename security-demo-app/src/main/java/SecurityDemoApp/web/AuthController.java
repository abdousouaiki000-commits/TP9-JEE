package SecurityDemoApp.web;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // ⚠️ important pour retourner HTML
public class AuthController {

    /**
     * 🔐 Affiche la page login.html
     */
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // correspond à login.html
    }
}