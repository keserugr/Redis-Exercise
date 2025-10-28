package com.keserugr.redisexercise.service.mapper;

import com.keserugr.redisexercise.domain.Car;
import com.keserugr.redisexercise.service.dto.CarDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CarMapper {

    public Car toEntity(CarDTO carDTO);

    public CarDTO toDto(Car car);
}
