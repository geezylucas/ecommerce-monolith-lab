package com.codigofacilito.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * eCommerce Monolith — Módulo 3 Lab
 *
 * PROPÓSITO DE ESTE CÓDIGO:
 * Esta aplicación es un monolito INTENCIONAL con problemas de diseño.
 * Tu tarea es analizar el código, identificar los Bounded Contexts,
 * y ver qué antipatrones están presentes antes de la descomposición.
 *
 * Preguntas a responder durante el Ejercicio 1:
 * 1. ¿Cuántos dominios distintos ves en los packages?
 * 2. ¿La clase OrderService depende directamente de repositorios de otros dominios?
 * 3. ¿Qué pasa si el dominio de Inventory tiene un downtime?
 */
@SpringBootApplication
public class EcommerceMonolithApplication {
    public static void main(String[] args) {
        SpringApplication.run(EcommerceMonolithApplication.class, args);
    }
}
