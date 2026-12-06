package com.medicore.hospital.model;

import jakarta.persistence.*;

@Entity
@Table(name="doctors")
public class Doctor {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String fullName;
    private String specialty;
    private String department;
    private String phone;
    private String email;
    private String availability;
    private Integer experienceYears;

    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getSpecialty(){return specialty;} public void setSpecialty(String v){specialty=v;}
    public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getAvailability(){return availability;} public void setAvailability(String v){availability=v;}
    public Integer getExperienceYears(){return experienceYears;} public void setExperienceYears(Integer v){experienceYears=v;}
}
