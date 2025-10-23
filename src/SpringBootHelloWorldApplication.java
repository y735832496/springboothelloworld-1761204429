import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
@EnableWebMvc
public class SpringBootHelloWorldApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootHelloWorldApplication.class, args);
    }

    @Bean
    public WebMvcConfigurer configurer() {
        return new WebMvcConfigurer() {
            // Custom configuration if needed
        };
    }
}

@RestController
class HelloWorldController {

    /**
     * Returns a simple 'Hello, World!' message.
     *
     * @return A string with the message 'Hello, World!'
     */
    @GetMapping("/hello-world")
    public String getHelloWorld() {
        return "Hello, World!";
    }
}