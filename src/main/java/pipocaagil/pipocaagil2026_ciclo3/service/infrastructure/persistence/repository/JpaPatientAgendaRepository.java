package pipocaagil.pipocaagil2026_ciclo3.service.infrastructure.persistence.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import pipocaagil.pipocaagil2026_ciclo3.scheduling.domain.MedicalSpecialty;
import pipocaagil.pipocaagil2026_ciclo3.scheduling.infrastructure.persistence.repository.AgendaEntityRepository;
import pipocaagil.pipocaagil2026_ciclo3.service.domain.PatientAgendaRepository;
import pipocaagil.pipocaagil2026_ciclo3.service.domain.PatientAgenda;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Repository("servicePatientAgendaRepository")
public class JpaPatientAgendaRepository implements PatientAgendaRepository {
    private final AgendaEntityRepository agendaEntityRepository;
    private final JdbcTemplate jdbc;

    public JpaPatientAgendaRepository(AgendaEntityRepository agendaEntityRepository, JdbcTemplate jdbc) {
        this.agendaEntityRepository = agendaEntityRepository;
        this.jdbc = jdbc;
    }

    private static final String ZONE = "America/Sao_Paulo";



    private static final String PATIENT_AGENDA = """
    SELECT a.slot_date, 
           a.slot_time, 
           d.name AS doctor_name, 
           d.specialty, 
           p.name AS patient_name
      FROM agenda a
      JOIN doctor d ON d.id = a.doctor_id
      JOIN patient p ON p.id = a.patient_id
    WHERE a.patient_id = ?
      AND ((a.slot_date + a.slot_time) AT TIME ZONE '%s') > now()
    ORDER BY a.slot_date, a.slot_time
    """.formatted(ZONE);


    @Override
    public List<PatientAgenda> findPatientAgenda(UUID patientId) {
        return jdbc.query(PATIENT_AGENDA,  (rs,  i)-> new PatientAgenda(
                rs.getObject("slot_date", LocalDate.class),
                rs.getObject("slot_time", LocalTime.class),
                rs.getString("doctor_name"),
                MedicalSpecialty.valueOf(rs.getString("specialty")),
                rs.getString("patient_name"),
                MedicalSpecialty.valueOf(rs.getString("specialty")).getGuidelines()
        ), patientId.toString());
    }
}
