package com.microservices.pedido.repository;

import com.microservices.pedido.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository  extends JpaRepository<Pedido, Long> {
}
