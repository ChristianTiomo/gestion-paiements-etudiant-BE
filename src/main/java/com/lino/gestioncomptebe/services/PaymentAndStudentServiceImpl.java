package com.lino.gestioncomptebe.services;

import com.lino.gestioncomptebe.dtos.NewPaymentDTO;
import com.lino.gestioncomptebe.entities.Payment;
import com.lino.gestioncomptebe.entities.PaymentStatus;
import com.lino.gestioncomptebe.entities.PaymentType;
import com.lino.gestioncomptebe.entities.Student;
import com.lino.gestioncomptebe.repositories.PaymentRepository;
import com.lino.gestioncomptebe.repositories.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.UUID;

@Service
@Transactional
public class PaymentAndStudentServiceImpl implements PaymentAndStudentService {

    private PaymentRepository paymentRepository;
    private StudentRepository studentRepository;

    public PaymentAndStudentServiceImpl(PaymentRepository paymentRepository, StudentRepository studentRepository) {
        this.paymentRepository = paymentRepository;
        this.studentRepository = studentRepository;
    }
   public Payment updatePayment(PaymentStatus paymentStatus,Long paymentId){
        Payment payment = paymentRepository.findById(paymentId).get();
        payment.setStatus(paymentStatus);
        return paymentRepository.save(payment);
    }
   public Payment savePayment(MultipartFile file, NewPaymentDTO newPaymentDTO) throws IOException {

        // Creer le chemin ou notre fichier sera stoké
        Path folderPath = Paths.get("user.home", "payments-file"); //user.home=C:\Users\lino\Desktop\

        // Si ce le chemin du dossier n'existe pas alors il faudra le creer
        if(!Files.exists(folderPath)){
            Files.createDirectories(folderPath);
        }
        // Creer un fichier avec un nom unique
        String fileName = UUID.randomUUID().toString();
        Path filePath = Paths.get("user.home", "payments-file", fileName+".pdf");
        Files.copy(file.getInputStream(), filePath);
        Student student = studentRepository.findByCode(newPaymentDTO.getStudentCode());
        Payment payment =Payment.builder()
                                .amount(newPaymentDTO.getAmount())
                                .type(newPaymentDTO.getType())
                                .status(newPaymentDTO.getStatus())
                                .student(student)
                                .date(newPaymentDTO.getDate())
                                .build();
        return paymentRepository.save(payment);
    }

    public byte[] getPaymentFile(Long paymentId) throws IOException {
        Payment payment = paymentRepository.findById(paymentId).get();
        return Files.readAllBytes(Path.of(URI.create(payment.getFile())));
    }
}
