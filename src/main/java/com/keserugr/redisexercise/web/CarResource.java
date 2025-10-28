package com.keserugr.redisexercise.web;

import com.keserugr.redisexercise.service.dto.CarDTO;
import com.keserugr.redisexercise.service.CarService;
import com.keserugr.redisexercise.util.HeaderUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springdoc.core.annotations.ParameterObject;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.net.URISyntaxException;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/cars")
public class CarResource {

    @Value("${spring.application.name}")
    private String applicationName;

    private final Logger log = LoggerFactory.getLogger(CarResource.class);
    private final CarService carService;

    @PostMapping
    public ResponseEntity<CarDTO> create(@RequestBody CarDTO car) throws URISyntaxException {
        log.debug("REST request to save Car : {}", car);
        CarDTO result = carService.save(car);
        return ResponseEntity
                .created(new URI("/api/doctor/" + result.getId()))
                .headers(HeaderUtil.createAlert(applicationName, "A car has been created." + result.id.toString(), result.id.toString()))
                .body(result);
    }

    @PutMapping
    public ResponseEntity<CarDTO> update(@RequestBody CarDTO car) throws URISyntaxException {
        log.debug("REST request to update Car : {}", car);
        CarDTO result = carService.update(car);
        return ResponseEntity.ok(result);
    }

    @GetMapping
    public ResponseEntity<Page<CarDTO>> getAllCars(
            @Parameter(description = "Pagination & sorting") @ParameterObject Pageable pageable) {
        log.debug("REST request to get a page of Cars");
        return ResponseEntity.ok(carService.getAllCars(pageable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.debug("REST request to get Car : {}", id);
        carService.deleteCar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarDTO> get(@PathVariable Long id) {
        log.debug("REST request to get Car : {}", id);
        carService.getCarById(id);
        return ResponseEntity.ok(carService.getCarById(id));
    }
}
