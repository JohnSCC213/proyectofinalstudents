package com.universidad.proyecto.util;

import com.universidad.proyecto.model.Student;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;

@Component
public class PDFGeneratorUtil {

    public byte[] generateCertificatePdf(Student student) throws Exception {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
        Font normal = FontFactory.getFont(FontFactory.HELVETICA, 12);

        Paragraph title = new Paragraph("Certificado de Registro", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        document.add(new Paragraph(" "));
        document.add(new Paragraph("Este certificado confirma que el estudiante se encuentra registrado en la base de datos.", normal));
        document.add(new Paragraph(" "));

        document.add(new Paragraph("Nombre: " + student.getFirstName() + " " + student.getLastName(), normal));
        document.add(new Paragraph("Email: " + student.getEmail(), normal));
        document.add(new Paragraph("Programa: " + (student.getProgram() == null ? "-" : student.getProgram()), normal));
        document.add(new Paragraph("Documento: " + (student.getDocumentNumber() == null ? "-" : student.getDocumentNumber()), normal));
        document.add(new Paragraph("Fecha: " + java.time.LocalDate.now().toString(), normal));

        document.close();
        return baos.toByteArray();
    }
}
