package com.lino.gestioncomptebe.controllers;

import com.lino.gestioncomptebe.dtos.NewPaymentDTO;
import com.lino.gestioncomptebe.entities.Payment;
import com.lino.gestioncomptebe.entities.PaymentStatus;
import com.lino.gestioncomptebe.entities.PaymentType;
import com.lino.gestioncomptebe.entities.Student;
import com.lino.gestioncomptebe.repositories.PaymentRepository;
import com.lino.gestioncomptebe.repositories.StudentRepository;
import com.lino.gestioncomptebe.services.PaymentAndStudentServiceImpl;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping()
public class PaymentAndStudentRestController {

    private PaymentRepository paymentRepository;
    private StudentRepository studentRepository;
    private PaymentAndStudentServiceImpl paymentAndStudentServiceImpl;

    public PaymentAndStudentRestController(PaymentRepository paymentRepository, PaymentAndStudentServiceImpl paymentAndStudentServiceImpl, StudentRepository studentRepository) {
        this.paymentRepository = paymentRepository;
        this.paymentAndStudentServiceImpl = paymentAndStudentServiceImpl;
        this.studentRepository = studentRepository;
    }

    @GetMapping(value = "/payments")
    List<Payment> allPayment(){
        return paymentRepository.findAll();
    }

    @GetMapping(value="/student/{code}/payment")
    List<Payment> paymentsByStudent(@PathVariable String code){
       return paymentRepository.findByStudentCode(code);
    }

    @GetMapping(value="/payment/{id}")
    Payment getPaymentById(@PathVariable("id") Long paymentId){
        return paymentRepository.findById(paymentId).get();
    }

    @GetMapping(value="/payments/byStatus")
    List<Payment> paymentsByStatus(@RequestParam PaymentStatus status){
        return paymentRepository.findByStatus(status);
    }

    @GetMapping(value="/payments/byType")
    List<Payment> paymentsByType(@RequestParam PaymentType type){
        return paymentRepository.findByType(type);
    }

    @GetMapping(value="/students")
    List<Student> allStudents(){
        return studentRepository.findAll();
    }

    @GetMapping(value="/students/code")
    Student getStudentByCode(@RequestParam String codeStudent){
        return studentRepository.findByCode(codeStudent);
    }

    @GetMapping(value="/studentsByProgramId")
    List<Student> getStudentsByProgramId(@RequestParam String progId){
        return studentRepository.findByProgramId(progId);
    }

    @PutMapping(value="/payments/{id}")
    Payment updatePayment(@RequestParam PaymentStatus paymentStatus,@PathVariable("id") Long paymentId){
        return paymentAndStudentServiceImpl.updatePayment(paymentStatus,paymentId);
    }

    @PostMapping(path = "/payments", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Payment onSavePayment(@RequestParam("file") MultipartFile file, NewPaymentDTO newPaymentDTO) throws IOException {
        return paymentAndStudentServiceImpl.savePayment(file, newPaymentDTO);
    }

    //Methode qui permet de lire un fichier
    @GetMapping(path = "/paymentFile/{paymentId}", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] getPaymentFile(@PathVariable Long paymentId) throws IOException {
      return paymentAndStudentServiceImpl.getPaymentFile(paymentId);
    }
}
