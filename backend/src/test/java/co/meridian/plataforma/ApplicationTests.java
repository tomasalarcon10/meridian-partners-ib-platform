package co.meridian.plataforma;

import co.meridian.plataforma.dto.*;
import co.meridian.plataforma.exception.BusinessException;
import co.meridian.plataforma.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ApplicationTests {
    @Autowired MockMvc mvc;
    @Autowired ClienteService clienteService;
    @Autowired MandatoService mandatoService;
    @Autowired HitoService hitoService;
    @Autowired ValoracionService valoracionService;
    @Autowired EscenarioService escenarioService;
    @Autowired EmpresaComparableService empresaComparableService;
    @Autowired ContraparteService contraparteService;
    @Autowired InteraccionService interaccionService;
    @Autowired CarpetaService carpetaService;
    @Autowired DocumentoService documentoService;
    @Autowired AccesoDocumentoService accesoDocumentoService;
    @Autowired BanqueroService banqueroService;
    @Autowired AsignacionService asignacionService;
    @Autowired RegistroHorasService registroHorasService;

    @Test
    void everyResourceListsReportsAndCalculates() throws Exception {
        mvc.perform(get("/api/clientes")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/clientes/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/clientes/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/mandatos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/mandatos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/mandatos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/hitos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/hitos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/hitos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/valoraciones")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/valoraciones/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/valoraciones/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/escenarios")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/escenarios/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/escenarios/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/comparables")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/comparables/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/comparables/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/contrapartes")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/contrapartes/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/contrapartes/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/interacciones")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/interacciones/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/interacciones/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/carpetas")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/carpetas/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/carpetas/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/documentos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/documentos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/documentos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/accesos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/accesos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/accesos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/banqueros")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/banqueros/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/banqueros/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/asignaciones")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/asignaciones/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/asignaciones/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/registros-horas")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/registros-horas/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/registros-horas/1/calc")).andExpect(status().isOk());
    }

    @Test
    void enumeratedValuesAreValidated() {
        assertThrows(BusinessException.class, () -> {
            ClienteDTO d = clienteService.findById(1L);
            d.setPais("valor-invalido");
            clienteService.update(1L, d);
        });
    }

    @Test
    void staleVersionIsRejected() {
        ClienteDTO d = clienteService.findById(1L);
        d.setVersion(99L);
        assertThrows(RuntimeException.class, () -> clienteService.update(1L, d));
    }

    @Test
    void b2BuyerThatIsAClientIsAConflict() {
        ContraparteDTO c = new ContraparteDTO();
        c.setMandatoId(1L);
        c.setNombre(clienteService.findById(1L).getRazonSocial());
        c.setTipo("estratégico");
        c.setPais("Colombia");
        c.setPrioridad("alta");
        assertEquals("B2", assertThrows(BusinessException.class, () -> contraparteService.create(c)).getCodigo());
    }

    @Test
    void b3PublishingNeedsADirector() {
        ValoracionDTO v = new ValoracionDTO();
        v.setMandatoId(1L);
        v.setMetodologia("DCF");
        v.setWacc(new BigDecimal("0.12"));
        v.setG(new BigDecimal("0.03"));
        v.setPublicada(true);
        v.setRevisadaPor("Daniela Castro");
        assertEquals("B3", assertThrows(BusinessException.class, () -> valoracionService.create(v)).getCodigo());
        v.setRevisadaPor("Ana María Lozano");
        assertNotNull(valoracionService.create(v).getId());
    }

    @Test
    void b4WaccMustExceedG() {
        ValoracionDTO v = new ValoracionDTO();
        v.setMandatoId(1L);
        v.setMetodologia("DCF");
        v.setWacc(new BigDecimal("0.03"));
        v.setG(new BigDecimal("0.04"));
        v.setPublicada(false);
        assertEquals("B4", assertThrows(BusinessException.class, () -> valoracionService.create(v)).getCodigo());
    }

    @Test
    void b5NoNdaNoDataRoom() {
        AccesoDocumentoDTO a = new AccesoDocumentoDTO();
        a.setDocumentoId(1L);
        a.setContraparte("Comprador sin NDA");
        a.setFecha(LocalDateTime.now());
        a.setAccion("apertura");
        a.setSegundos(30);
        assertEquals("B5", assertThrows(BusinessException.class, () -> accesoDocumentoService.create(a)).getCodigo());
    }

    @Test
    void b9AnalystMaxFourMandates() {
        BanqueroDTO b = new BanqueroDTO();
        b.setNombre("Analista nuevo");
        b.setCargo("analista");
        Long id = banqueroService.create(b).getId();
        for (int i = 0; i < 4; i++) {
            AsignacionDTO a = new AsignacionDTO();
            a.setBanqueroId(id);
            a.setMandato("Proyecto " + i);
            a.setEstado("activa");
            a.setHorasPresupuestadas(100);
            asignacionService.create(a);
        }
        AsignacionDTO quinta = new AsignacionDTO();
        quinta.setBanqueroId(id);
        quinta.setMandato("Proyecto 5");
        quinta.setEstado("activa");
        assertEquals("B9", assertThrows(BusinessException.class, () -> asignacionService.create(quinta)).getCodigo());
    }
}
