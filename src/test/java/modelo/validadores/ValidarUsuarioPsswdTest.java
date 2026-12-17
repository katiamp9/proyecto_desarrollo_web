package modelo.validadores;

import jakarta.faces.validator.ValidatorException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidarUsuarioPsswdTest {

    private final ValidarUsuarioPsswd validador = new ValidarUsuarioPsswd();

    @Test
    void passwordValidaNoLanzaExcepcion() {
        assertDoesNotThrow(() -> validador.validate(null, null, "123456"));
        assertDoesNotThrow(() -> validador.validate(null, null, "Admin2026"));
        assertDoesNotThrow(() -> validador.validate(null, null, "AbCdEf123456"));
    }

    @Test
    void passwordCortaLanzaValidatorException() {
        assertThrows(ValidatorException.class, () -> validador.validate(null, null, "12345"));
    }

    @Test
    void passwordLargaLanzaValidatorException() {
        assertThrows(ValidatorException.class, () -> validador.validate(null, null, "1234567890123"));
    }

    @Test
    void passwordConCaracteresEspecialesLanzaValidatorException() {
        assertThrows(ValidatorException.class, () -> validador.validate(null, null, "pass_123"));
        assertThrows(ValidatorException.class, () -> validador.validate(null, null, "pass!123"));
    }
}
