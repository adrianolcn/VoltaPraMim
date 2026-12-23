package br.ucsal.voltapramim.web;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RoteadorTest {
    @Test
    void headUsaARotaDeGetSemAlcancarPost() {
        ComandoWeb inicio = (request, response) -> {};
        ComandoWeb salvar = (request, response) -> {};
        ComandoWeb detalhe = (request, response) -> {};
        var roteador = new Roteador(Map.of(
                new ChaveRota("GET", "/"), inicio,
                new ChaveRota("POST", "/operacoes/logout"), salvar), detalhe, detalhe);

        assertSame(inicio, roteador.resolver("HEAD", "/").orElseThrow());
        assertSame(detalhe, roteador.resolver("HEAD", "/itens/123").orElseThrow());
        assertTrue(roteador.resolver("HEAD", "/operacoes/logout").isEmpty());
    }
}
