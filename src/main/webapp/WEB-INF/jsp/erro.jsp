<%@ page pageEncoding="UTF-8" %>
<%@ include file="cabecalho.jspf" %>
<c:set var="status" value="${requestScope['jakarta.servlet.error.status_code']}" />
<c:set var="mensagem" value="${requestScope['jakarta.servlet.error.message']}" />
<section class="page-intro">
    <p class="eyebrow">Erro <c:out value="${status}" /></p>
    <c:choose>
        <c:when test="${status == 404}">
            <h1>Página não encontrada</h1>
            <p>O endereço pode estar incorreto ou o item pode já ter sido devolvido.</p>
        </c:when>
        <c:otherwise>
            <h1>Não foi possível concluir</h1>
            <p><c:out value="${mensagem}" default="Tente novamente em instantes." /></p>
        </c:otherwise>
    </c:choose>
</section>
<p><a class="button" href="<c:url value='/buscar' />">Buscar itens</a></p>
<%@ include file="rodape.jspf" %>
