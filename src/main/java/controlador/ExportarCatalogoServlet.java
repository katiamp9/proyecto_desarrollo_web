package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import modelo.Articulo;

@WebServlet(name = "ExportarCatalogoServlet", urlPatterns = {"/exportarCatalogo"})
public class ExportarCatalogoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/csv; charset=UTF-8");
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setHeader("Content-Disposition", "attachment; filename=\"catalogo_softwlearn.csv\"");

        try (PrintWriter out = response.getWriter()) {
            // BOM UTF-8 para que Excel/LibreOffice muestren bien acentos y la letra ñ
            out.write('\uFEFF');

            // Encabezados del CSV
            out.println("Clave,Nombre,Marca,Fecha de salida,Tipo,Precio,Existencia,Requisitos HW,Requisitos SW,Descripcion");

            Articulo oArticulo = new Articulo();
            Articulo[] lista = oArticulo.buscarTodos();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            if (lista != null) {
                for (Articulo art : lista) {
                    if (art.getBajaLogica() == 0) {
                        String fecha = (art.getFechaSalida() != null) ? sdf.format(art.getFechaSalida()) : "";
                        out.printf(java.util.Locale.US, "%s,%s,%s,%s,%s,%.2f,%d,%s,%s,%s%n",
                                escaparCsv(art.getClave()),
                                escaparCsv(art.getNombre()),
                                escaparCsv(art.getMarca()),
                                escaparCsv(fecha),
                                escaparCsv(art.getTipo()),
                                art.getPrecio(),
                                art.getExistencia(),
                                escaparCsv(art.getRequisitosHW()),
                                escaparCsv(art.getRequisitosSW()),
                                escaparCsv(art.getDescripcion())
                        );
                    }
                }
            }
        } catch (Exception e) {
            throw new ServletException("Error al exportar el catálogo a CSV", e);
        }
    }

    /**
     * Escapa comillas dobles, comas y saltos de línea según el estándar CSV (RFC 4180).
     */
    public static String escaparCsv(String valor) {
        if (valor == null) {
            return "";
        }
        String limpio = valor.replace("\r\n", " ").replace("\n", " ").replace("\r", " ").trim();
        if (limpio.contains(",") || limpio.contains("\"")) {
            return "\"" + limpio.replace("\"", "\"\"") + "\"";
        }
        return limpio;
    }
}
