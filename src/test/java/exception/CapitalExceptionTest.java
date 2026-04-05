package exception;

import org.exception.CapitalException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CapitalExceptionTest {

    @Test
    void deveCriarExceptionComMensagem() {
        String mensagem = "Erro de capital inválida";
        CapitalException exception = new CapitalException(mensagem);

        assertThat(exception.getMessage()).isEqualTo(mensagem);
    }

    @Test
    void deveLancarExceptionComMensagem() {
        assertThatThrownBy(() -> {
            throw new CapitalException("Erro ao validar capital");
        }).isInstanceOf(CapitalException.class)
                .hasMessage("Erro ao validar capital");
    }

    @Test
    void deveHerdarDeException() {
        CapitalException exception = new CapitalException("teste");

        assertThat(exception).isInstanceOf(Exception.class);
    }

    @Test
    void deveTerMensagemNulaQuandoNaoInformada() {
        CapitalException exception = new CapitalException(null);

        assertThat(exception.getMessage()).isNull();
    }
}
