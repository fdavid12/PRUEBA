package co.edu.udec.empresadeseguros.domain.model;

import co.edu.udec.empresadeseguros.domain.enums.TipoSeguro;
import co.edu.udec.empresadeseguros.domain.enums.EstadoPoliza;
import co.edu.udec.empresadeseguros.domain.valueobjects.Monto;
import co.edu.udec.empresadeseguros.domain.exceptions.DomainException;

import java.time.LocalDate;
import java.util.*;

public class Poliza {
    private final Long id;
    private final String numeroPoliza;
    private final TipoSeguro tipoSeguro;
    private final Cliente cliente;
    private LocalDate fechaInicio;
    private LocalDate fechaVencimiento;
    private Monto montoAsegurado;
    private Monto prima;
    private String periodicidad;
    private EstadoPoliza estado;

    private final Map<Long, Monto> coberturas = new HashMap<>();

    public Poliza(Long id, String numeroPoliza, TipoSeguro tipoSeguro, Cliente cliente, LocalDate fechaInicio, LocalDate fechaVencimiento, Monto montoAsegurado, Monto prima, String periodicidad) {
        if (numeroPoliza == null || numeroPoliza.isBlank()) throw new DomainException("Número de póliza inválido");
        if (cliente == null) throw new DomainException("La póliza debe pertenecer a un cliente");
        this.id = id;
        this.numeroPoliza = numeroPoliza;
        this.tipoSeguro = tipoSeguro;
        this.cliente = cliente;
        this.fechaInicio = fechaInicio;
        this.fechaVencimiento = fechaVencimiento;
        this.montoAsegurado = montoAsegurado;
        this.prima = prima;
        this.periodicidad = periodicidad;
        this.estado = EstadoPoliza.ACTIVA;
    }

    public void agregarCobertura(Cobertura cobertura, Monto montoContratado) {
        if (cobertura == null) throw new DomainException("Cobertura nula");
        this.coberturas.put(cobertura.getId(), montoContratado);
    }

    public void cancelarPoliza() {
        this.estado = EstadoPoliza.CANCELADA;
    }

    public Long getId() { return id; }
    public String getNumeroPoliza() { return numeroPoliza; }
    public TipoSeguro getTipoSeguro() { return tipoSeguro; }
    public Cliente getCliente() { return cliente; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public Monto getMontoAsegurado() { return montoAsegurado; }
    public Monto getPrima() { return prima; }
    public String getPeriodicidad() { return periodicidad; }
    public EstadoPoliza getEstado() { return estado; }
    public Map<Long, Monto> getCoberturas() { return Collections.unmodifiableMap(coberturas); }
}