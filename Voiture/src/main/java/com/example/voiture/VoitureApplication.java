package com.example.voiture;

import com.example.voiture.entities.Car;
import com.example.voiture.repositories.CarRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@EnableDiscoveryClient   // pour Eureka
public class VoitureApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoitureApplication.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(5000);
        requestFactory.setReadTimeout(5000);

        RestTemplate restTemplate = new RestTemplate();
        restTemplate.setRequestFactory(requestFactory);
        return restTemplate;
    }

    // ⚡ Insertion de données de test au démarrage
    @Bean
    CommandLineRunner commandLineRunner(CarRepository carRepository) {
        return args -> {
            // Utilisation du constructeur (Solution 1) ou Builder (Solution 2)
            // Assurez-vous que l'ordre des arguments correspond à votre constructeur Car
            carRepository.save(new Car(null, "Toyota", "A-2536", "Yaris", 1L));
            carRepository.save(new Car(null, "Renault", "B-6548", "Clio", 2L));
            carRepository.save(new Car(null, "Ford", "C-9874", "Fiesta", 1L));

            System.out.println("Données insérées avec succès !");
        };
    }
}
