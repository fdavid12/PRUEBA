package co.edu.udec.empresadeseguros.domain.model;

public class Ajustador {
    private final Long id;
    private final String nombreCompleto;
    private final String especializacion;
    private final String telefono;
    private final String email;

    public Ajustador(Long id, String nombreCompleto, String especializacion, String telefono, String email) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.especializacion = especializacion;
        this.telefono = telefono;
        this.email = email;
    }

    public Long getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getEspecializacion() { return especializacion; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
}