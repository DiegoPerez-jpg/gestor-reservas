package com.reservas.Servicios;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import com.reservas.Models.Factura;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

public class FacturaService {

    private static final DateTimeFormatter FECHA_ARCHIVO = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter FECHA_VISUAL = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String CARPETA_DESTINO = "facturas";

    public static boolean generarFacturaPDF(Factura factura) {
        if (factura == null) {
            System.err.println("[Error] Factura nula.");
            return false;
        }

        String rutaReporte = "/com/reservas/reports/factura.jrxml";

        try (InputStream reportStream = FacturaService.class.getResourceAsStream(rutaReporte)) {
            if (reportStream == null) {
                throw new IOException("No se encontró el archivo .jrxml en: " + rutaReporte);
            }

            JasperReport report = JasperCompileManager.compileReport(reportStream);

            NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(new Locale("es", "ES"));

            Map<String, Object> parametros = new HashMap<>();
            parametros.put("nombreHotel", factura.getNombreHotel().toUpperCase()); // Nombre en mayúsculas para el encabezado
            parametros.put("datosHuesped", factura.getDatosHuesped());
            parametros.put("datosHabitacion", factura.getDatosHabitacion());
            
            parametros.put("entrada", factura.getEntrada().format(FECHA_VISUAL));
            parametros.put("salida", factura.getSalida().format(FECHA_VISUAL));
            
            parametros.put("cantidadNoches", factura.getCantidadNoches() + " noches");
            
            parametros.put("precioNoche", formatoMoneda.format(factura.getPrecioNoche()));
            parametros.put("importeTotal", formatoMoneda.format(factura.getImporteTotal()));

            JRBeanCollectionDataSource dataSource =
                    new JRBeanCollectionDataSource(Collections.singletonList(factura));

            JasperPrint jasperPrint = JasperFillManager.fillReport(report, parametros, dataSource);

            File carpeta = new File(CARPETA_DESTINO);
            if (!carpeta.exists() && !carpeta.mkdirs()) {
                throw new IOException("No se pudo crear la carpeta de facturas.");
            }

            String nombreArchivo = String.format("%s-%s-%s.pdf",
                    factura.getNombreHotel().replaceAll("[^a-zA-Z0-9.-]", "_"),
                    factura.getEntrada().format(FECHA_ARCHIVO),
                    factura.getSalida().format(FECHA_ARCHIVO)
            );

            File archivoPDF = new File(carpeta, nombreArchivo);
            JasperExportManager.exportReportToPdfFile(jasperPrint, archivoPDF.getAbsolutePath());

            abrirArchivoDocumento(archivoPDF);

        } catch (JRException | IOException e) {
            System.err.println("[Error] al generar factura atractiva: " + e.getMessage());
            return false;
        }
        return true;
    }

    private static void abrirArchivoDocumento(File archivo) {
        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().open(archivo);
            } catch (IOException e) {
                System.err.println("[Error Sistema] No se pudo abrir el PDF: " + e.getMessage());
            }
        }
    }
}