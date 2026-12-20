package co.meridian.plataforma.exception;

import org.springframework.context.MessageSource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** Turns exceptions into JSON errors with Spanish messages (MensajesEs). */
@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Locale ES = Locale.forLanguageTag("es");
    private final MessageSource messages;

    public GlobalExceptionHandler(MessageSource messages) {
        this.messages = messages;
    }

    private ResponseEntity<Map<String, Object>> body(HttpStatus st, String codigo, String mensaje) {
        Map<String, Object> b = new LinkedHashMap<>();
        b.put("fecha", LocalDateTime.now().toString());
        b.put("estado", st.value());
        b.put("codigo", codigo);
        b.put("mensaje", mensaje);
        return ResponseEntity.status(st).body(b);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String, Object>> negocio(BusinessException ex) {
        return body(HttpStatus.UNPROCESSABLE_ENTITY, ex.getCodigo(), messages.getMessage(ex.getCodigo(), ex.getArgs(), ex.getCodigo(), ES));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String, Object>> noEncontrado(NotFoundException ex) {
        return body(HttpStatus.NOT_FOUND, "NO_ENCONTRADO", messages.getMessage("NO_ENCONTRADO", new Object[]{ex.getMessage()}, ES));
    }

    @ExceptionHandler({ConflictException.class, ObjectOptimisticLockingFailureException.class})
    public ResponseEntity<Map<String, Object>> version(RuntimeException ex) {
        return body(HttpStatus.CONFLICT, "VERSION", messages.getMessage("VERSION", null, ES));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> integridad(DataIntegrityViolationException ex) {
        return body(HttpStatus.CONFLICT, "INTEGRIDAD", messages.getMessage("INTEGRIDAD", null, ES));
    }
}
