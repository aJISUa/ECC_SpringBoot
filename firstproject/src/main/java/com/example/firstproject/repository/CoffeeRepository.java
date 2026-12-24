package com.example.firstproject.repository;

import com.example.firstproject.entity.Coffee;
import org.springframework.data.repository.CrudRepository;

// 11장 셀프체크
public interface CoffeeRepository extends CrudRepository<Coffee, Long> {
}
