package co.meridian.plataforma.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;
import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Map;

/** Builds the PDF reports (record sheets, receipts, statements) with OpenPDF. */
@Service
public class PdfService {
    private static final Color BRAND = new Color(20, 33, 61);

    public byte[] ficha(String titulo, Map<String, Object> datos) {
        try {
            return build(titulo, datos);
        } catch (Exception ex) {
            throw new IllegalStateException("No se pudo generar el PDF", ex);
        }
    }

    private byte[] build(String titulo, Map<String, Object> datos) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document doc = new Document(PageSize.LETTER, 50, 50, 50, 50);
        PdfWriter.getInstance(doc, out);
        doc.open();
        Font h = new Font(Font.HELVETICA, 18, Font.BOLD, BRAND);
        Font small = new Font(Font.HELVETICA, 9, Font.NORMAL, Color.GRAY);
        doc.add(new Paragraph("Meridian Partners", h));
        doc.add(new Paragraph(titulo + " · generado " + LocalDateTime.now().withNano(0), small));
        doc.add(new Paragraph(" "));
        PdfPTable t = new PdfPTable(new float[]{2, 3});
        t.setWidthPercentage(100);
        NumberFormat cop = NumberFormat.getNumberInstance(Locale.forLanguageTag("es-CO"));
        for (Map.Entry<String, Object> en : datos.entrySet()) {
            PdfPCell k = new PdfPCell(new Phrase(en.getKey(), new Font(Font.HELVETICA, 10, Font.BOLD)));
            k.setBackgroundColor(new Color(240, 243, 247));
            k.setPadding(5);
            Object v = en.getValue();
            String s = v == null ? "-" : (v instanceof BigDecimal b ? cop.format(b) : v.toString());
            PdfPCell c = new PdfPCell(new Phrase(s, new Font(Font.HELVETICA, 10)));
            c.setPadding(5);
            t.addCell(k);
            t.addCell(c);
        }
        doc.add(t);
        doc.add(new Paragraph(" "));
        doc.add(new Paragraph("Documento generado por la plataforma. Verificación: " + Integer.toHexString(datos.hashCode()).toUpperCase(), small));
        doc.close();
        return out.toByteArray();
    }
}
