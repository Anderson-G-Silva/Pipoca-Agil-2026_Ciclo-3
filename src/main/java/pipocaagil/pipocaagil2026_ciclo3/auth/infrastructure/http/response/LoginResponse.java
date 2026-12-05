package pipocaagil.pipocaagil2026_ciclo3.auth.infrastructure.http.response;

import pipocaagil.pipocaagil2026_ciclo3.auth.domain.UserType;

import java.util.UUID;

public record LoginResponse(
        UUID id,
        String userName,
        String email,
        UserType userType,
        UUID patientId
) {}