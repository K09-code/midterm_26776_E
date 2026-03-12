package auca.ac.rw.hostelAllocation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String welcome() {
        return "Welcome to Hostel Allocation System!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is running successfully!";
    }
}
