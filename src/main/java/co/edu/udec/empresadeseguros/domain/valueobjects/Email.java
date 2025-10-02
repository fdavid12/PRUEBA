package co.edu.udec.empresadeseguros.domain.valueobjects;

import java.util.Objects;

public record Email(String value) {
    public Email {
        if (value == null || value.isBlank() || !value.contains("@")) {
            throw new IllegalArgumentException("Email no puede ser vacío y debe contener @");
        }
    }

    @Override
    public String toString() {
        return value;
    }
}