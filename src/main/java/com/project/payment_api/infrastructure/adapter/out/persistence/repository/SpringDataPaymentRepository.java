package com.project.payment_api.infrastructure.adapter.out.persistence.repository;

import com.project.payment_api.infrastructure.adapter.out.persistence.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataPaymentRepository //Spring Data reduce boilerplate
        extends JpaRepository<PaymentEntity, String> {
}


//esto ya existe del JpaRepository:
//save(entity)
//findById(id)
//findAll()
//deleteById(id)
//existsById(id)