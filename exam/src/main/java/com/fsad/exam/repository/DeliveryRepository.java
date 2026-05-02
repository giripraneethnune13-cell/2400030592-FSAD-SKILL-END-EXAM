package com.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fsad.exam.entity.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer> 
{
}