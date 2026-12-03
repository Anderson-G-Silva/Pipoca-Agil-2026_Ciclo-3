package pipocaagil.pipocaagil2026_ciclo3.service.infrastructure.http;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pipocaagil.pipocaagil2026_ciclo3.auth.infrastructure.security.AuthenticatedUserProvider;
import pipocaagil.pipocaagil2026_ciclo3.service.application.PatientAgendaUseCase;
import pipocaagil.pipocaagil2026_ciclo3.service.domain.PatientAgenda;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/service")
public class ServiceController {
    private final PatientAgendaUseCase patientAgendaUseCase;
    private final AuthenticatedUserProvider authenticatedUser;

    public ServiceController(PatientAgendaUseCase patientAgendaUseCase, AuthenticatedUserProvider authenticatedUser) {
        this.patientAgendaUseCase = patientAgendaUseCase;
        this.authenticatedUser = authenticatedUser;
    }

    @Operation(
            summary = "Busca agenda do paciente",
            description = "Busca agenda do paciente, demonstrando a consulta mais próxima"
    )
    @GetMapping
    @PreAuthorize("hasAnyRole('PATIENT', 'COMPANION')")
    public List<PatientAgenda> patientAgenda() {
        UUID patienteId = authenticatedUser.getCurrentPatientId();
        return patientAgendaUseCase.execute(patienteId).stream().findFirst().stream().toList();

    }



}
