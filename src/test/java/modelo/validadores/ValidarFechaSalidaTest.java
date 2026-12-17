package modelo.validadores;

import jakarta.faces.validator.ValidatorException;
import java.util.Calendar;
import java.util.Date;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidarFechaSalidaTest {

    private final ValidarFechaSalida validador = new ValidarFechaSalida();

    @Test
    void fechaValidaNoLanzaExcepcion() {
        Calendar cal = Calendar.getInstance();
        cal.set(2026, Calendar.DECEMBER, 16);
        Date fecha = cal.getTime();
        assertDoesNotThrow(() -> validador.validate(null, null, fecha));
    }

    @Test
    void fechaConAnioDeCincoDigitosLanzaValidatorException() {
        Calendar cal = Calendar.getInstance();
        cal.set(12026, Calendar.JANUARY, 1);
        Date fecha = cal.getTime();
        assertThrows(ValidatorException.class, () -> validador.validate(null, null, fecha));
    }
}
