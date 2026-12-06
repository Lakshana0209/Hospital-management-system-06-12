package com.medicore.hospital.controller;

import com.medicore.hospital.model.*;
import com.medicore.hospital.repository.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@RestController
@RequestMapping("/api")
public class HospitalController {
    private final PatientRepository patients;
    private final DoctorRepository doctors;
    private final AppointmentRepository appointments;
    private final BillRepository bills;

    public HospitalController(PatientRepository p, DoctorRepository d, AppointmentRepository a, BillRepository b) {
        this.patients=p; this.doctors=d; this.appointments=a; this.bills=b;
    }

    @GetMapping("/patients") public List<Patient> getPatients(){return patients.findAll();}
    @PostMapping("/patients") @ResponseStatus(HttpStatus.CREATED)
    public Patient addPatient(@Valid @RequestBody Patient p){return patients.save(p);}

    @GetMapping("/doctors") public List<Doctor> getDoctors(){return doctors.findAll();}
    @PostMapping("/doctors") @ResponseStatus(HttpStatus.CREATED)
    public Doctor addDoctor(@RequestBody Doctor d){return doctors.save(d);}

    @GetMapping("/appointments") public List<Appointment> getAppointments(){return appointments.findAll();}
    @PostMapping("/appointments") @ResponseStatus(HttpStatus.CREATED)
    public Appointment addAppointment(@RequestBody Appointment a){return appointments.save(a);}
    @PatchMapping("/appointments/{id}/status")
    public Appointment updateAppointment(@PathVariable Long id, @RequestParam String status) {
        Appointment a=appointments.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        a.setStatus(status); return appointments.save(a);
    }

    @GetMapping("/bills") public List<Bill> getBills(){return bills.findAll();}
    @PostMapping("/bills") @ResponseStatus(HttpStatus.CREATED)
    public Bill addBill(@RequestBody Bill b){return bills.save(b);}

    @GetMapping("/dashboard")
    public Map<String,Object> dashboard(){
        Map<String,Object> data=new LinkedHashMap<>();
        data.put("patients",patients.count());
        data.put("doctors",doctors.count());
        data.put("appointments",appointments.count());
        data.put("pendingBills",bills.findAll().stream().filter(b -> !"Paid".equalsIgnoreCase(b.getPaymentStatus())).count());
        data.put("recentAppointments",appointments.findAll().stream().sorted(Comparator.comparing(Appointment::getId).reversed()).limit(5).toList());
        return data;
    }
}
