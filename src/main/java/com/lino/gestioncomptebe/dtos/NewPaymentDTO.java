package com.lino.gestioncomptebe.dtos;

import com.lino.gestioncomptebe.entities.PaymentStatus;
import com.lino.gestioncomptebe.entities.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NewPaymentDTO {
    private double amount;
    private PaymentType type;
    private LocalDate date;
    private PaymentStatus status;
    private String studentCode;
}
