package my.zhamri.mytutorialspringbootcms;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hellostiw2124")
    public String sayHello() {
        return "Hello STIW2124 Web Engineering";
    }
}
