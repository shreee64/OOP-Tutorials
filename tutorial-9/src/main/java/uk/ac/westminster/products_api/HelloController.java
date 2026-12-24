package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
public class HelloController {

    @Operation(summary = "Get a hello message")
    @GetMapping("/hello")
    public String hello(){
        return "Hello from Spring Boots!";
    }

    @Operation(summary = "Get the API status")
    @GetMapping("/status")
    public String status(){
        return "API running -" + LocalDate.now().toString();
    }

    @Operation(summary = "Get a goodbye message")
    @GetMapping("/goodbye")
    public String goodbye(){
        return "Goodbye from Spring Boot!";
    }
}
