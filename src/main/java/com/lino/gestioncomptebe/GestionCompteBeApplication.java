package com.lino.gestioncomptebe;

import com.lino.gestioncomptebe.entities.Payment;
import com.lino.gestioncomptebe.entities.PaymentStatus;
import com.lino.gestioncomptebe.entities.PaymentType;
import com.lino.gestioncomptebe.entities.Student;
import com.lino.gestioncomptebe.repositories.PaymentRepository;
import com.lino.gestioncomptebe.repositories.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Random;
import java.util.UUID;

@SpringBootApplication
public class GestionCompteBeApplication implements CommandLineRunner {

    private PaymentRepository paymentRepository;
    private StudentRepository studentRepository;

    public GestionCompteBeApplication(PaymentRepository paymentRepository, StudentRepository studentRepository) {
        this.paymentRepository = paymentRepository;
        this.studentRepository = studentRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(GestionCompteBeApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        studentRepository.save(Student.builder().id(UUID.randomUUID().toString()).firstName("Alain")
                                                .lastName("Momo").code("112233").programId("SSID").build());

        studentRepository.save(Student.builder().id(UUID.randomUUID().toString()).firstName("Gaelle Flore")
                                                .lastName("Njango Chimeu").code("225544").programId("OSS").build());

        studentRepository.save(Student.builder().id(UUID.randomUUID().toString()).firstName("Maeva Chloe")
                                                .lastName("Njombie").code("559933").programId("ITAL").build());

        studentRepository.save(Student.builder().id(UUID.randomUUID().toString()).firstName("Grace Maelys")
                                                .lastName("Dongmo Kana").code("668899").programId("CANA").build());

        studentRepository.save(Student.builder().id(UUID.randomUUID().toString()).firstName("Joyce Ivana")
                                                .lastName("Momo Njango").code("425226").programId("MILAN").build());

        studentRepository.save(Student.builder().id(UUID.randomUUID().toString()).firstName("Ange")
                                                .lastName("Kana Njango").code("268556").programId("VIGEVA1").build());
        PaymentType[] paymentTypes = PaymentType.values();
        Random random = new Random();
        studentRepository.findAll().forEach(st -> {
            int index = random.nextInt(paymentTypes.length);
            for(int i=1;i<=5;i++){
                Payment payment = Payment.builder().amount(1000+(int)(Math.random()*20000))
                                                   .type(paymentTypes[index])
                                                           .status(PaymentStatus.CREATED)
                                                                   .date(LocalDate.now())
                                                                           .student(st).
                                                                               build();
                paymentRepository.save(payment);
            }
        });
    }
}
