package com.lino.gestioncomptebe.repositories;

import com.lino.gestioncomptebe.entities.Payment;
import com.lino.gestioncomptebe.entities.PaymentStatus;
import com.lino.gestioncomptebe.entities.PaymentType;
import com.lino.gestioncomptebe.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
    List<Payment> findByStudentCode(String code);
    List<Payment> findByStatus(PaymentStatus status);
    List<Payment> findByType(PaymentType type);
}
