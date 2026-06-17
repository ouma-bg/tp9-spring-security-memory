package ma.fstg.security.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    // Page de login personnalisée
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // Page d'accueil (accessible après connexion)
    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "Page d'accueil accessible après connexion.";
    }

    // Accessible aux rôles USER et ADMIN
    @GetMapping("/user/dashboard")
    @ResponseBody
    public String userDashboard() {
        return "Espace utilisateur - accessible aux rôles USER et ADMIN.";
    }

    // Accessible au rôle ADMIN uniquement
    @GetMapping("/admin/dashboard")
    @ResponseBody
    public String adminDashboard() {
        return "Espace administrateur - réservé au rôle ADMIN.";
    }
}
