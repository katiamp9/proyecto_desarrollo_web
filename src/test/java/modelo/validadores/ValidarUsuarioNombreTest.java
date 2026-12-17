package modelo.validadores;

import jakarta.faces.validator.ValidatorException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidarUsuarioNombreTest {

    private final ValidarUsuarioNombre validador = new ValidarUsuarioNombre();

    @Test
    void nombreValidoNoLanzaExcepcion() {
        assertDoesNotThrow(() -> validador.validate(null, null, "admin"));
        assertDoesNotThrow(() -> validador.validate(null, null, "usr123"));
        assertDoesNotThrow(() -> validador.validate(null, null, "abc"));
    }

    @Test
    void nombreCortoLanzaValidatorException() {
        assertThrows(ValidatorException.class, () -> validador.validate(null, null, "ab"));
    }

    @Test
    void nombreLargoLanzaValidatorException() {
        assertThrows(ValidatorException.class, () -> validador.validate(null, null, "usuarioDemasiadoLargo123"));
    }

    @Test
    void nombreConCaracteresEspecialesLanzaValidatorException() {
        assertThrows(ValidatorException.class, () -> validador.validate(null, null, "admin@1"));
        assertThrows(ValidatorException.class, () -> validador.validate(null, null, "user name"));
    }
}
