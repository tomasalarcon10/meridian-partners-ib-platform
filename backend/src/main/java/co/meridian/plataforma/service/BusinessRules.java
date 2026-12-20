package co.meridian.plataforma.service;

import co.meridian.plataforma.exception.BusinessException;
import co.meridian.plataforma.model.*;
import co.meridian.plataforma.repository.*;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

/** Business rules B1..Bn (see docs/business-rules.md) and calculated values of every entity. */
@Component
public class BusinessRules {
    static final BigDecimal CERO = BigDecimal.ZERO;
    private final ClienteRepository clienteRepo;
    private final MandatoRepository mandatoRepo;
    private final HitoRepository hitoRepo;
    private final ValoracionRepository valoracionRepo;
    private final EscenarioRepository escenarioRepo;
    private final EmpresaComparableRepository empresaComparableRepo;
    private final ContraparteRepository contraparteRepo;
    private final InteraccionRepository interaccionRepo;
    private final CarpetaRepository carpetaRepo;
    private final DocumentoRepository documentoRepo;
    private final AccesoDocumentoRepository accesoDocumentoRepo;
    private final BanqueroRepository banqueroRepo;
    private final AsignacionRepository asignacionRepo;
    private final RegistroHorasRepository registroHorasRepo;
    private final ExternalServices ext;

    public BusinessRules(ClienteRepository clienteRepo, MandatoRepository mandatoRepo, HitoRepository hitoRepo, ValoracionRepository valoracionRepo, EscenarioRepository escenarioRepo, EmpresaComparableRepository empresaComparableRepo, ContraparteRepository contraparteRepo, InteraccionRepository interaccionRepo, CarpetaRepository carpetaRepo, DocumentoRepository documentoRepo, AccesoDocumentoRepository accesoDocumentoRepo, BanqueroRepository banqueroRepo, AsignacionRepository asignacionRepo, RegistroHorasRepository registroHorasRepo, ExternalServices ext) {
        this.clienteRepo = clienteRepo;
        this.mandatoRepo = mandatoRepo;
        this.hitoRepo = hitoRepo;
        this.valoracionRepo = valoracionRepo;
        this.escenarioRepo = escenarioRepo;
        this.empresaComparableRepo = empresaComparableRepo;
        this.contraparteRepo = contraparteRepo;
        this.interaccionRepo = interaccionRepo;
        this.carpetaRepo = carpetaRepo;
        this.documentoRepo = documentoRepo;
        this.accesoDocumentoRepo = accesoDocumentoRepo;
        this.banqueroRepo = banqueroRepo;
        this.asignacionRepo = asignacionRepo;
        this.registroHorasRepo = registroHorasRepo;
        this.ext = ext;
    }

    static BigDecimal nz(BigDecimal v) { return v == null ? CERO : v; }
    static BigDecimal pct(BigDecimal a, BigDecimal b) { return b == null || b.signum() == 0 ? CERO : nz(a).multiply(BigDecimal.valueOf(100)).divide(b, 2, RoundingMode.HALF_UP); }
    static void regla(boolean violada, String codigo) { if (violada) throw new BusinessException(codigo); }
    Set<String> etapas(AccesoDocumento e) {
        Mandato man = e.getDocumento().getCarpeta().getMandato();
        Set<String> t = new HashSet<>();
        for (Contraparte c : contraparteRepo.findByMandatoId(man.getId()))
            if (Objects.equals(c.getNombre(), e.getContraparte())) for (Interaccion it : interaccionRepo.findByContraparteId(c.getId())) t.add(it.getTipo());
        return t;
    }

