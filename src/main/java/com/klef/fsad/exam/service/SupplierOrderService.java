package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;

@Service
public class SupplierOrderService
{
    @Autowired
    private SupplierOrderRepository repository;

    // Add SupplierOrder
    public SupplierOrder addSupplierOrder(SupplierOrder order)
    {
        return repository.save(order);
    }

    // GET operation - fetch all
    public List<SupplierOrder> getAllOrders()
    {
        return repository.findAll();
    }
}