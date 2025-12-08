package org.example.springwithgraphql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class SpringWithGraphqlApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringWithGraphqlApplication.class, args);
    }

}
