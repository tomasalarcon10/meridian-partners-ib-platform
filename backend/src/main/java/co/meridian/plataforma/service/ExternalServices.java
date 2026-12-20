package co.meridian.plataforma.service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** Simulated external services (deterministic, no network) so the project runs anywhere. */
@Service
public class ExternalServices {
    static int h(String s) { return Math.abs(s == null ? 0 : s.hashCode()); }

    /** Simulated: restrictive lists (SARLAFT): matches for the company and its partners */
    public Map<String, Object> sarlaft(String nit) {
        Map<String, Object> r = new LinkedHashMap<>();
        int n = h(nit) % 5 == 0 ? 1 : 0;
        r.put("nit", nit);
        r.put("coincidencias", n);
        r.put("listas", n == 0 ? "Sin coincidencias" : "OFAC (homónimo de un socio, por verificar)");
        return r;
    }
}
