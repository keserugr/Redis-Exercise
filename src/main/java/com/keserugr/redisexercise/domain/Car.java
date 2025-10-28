package com.keserugr.redisexercise.domain;

import com.keserugr.redisexercise.domain.base.EntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Entity
@Table(name = "car")
public class Car extends EntityBase implements Serializable {

    @Column(nullable = false)
    @Size(min = 3, max = 50)
    public String name;

    @Column(nullable = false)
    public String model;

    @Column(nullable = false)
    @Size(min = 3, max = 50)
    public String make;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Car carEntity = (Car) o;
        return Objects.equals(name, carEntity.name) && Objects.equals(model, carEntity.model) && Objects.equals(make, carEntity.make);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name, model, make);
    }
}
