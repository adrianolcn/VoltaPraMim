package br.ucsal.voltapramim.web;

import org.junit.jupiter.api.Test;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConfiguracaoSessaoTest {
    /** Com rastreamento por URL, c:url acrescenta ;jsessionid e as rotas deixam de ser reconhecidas. */
    @Test
    void sessaoUsaSomenteCookie() throws Exception {
        var webXml = DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(Path.of("src/main/webapp/WEB-INF/web.xml").toFile());
        var modos = webXml.getElementsByTagName("tracking-mode");

        assertEquals(1, modos.getLength());
        assertEquals("COOKIE", modos.item(0).getTextContent().trim());
    }
}
