package com.devsuperior.primeirodesafio.Application;

import com.devsuperior.primeirodesafio.services.Order;
import com.devsuperior.primeirodesafio.services.OrderService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;
import java.util.Scanner;

@SpringBootApplication
public class Program {

	public static void main(String[] args) {

        Locale .setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTRE COM OS DADOS DO PEDIDO: (código, valor básico, porcentagem de desconte)");

        int code = sc.nextInt();
        double basic = sc.nextDouble();
        double dicount = sc.nextDouble();

        Order order = new Order(code, basic, dicount);

        OrderService orderService = new OrderService(order);

        System.out.printf("Pedido código %d\n", code);
        System.out.printf("Valor total: R$%.2f", orderService.total(order));


        SpringApplication.run(Program.class, args);


        sc.close();
	}

}
