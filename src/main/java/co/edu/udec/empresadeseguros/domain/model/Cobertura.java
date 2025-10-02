package co.edu.udec.empresadeseguros.domain.model;

import co.edu.udec.empresadeseguros.domain.valueobjects.Monto;
import co.edu.udec.empresadeseguros.domain.enums.TipoSeguro;
import co.edu.udec.empresadeseguros.domain.exceptions.DomainException;

public class Cobertura {
    private final Long id;
    private final String codigo;
    private final String descripcion;
    private final Monto montoMaximo;
    private final TipoSeguro tipoSeguro;

    public Cobertura(Long id, String codigo, String descripcion, Monto montoMaximo, TipoSeguro tipoSeguro) {
        if (codigo == null || codigo.isBlank()) throw new DomainException("Código de cobertura inválido");
        this.id = id;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.montoMaximo = montoMaximo;
        this.tipoSeguro = tipoSeguro;
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    public Monto getMontoMaximo() { return montoMaximo; }
    public TipoSeguro getTipoSeguro() { return tipoSeguro; }
}