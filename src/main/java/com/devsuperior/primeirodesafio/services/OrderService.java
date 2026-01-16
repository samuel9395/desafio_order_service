package com.devsuperior.primeirodesafio.services;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double total(Order order) {

        double discount = (order.getDiscount()/100 * order.basic);
        double basic = order.getBasic();
        double shipment = shippingService.shipment(order);
        double total = (basic+shipment) - discount;
        return total;

    }
}
