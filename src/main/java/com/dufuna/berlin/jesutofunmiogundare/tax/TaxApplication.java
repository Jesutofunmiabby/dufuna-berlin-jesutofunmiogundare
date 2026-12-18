package com.dufuna.berlin.jesutofunmiogundare.tax;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.annotation.Order;

import java.math.BigDecimal;

/**
 * Starts the tax calculator as a Spring Boot application.
 */
// @SpringBootApplication turns on three things:
//  - auto-configuration (e.g. sees H2 + JPA on the classpath and sets up the database),
//  - component scanning of this package (finds @Service, @Component, repositories),
//  - this class as a configuration class (it can define @Bean methods).
@SpringBootApplication
public class TaxApplication {

    /**
     * Runs the application.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Starts the Spring container, which creates and wires all the beans.
        SpringApplication.run(TaxApplication.class, args);
    }

    // A bean that runs after startup (and after the seeder) and prints examples.
    // Spring injects the service as a method parameter.
    @Bean
    @Order(2)
    CommandLineRunner exampleCalculation(TaxCalculatorService taxCalculatorService) {
        return args -> {
            System.out.println("--- Australian resident tax (progressive) ---");
            String[] incomes = {"18200", "18201", "37000", "90000", "180000", "200000"};
            for (String income : incomes) {
                BigDecimal tax = taxCalculatorService.calculateTax(new BigDecimal(income));
                System.out.printf("Income $%,12.2f  ->  Tax $%,10.2f%n", new BigDecimal(income), tax);
            }
        };
    }
}
