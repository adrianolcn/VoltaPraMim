package br.ucsal.voltapramim.web;

import org.junit.jupiter.api.Test;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PaginaDeErroTest {
    @Test
    void errosUsamUmaPaginaExistenteDaAplicacao() throws Exception {
        Path webapp = Path.of("src/main/webapp");
        var webXml = DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(webapp.resolve("WEB-INF/web.xml").toFile());
        var paginas = webXml.getElementsByTagName("location");

        assertEquals(1, paginas.getLength());
        String pagina = paginas.item(0).getTextContent().trim();
        assertTrue(Files.isRegularFile(webapp.resolve(pagina.substring(1))), pagina);
    }
}
