import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.ResponseEntity;

@SpringBootApplication(scanBasePackages = {"com.example.SpringBootHelloWorld"})
public class SpringBootHelloWorldApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringBootHelloWorldApplication.class, args);
    }
}

@RestController
@RequestMapping("/api")
public class HelloWorldController {

    /**
     * Returns a simple 'Hello, World!' message.
     * 
     * @return ResponseEntity containing the greeting message.
     */
    @GetMapping("/hello")
    public ResponseEntity<String> getHelloWorld() {
        try {
            return ResponseEntity.ok("Hello, World!");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error occurred while processing your request.");
        }
    }
}