    public void onCliente(Cliente e, boolean nuevo) {

    }
    public void onMandato(Mandato e, boolean nuevo) {
        // B1: No se puede firmar un mandato con coincidencias SARLAFT sin resolver.
        {
            if (!"pitch".equals(e.getEstado()))
                regla(((Number) ext.sarlaft(e.getCliente().getNit()).get("coincidencias")).intValue() > 0 && !Boolean.TRUE.equals(e.getCliente().getCoincidenciasResueltas()), "B1");
        }
    }
    public void onHito(Hito e, boolean nuevo) {

    }
    public void onValoracion(Valoracion e, boolean nuevo) {
        // B3: Una valoración no puede publicarse al cliente sin revisión de un director.
        {
            if (Boolean.TRUE.equals(e.getPublicada()))
                regla(banqueroRepo.findAll().stream().noneMatch(b -> Objects.equals(b.getNombre(), e.getRevisadaPor()) && ("director".equals(b.getCargo()) || "socio".equals(b.getCargo()))), "B3");
        }
        // B4: Un WACC menor o igual a g bloquea el cálculo del DCF.
        {
            regla("DCF".equals(e.getMetodologia()) && e.getWacc() != null && e.getG() != null && e.getWacc().compareTo(e.getG()) <= 0, "B4");
        }
    }
    public void onEscenario(Escenario e, boolean nuevo) {

    }
    public void onEmpresaComparable(EmpresaComparable e, boolean nuevo) {

    }
    public void onContraparte(Contraparte e, boolean nuevo) {
        // B2: La firma no puede representar al vendedor y a un comprador en el mismo deal (conflicto de interés).
        {
            regla(clienteRepo.findAll().stream().anyMatch(c -> Objects.equals(c.getRazonSocial(), e.getNombre())), "B2");
        }
    }
    public void onInteraccion(Interaccion e, boolean nuevo) {
        // B6: Una LOI por debajo del piso del rango de valoración no puede aceptarse sin aprobación del comité.
        {
            if ("LOI".equals(e.getTipo()) && "aceptada".equals(e.getEstado()) && !Boolean.TRUE.equals(e.getAprobadaComite())) {
                BigDecimal piso = null;
                for (Valoracion v : valoracionRepo.findByMandatoId(e.getContraparte().getMandato().getId()))
                    for (Escenario s : escenarioRepo.findByValoracionId(v.getId())) if (piso == null || nz(s.getValorEmpresa()).compareTo(piso) < 0) piso = nz(s.getValorEmpresa());
                regla(piso != null && nz(e.getPrecioMax()).compareTo(piso) < 0, "B6");
            }
        }
    }
    public void onCarpeta(Carpeta e, boolean nuevo) {

    }
    public void onDocumento(Documento e, boolean nuevo) {

    }
    public void onAccesoDocumento(AccesoDocumento e, boolean nuevo) {
        // B5: Una contraparte sin NDA firmado no puede ver nada distinto al teaser.
        {
            regla(!etapas(e).contains("NDA firmado"), "B5");
        }
        // B7: Un documento restringido solo lo ven contrapartes en etapa LOI.
        {
            regla("restringido".equals(e.getDocumento().getNivel()) && !etapas(e).contains("LOI"), "B7");
        }
        // B8: Todo documento descargado lleva una marca de agua con el nombre de quien lo descargó.
        {
            if ("descarga".equals(e.getAccion())) e.setMarcaAgua("CONFIDENCIAL · " + e.getContraparte() + " · " + LocalDateTime.now().withNano(0));
        }
    }
    public void onBanquero(Banquero e, boolean nuevo) {

    }
    public void onAsignacion(Asignacion e, boolean nuevo) {
        // B9: Un analista no puede tener más de cuatro mandatos activos.
        {
            if (nuevo && "analista".equals(e.getBanquero().getCargo()))
                regla(asignacionRepo.findByBanqueroId(e.getBanquero().getId()).stream().filter(a -> "activa".equals(a.getEstado())).count() >= 4, "B9");
        }
    }
    public void onRegistroHoras(RegistroHoras e, boolean nuevo) {
        // B10: Un mandato de consultoría que supere el 120 % de las horas presupuestadas genera alerta al socio.
        {
            Asignacion a = e.getAsignacion();
            BigDecimal total = registroHorasRepo.findByAsignacionId(a.getId()).stream().filter(r -> !Objects.equals(r.getId(), e.getId())).map(r -> nz(r.getHoras())).reduce(CERO, BigDecimal::add).add(nz(e.getHoras()));
            if (a.getHorasPresupuestadas() != null && total.compareTo(BigDecimal.valueOf(a.getHorasPresupuestadas() * 1.2)) > 0) a.setAlerta(true);
        }
    }

