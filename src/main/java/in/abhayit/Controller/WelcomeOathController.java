package in.abhayit.Controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeOathController {

    @GetMapping("/")
    public String welcome() {
        return "Welcome to Oath Example";
    }

    @GetMapping("/user")
    public Object user(@AuthenticationPrincipal OAuth2User user) {
        return user.getAttributes();  // GitHub user info
    }
}
