package com.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.fsad.exam.entity.Delivery;
import com.fsad.exam.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController 
{
    @Autowired
    private DeliveryService service;

    @PostMapping("/add")
    public Delivery addDelivery(@RequestBody Delivery d)
    {
        return service.addDelivery(d);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDelivery(@PathVariable int id)
    {
        service.deleteDelivery(id);
        return "Delivery Deleted Successfully";
    }
}