    public Map<String, Object> calcCliente(Cliente e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Mandatos", mandatoRepo.findByClienteId(e.getId()).size());
        m.put("Lista SARLAFT", ext.sarlaft(e.getNit()).get("listas"));
        return m;
    }
    public Map<String, Object> calcMandato(Mandato e) {
        Map<String, Object> m = new LinkedHashMap<>();
        Map<String, Double> prob = Map.of("pitch", 0.10, "firmado", 0.25, "en mercado", 0.40, "en negociación", 0.70, "cerrado", 1.0, "caído", 0.0);
        m.put("Honorario de éxito esperado", nz(e.getValorEmpresaEsperado()).multiply(nz(e.getPorcentajeExito())).multiply(BigDecimal.valueOf(prob.getOrDefault(e.getEstado(), 0.0))).setScale(0, RoundingMode.HALF_UP));
        int contactadas = 0;
        int nda = 0;
        int ioi = 0;
        int loi = 0;
        BigDecimal mejor = CERO;
        for (Contraparte c : contraparteRepo.findByMandatoId(e.getId())) {
            contactadas++;
            Set<String> t = new HashSet<>();
            for (Interaccion it : interaccionRepo.findByContraparteId(c.getId())) {
                t.add(it.getTipo());
                if ("LOI".equals(it.getTipo()) && "vigente".equals(it.getEstado()) && nz(it.getPrecioMax()).compareTo(mejor) > 0) mejor = nz(it.getPrecioMax());
            }
            if (t.contains("NDA firmado")) nda++;
            if (t.contains("IOI")) ioi++;
            if (t.contains("LOI")) loi++;
        }
        m.put("Embudo (contactadas → NDA → IOI → LOI)", contactadas + " → " + nda + " → " + ioi + " → " + loi);
        m.put("Mejor oferta vigente (LOI)", mejor);
        long meses = e.getFechaFirma() == null ? 0 : Math.max(0, ChronoUnit.MONTHS.between(e.getFechaFirma(), LocalDate.now()));
        BigDecimal honorarios = nz(e.getRetainerMensual()).multiply(BigDecimal.valueOf(meses)).add("cerrado".equals(e.getEstado()) ? nz(e.getValorEmpresaEsperado()).multiply(nz(e.getPorcentajeExito())) : CERO);
        BigDecimal costo = CERO;
        for (Banquero b : banqueroRepo.findAll())
            for (Asignacion a : asignacionRepo.findByBanqueroId(b.getId()))
                if (Objects.equals(a.getMandato(), e.getNombreClave()))
                    for (RegistroHoras r : registroHorasRepo.findByAsignacionId(a.getId())) costo = costo.add(nz(r.getHoras()).multiply(nz(b.getTarifaHora())));
        m.put("Honorarios causados", honorarios.setScale(0, RoundingMode.HALF_UP));
        m.put("Costo de horas del equipo", costo.setScale(0, RoundingMode.HALF_UP));
        m.put("Rentabilidad del mandato", honorarios.subtract(costo).setScale(0, RoundingMode.HALF_UP));
        return m;
    }
    public Map<String, Object> calcHito(Hito e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcValoracion(Valoracion e) {
        Map<String, Object> m = new LinkedHashMap<>();
        BigDecimal min = null;
        BigDecimal max = null;
        for (Escenario s : escenarioRepo.findByValoracionId(e.getId())) {
            BigDecimal v = nz(s.getValorEmpresa());
            if (min == null || v.compareTo(min) < 0) min = v;
            if (max == null || v.compareTo(max) > 0) max = v;
        }
        m.put("Rango consolidado de escenarios", min == null ? "-" : min.setScale(0, RoundingMode.HALF_UP).toPlainString() + " – " + max.setScale(0, RoundingMode.HALF_UP).toPlainString());
        if (e.getWacc() != null && e.getG() != null && e.getWacc().compareTo(e.getG()) > 0) {
            BigDecimal fcf = nz(e.getEbitdaBase()).multiply(BigDecimal.ONE.add(nz(e.getCrecimiento()))).multiply(new BigDecimal("0.60"));
            m.put("Valor DCF (Gordon, conversión de caja 60 %)", fcf.divide(e.getWacc().subtract(e.getG()), 0, RoundingMode.HALF_UP));
        }
        List<BigDecimal> mult = empresaComparableRepo.findByValoracionId(e.getId()).stream().map(c -> nz(c.getEvEbitda())).sorted().toList();
        if (!mult.isEmpty()) {
            m.put("Múltiplo mediano EV/EBITDA de comparables", mult.get(mult.size() / 2));
            m.put("Valor por comparables", nz(e.getEbitdaBase()).multiply(mult.get(mult.size() / 2)).setScale(0, RoundingMode.HALF_UP));
        }
        return m;
    }
    public Map<String, Object> calcEscenario(Escenario e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcEmpresaComparable(EmpresaComparable e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcContraparte(Contraparte e) {
        Map<String, Object> m = new LinkedHashMap<>();
        int accesos = 0;
        long segundos = 0;
        for (Carpeta ca : carpetaRepo.findByMandatoId(e.getMandato().getId()))
            for (Documento d : documentoRepo.findByCarpetaId(ca.getId()))
                for (AccesoDocumento a : accesoDocumentoRepo.findByDocumentoId(d.getId()))
                    if (Objects.equals(a.getContraparte(), e.getNombre())) {
                        accesos++;
                        segundos += a.getSegundos() == null ? 0 : a.getSegundos();
                    }
        String etapa = "contactada";
        for (Interaccion it : interaccionRepo.findByContraparteId(e.getId())) etapa = it.getTipo();
        m.put("Última etapa", etapa);
        m.put("Accesos al data room", accesos);
        m.put("Minutos de lectura", segundos / 60);
        m.put("Interés", accesos == 0 ? "bajo" : (segundos > 1800 ? "alto" : "medio"));
        return m;
    }
    public Map<String, Object> calcInteraccion(Interaccion e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcCarpeta(Carpeta e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcDocumento(Documento e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Accesos registrados", accesoDocumentoRepo.findByDocumentoId(e.getId()).size());
        return m;
    }
    public Map<String, Object> calcAccesoDocumento(AccesoDocumento e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcBanquero(Banquero e) {
        Map<String, Object> m = new LinkedHashMap<>();
        List<Asignacion> as = asignacionRepo.findByBanqueroId(e.getId());
        BigDecimal horas = CERO;
        for (Asignacion a : as) for (RegistroHoras r : registroHorasRepo.findByAsignacionId(a.getId())) horas = horas.add(nz(r.getHoras()));
        m.put("Mandatos activos", as.stream().filter(a -> "activa".equals(a.getEstado())).count());
        m.put("Horas registradas", horas);
        return m;
    }
    public Map<String, Object> calcAsignacion(Asignacion e) {
        Map<String, Object> m = new LinkedHashMap<>();
        BigDecimal horas = registroHorasRepo.findByAsignacionId(e.getId()).stream().map(r -> nz(r.getHoras())).reduce(CERO, BigDecimal::add);
        m.put("Horas registradas", horas);
        m.put("Uso del presupuesto de horas (%)", pct(horas, e.getHorasPresupuestadas() == null ? null : BigDecimal.valueOf(e.getHorasPresupuestadas())));
        return m;
    }
    public Map<String, Object> calcRegistroHoras(RegistroHoras e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
}
