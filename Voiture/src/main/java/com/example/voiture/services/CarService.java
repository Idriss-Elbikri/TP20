package com.example.voiture.services;

import com.example.voiture.entities.Car;
import com.example.voiture.entities.Client;
import com.example.voiture.models.CarResponse;
import com.example.voiture.repositories.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarService {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private RestTemplate restTemplate;

    // URL CORRECTE (celle qui marche dans le navigateur)
    private static final String CLIENT_SERVICE_URL =
            "http://localhost:8888/CLIENT/api/client/{id}";

    public List<CarResponse> findAll() {
        List<Car> cars = carRepository.findAll();

        return cars.stream()
                .map(this::mapToCarResponse)
                .collect(Collectors.toList());
    }

    public CarResponse findById(Long id) throws Exception {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new Exception("Voiture non trouvée avec l'ID: " + id));

        return mapToCarResponse(car);
    }

    private CarResponse mapToCarResponse(Car car) {
        Client client = null;
        try {
            if (car.getClient_id() != null) {
                // on injecte l'id du client dans {id}
                client = restTemplate.getForObject(
                        CLIENT_SERVICE_URL,
                        Client.class,
                        car.getClient_id()
                );
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération du client: " + e.getMessage());
        }

        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .model(car.getModel())
                .matricule(car.getMatricule())
                .client(client)
                .build();
    }
}
