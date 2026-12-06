package com.medicore.hospital.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="bills")
public class Bill {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String patientName;
    private String billNumber;
    private Double amount;
    private String paymentStatus = "Pending";
    private LocalDate billDate = LocalDate.now();

    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getPatientName(){return patientName;} public void setPatientName(String v){patientName=v;}
    public String getBillNumber(){return billNumber;} public void setBillNumber(String v){billNumber=v;}
    public Double getAmount(){return amount;} public void setAmount(Double v){amount=v;}
    public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;}
    public LocalDate getBillDate(){return billDate;} public void setBillDate(LocalDate v){billDate=v;}
}
