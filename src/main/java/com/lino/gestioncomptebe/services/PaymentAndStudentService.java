package com.lino.gestioncomptebe.services;

import com.lino.gestioncomptebe.dtos.NewPaymentDTO;
import com.lino.gestioncomptebe.entities.Payment;
import com.lino.gestioncomptebe.entities.PaymentStatus;
import com.lino.gestioncomptebe.entities.PaymentType;
import com.lino.gestioncomptebe.entities.Student;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.UUID;

public interface PaymentAndStudentService {

Payment updatePayment(PaymentStatus status,Long id);

Payment savePayment(MultipartFile file, NewPaymentDTO newPaymentDTO) throws IOException;

byte[] getPaymentFile(Long id) throws IOException;

}
