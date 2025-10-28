package com.keserugr.redisexercise.service;

import com.keserugr.redisexercise.domain.Car;
import com.keserugr.redisexercise.repository.CarRepository;
import com.keserugr.redisexercise.service.dto.CarDTO;
import com.keserugr.redisexercise.service.mapper.CarMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CarService {

    private final CarMapper carMapper;
    private final CarRepository carRepository;
    private final Logger log = LoggerFactory.getLogger(CarService.class);


    public CarDTO save(CarDTO carDTO) {
        log.debug("Request to save Car : {}", carDTO);
       return carMapper.toDto(carRepository.save(carMapper.toEntity(carDTO)));
    }

    @CacheEvict(value = "cars", allEntries = true)
    @CachePut(value = "car", key = "#carDTO.id")
    public CarDTO update(CarDTO carDTO) {
        log.debug("Request to update Car : {}", carDTO);
        Car car = carRepository.findById(carDTO.getId())
                .orElseThrow(()->new EntityNotFoundException("Car entity not found"));
        log.debug("Car : {}", car);
        return carMapper.toDto(carRepository.save(car));
    }

    @Cacheable(value = "car", key = "#id")
    public CarDTO getCarById(Long id) {
        log.info("Getting car by id: {}", id);
        Car car = carRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        return carMapper.toDto(car);
    }

    @Cacheable(value = "cars")
    public Page<CarDTO> getAllCars(Pageable pageable) {
        log.info("Getting all cars");
        return carRepository.findAll(pageable).map(carMapper::toDto);
    }

    @Caching(evict = {
            @CacheEvict(value = "cars"),
            @CacheEvict(value = "car", key = "#id")
    })
    public void deleteCar(Long id) {
        log.debug("Request to delete Car : {}", id);
        carRepository.deleteById(id);
    }
}
