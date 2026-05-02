package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, String> {
    // JpaRepository provides:
    //   save(entity)          → INSERT / UPDATE
    //   findById(id)          → SELECT by PK
    //   findAll()             → SELECT all
    //   deleteById(id)        → DELETE by PK
    //   existsById(id)        → existence check
}
