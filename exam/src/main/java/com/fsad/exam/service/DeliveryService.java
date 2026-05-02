package com.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fsad.exam.entity.Delivery;
import com.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepository repo;

    public Delivery addDelivery(Delivery d)
    {
        if(d.getDeliveryId() == 0)
        {
            throw new RuntimeException("Delivery ID must not be null");
        }
        return repo.save(d);
    }

    public void deleteDelivery(int id)
    {
        if(!repo.existsById(id))
        {
            throw new RuntimeException("Delivery not found");
        }
        repo.deleteById(id);
    }
}