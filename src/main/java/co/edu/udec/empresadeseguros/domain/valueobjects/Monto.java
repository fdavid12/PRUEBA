package co.edu.udec.empresadeseguros.domain.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record Monto(BigDecimal value) {
    public Monto {
        if (value == null || value.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Monto inválido");
        }
    }
}