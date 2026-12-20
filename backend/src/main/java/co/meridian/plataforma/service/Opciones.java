package co.meridian.plataforma.service;

import co.meridian.plataforma.exception.BusinessException;
import java.util.Arrays;

/** Validates enumerated values (kept as text to stay readable in the database and the API). */
public final class Opciones {
    private Opciones() { }

    public static void validar(String campo, String valor, String... permitidos) {
        if (valor != null && Arrays.stream(permitidos).noneMatch(valor::equals)) {
            throw new BusinessException("OPCION", campo, String.join(", ", permitidos));
        }
    }
}
