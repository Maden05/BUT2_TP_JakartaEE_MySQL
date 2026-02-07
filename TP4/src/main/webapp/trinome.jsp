<%@ page pageEncoding="UTF-8"%>
<%-- Nom de la page par rapport au fichier "header"--%>
<%
    request.setAttribute("title", "Trinome");
%>

<%-- Parties communes du site --%>
<%@ include file="fragment/header.jsp" %> <%-- Inclut le header dans la page --%>
<%@ include file="fragment/navigation.jsp" %> <%-- Inclut la barre de navigation dans la page --%>

<main>

    <%-- Formulaire pour résoudre un trinome du second degré --%>
    <form method='POST' action='servlettrinome'> <%-- Envoie la requête à la Servlet trinome via la value --%>
        <label for="a">Valeur de A</label>
        <input type='number' name='a' placeholder='a' id="a" required>

        <label for="b">Valeur de B</label>
        <input type='number' name='b' placeholder='b' id="b" required>

        <label for="c">Valeur de C</label>
        <input type='number' name='c' placeholder='c' id="c" required>

        <button type='submit' name='ok' value='ok'>Valider</button>
    </form>

    <%-- Message d'erreur pour afficher 'a' ne peut pas valoir 0 avec l'attribut 'erreur' --%>
    <% String erreur = (String) request.getAttribute("erreur"); %>
    <% if (erreur != null) { %>
    <p style="color:red;"><%= erreur %></p>
    <% } %>

</main>

<%@ include file="fragment/footer.jsp" %> <%-- Inclut le footer dans la page --%>
