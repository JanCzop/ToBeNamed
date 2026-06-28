package jc.tobenamed;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class ToBeNamedApplication {

    public static void main(String[] args) {
        SpringApplication.run(ToBeNamedApplication.class, args);
    }

}
