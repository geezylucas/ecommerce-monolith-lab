package com.codigofacilito.ecommerce.users;

import com.codigofacilito.ecommerce.shared.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio de Clientes — pertenece al dominio Users.
 *
 * ⚠️ ANTIPATRÓN: Inyectado en OrderService directamente.
 * En microservicios, Orders BC nunca accedería a la base de datos
 * de Users — solo enviaría el customerId y el User Service
 * validaría la existencia por su cuenta.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, String> {
    Optional<Customer> findByEmail(String email);
}
