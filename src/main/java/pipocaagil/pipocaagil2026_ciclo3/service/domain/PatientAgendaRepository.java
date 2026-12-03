package pipocaagil.pipocaagil2026_ciclo3.service.domain;

import java.util.List;
import java.util.UUID;

public interface PatientAgendaRepository {

    List<PatientAgenda> findPatientAgenda(UUID patientId);

}
