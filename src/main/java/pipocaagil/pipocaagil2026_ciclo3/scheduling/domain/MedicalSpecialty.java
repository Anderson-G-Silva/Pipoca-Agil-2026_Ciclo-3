package pipocaagil.pipocaagil2026_ciclo3.scheduling.domain;

import lombok.Getter;

import java.util.List;

@Getter
public enum MedicalSpecialty {
    GERIATRA (List.of(
            "Leve a lista de medicamentos em uso",
            "Venha acompanhado, se possível",
            "Traga exames recentes")),
    PEDIATRA (List.of(
            "Leve a carteira de vacinação",
            "Informe o peso e a altura mais recentes"
    )),
    CARDIOLOGISTA(List.of(
            "Traga eletrocardiogramas e exames anteriores",
            "Informe os medicamentos em uso"
    ));

    private List<String> guidelines;
    MedicalSpecialty (List<String> guidelines) {
        this.guidelines = guidelines;
    }
}
