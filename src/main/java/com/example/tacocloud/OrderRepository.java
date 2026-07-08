package com.example.tacocloud;

import org.springframework.data.repository.CrudRepository;

import com.example.tacocloud.TacoOrder;

import java.util.List;

public interface OrderRepository extends CrudRepository<TacoOrder, Long> {
}
