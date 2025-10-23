import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@SpringBootApplication(scanBasePackages = {"com.example.SpringBootHelloWorld"})
@RestController
@RequestMapping("/api")
public class HelloWorldController {

    /**
     * Main method to start the application.
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        SpringApplication.run(HelloWorldController.class, args);
    }

    /**
     * Endpoint to return a 'Hello, World!' message.
     * @return A string with the message 'Hello, World!'
     */
    @GetMapping("/hello-world")
    public String getHelloWorld() {
        return "Hello, World!";
    }
}