package ma.ens.springdocker;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SpringBootApplication
public class SpringDockerApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringDockerApplication.class, args);
    }
}

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private double price;
}

interface ProductRepository extends JpaRepository<Product, Long> {}

@RestController
@RequiredArgsConstructor
class ProductController {
    private final ProductRepository repo;

    @GetMapping("/")
    public String home() {
        return "Spring Boot + Docker + MySQL (TP 15 Jakarta EE)";
    }

    @GetMapping("/api/products")
    public List<Product> all() {
        return repo.findAll();
    }

    @PostMapping("/api/products")
    public Product create(@RequestBody Product p) {
        return repo.save(p);
    }
}
