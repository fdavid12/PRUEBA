package co.edu.udec.empresadeseguros.domain.exceptions;

public class DomainException extends RuntimeException {
    public DomainException(String message) { 
        super(message); 
    }
}