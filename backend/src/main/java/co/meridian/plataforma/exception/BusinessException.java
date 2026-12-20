package co.meridian.plataforma.exception;

/** A broken business rule; the code (B1..Bn) maps to a message in messages_es.properties. */
public class BusinessException extends RuntimeException {
    private final String codigo;
    private final transient Object[] args;

    public BusinessException(String codigo, Object... args) {
        super(codigo);
        this.codigo = codigo;
        this.args = args;
    }

    public String getCodigo() { return codigo; }
    public Object[] getArgs() { return args; }
}
