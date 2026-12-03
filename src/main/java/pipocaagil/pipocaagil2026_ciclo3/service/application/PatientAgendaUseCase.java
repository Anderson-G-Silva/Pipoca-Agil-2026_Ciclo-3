package pipocaagil.pipocaagil2026_ciclo3.service.application;

import org.springframework.stereotype.Service;
import pipocaagil.pipocaagil2026_ciclo3.service.domain.PatientAgendaRepository;
import pipocaagil.pipocaagil2026_ciclo3.service.domain.PatientAgenda;

import java.util.List;
import java.util.UUID;

@Service
public class PatientAgendaUseCase {
    private final PatientAgendaRepository agendaRepository;

    public PatientAgendaUseCase(PatientAgendaRepository agendaRepository) {
        this.agendaRepository = agendaRepository;
    }

    public List<PatientAgenda> execute(UUID patientId) {
        return agendaRepository.findPatientAgenda(patientId);
    }


}
