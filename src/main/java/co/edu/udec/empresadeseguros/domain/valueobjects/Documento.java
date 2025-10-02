package co.edu.udec.empresadeseguros.domain.valueobjects;

public record Documento(String numero) {
    public Documento {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Documento no puede ser vacío");
        }
    }
}
