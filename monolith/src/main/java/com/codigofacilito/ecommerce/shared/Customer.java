package com.codigofacilito.ecommerce.shared;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entidad Customer del monolito — pertenece al dominio Users.
 *
 * ⚠️ ANTIPATRÓN: OrderService accede a CustomerRepository directamente
 * (ver OrderService.java línea ~40). En el diseño de microservicios correcto,
 * Orders BC nunca tocaría la tabla de clientes — solo recibiría el
 * customerId como referencia externa.
 */
@Entity
@Table(name = "customers")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    private String id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    private String phone;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
