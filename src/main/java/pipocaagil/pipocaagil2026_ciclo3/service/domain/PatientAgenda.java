package pipocaagil.pipocaagil2026_ciclo3.service.domain;

import pipocaagil.pipocaagil2026_ciclo3.scheduling.domain.MedicalSpecialty;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record PatientAgenda (LocalDate date,
                             LocalTime time,
                             String doctorName,
                             MedicalSpecialty specialty,
                             String patientName,
                             List<String> guidelines){

}
