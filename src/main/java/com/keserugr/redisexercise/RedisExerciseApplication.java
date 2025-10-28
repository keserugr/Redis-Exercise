package com.keserugr.redisexercise;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class RedisExerciseApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisExerciseApplication.class, args);
	}

}
