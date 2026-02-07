<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  request.setAttribute("title", "Connexion");
%>
<%@ include file="fragment/header.jsp" %>
<%@ include file="fragment/navigation.jsp" %>

<main>

  <%-- Message d'erreur--%>
  <% if (request.getParameter("error") != null) { %>
  <p style="color: red;">Identifiant ou mot de passe incorrect.</p>
  <% } %>

    <%-- Inclut le footer dans la page--%>
  <form method="POST" action="${pageContext.request.contextPath}/servletlogin">  <%-- action c où envoyer les données--%>
    <label for="login">Login</label>
    <input type="text" name="login" placeholder="Identifiant" id="login" required>

    <label for="passwd">Mot de passe</label>
    <input type="password" name="mdp" placeholder="Mot de passe" id="passwd" required>

    <button type="submit">Valider</button>
  </form>
</main>

<%@ include file="fragment/footer.jsp" %>
