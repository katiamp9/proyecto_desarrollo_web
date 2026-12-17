package controlador;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExportarCatalogoServletTest {

    @Test
    void escaparCsvConNullRetornaCadenaVacia() {
        assertEquals("", ExportarCatalogoServlet.escaparCsv(null));
    }

    @Test
    void escaparCsvConTextoSimpleNoAgregaComillas() {
        assertEquals("Office 2010", ExportarCatalogoServlet.escaparCsv("Office 2010"));
    }

    @Test
    void escaparCsvConComasEnvuelveEnComillas() {
        assertEquals("\"Windows 7, 64 bits\"", ExportarCatalogoServlet.escaparCsv("Windows 7, 64 bits"));
    }

    @Test
    void escaparCsvConComillasDoblesLasDuplica() {
        assertEquals("\"Software \"\"Pro\"\"\"", ExportarCatalogoServlet.escaparCsv("Software \"Pro\""));
    }

    @Test
    void escaparCsvConSaltosDeLineaLosReemplazaPorEspacio() {
        assertEquals("RAM: 4 GB Disco: 2 GB", ExportarCatalogoServlet.escaparCsv("RAM: 4 GB\r\nDisco: 2 GB\n"));
    }
}
