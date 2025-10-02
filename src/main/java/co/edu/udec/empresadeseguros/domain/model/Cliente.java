package co.edu.udec.empresadeseguros.domain.model;

import co.edu.udec.empresadeseguros.domain.valueobjects.Email;
import co.edu.udec.empresadeseguros.domain.valueobjects.Documento;
import co.edu.udec.empresadeseguros.domain.exceptions.ClienteException;

import java.time.LocalDate;
import java.util.Objects;

public class Cliente {
    private final Long id;
    private final Documento documento;
    private String nombreCompleto;
    private String telefono;
    private Email email;
    private String direccion;
    private LocalDate fechaNacimiento;

    public Cliente(Long id, Documento documento, String nombreCompleto, String telefono, Email email, String direccion, LocalDate fechaNacimiento) {
        if (documento == null) throw new ClienteException("Documento no puede ser nulo");
        if (nombreCompleto == null || nombreCompleto.isBlank()) throw new ClienteException("Nombre inválido");
        this.id = id;
        this.documento = documento;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
    }

    public void actualizarContacto(String telefono, Email email) {
        if (telefono == null && email == null) throw new ClienteException("Al menos un contacto debe ser proporcionado");
        if (telefono != null && telefono.isBlank()) throw new ClienteException("Teléfono inválido");
        this.telefono = telefono != null ? telefono : this.telefono;
        this.email = email != null ? email : this.email;
    }

    public Long getId() { return id; }
    public Documento getDocumento() { return documento; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getTelefono() { return telefono; }
    public Email getEmail() { return email; }
    public String getDireccion() { return direccion; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
}