package br.ucsal.voltapramim.web.comandos;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletionException;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SalvarItemComandoTest {
    @Test
    void uploadAcimaDoLimiteVoltaAoFormularioComMensagem() throws Exception {
        // Especificação Servlet.
        verificarLimite(new IllegalStateException("max file size exceeded"));
        // Jetty 12.
        verificarLimite(new ServletException(new RuntimeException("bad multipart",
                new CompletionException(new IllegalStateException("max file size exceeded")))));
    }

    @Test
    void outrasFalhasDoMultipartNaoViramErroDeTamanho() {
        var falha = new ServletException("multipart malformado");
        assertSame(falha, assertThrows(ServletException.class, () -> verificarLimite(falha)));
    }

    private static void verificarLimite(Exception falha) throws Exception {
        Map<String, Object> atributos = new HashMap<>();
        AtomicInteger status = new AtomicInteger();
        RequestDispatcher pagina = proxy(RequestDispatcher.class, (nome, args) -> null);
        HttpServletRequest request = proxy(HttpServletRequest.class, (nome, args) -> switch (nome) {
            case "getPart" -> throw falha;
            case "getParameter" -> throw new RuntimeException("corpo ilegível");
            case "setAttribute" -> atributos.put((String) args[0], args[1]);
            case "getRequestDispatcher" -> pagina;
            default -> null;
        });
        HttpServletResponse response = proxy(HttpServletResponse.class, (nome, args) -> {
            if ("setStatus".equals(nome)) status.set((int) args[0]);
            return null;
        });

        new SalvarItemComando(null).executar(request, response);

        assertEquals(400, status.get());
        assertEquals("A foto deve ter no máximo 5 MiB.", atributos.get("erro"));
    }

    private interface Chamada {
        Object responder(String metodo, Object[] args) throws Exception;
    }

    private static <T> T proxy(Class<T> tipo, Chamada chamada) {
        return tipo.cast(Proxy.newProxyInstance(tipo.getClassLoader(), new Class<?>[]{tipo},
                (objeto, metodo, args) -> chamada.responder(metodo.getName(), args)));
    }
}
