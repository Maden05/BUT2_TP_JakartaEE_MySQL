<%@ page pageEncoding="UTF-8" %>
<%
  request.setAttribute("title", "Horner");
%>
<%@ include file="fragment/header.jsp" %>
<%@ include file="fragment/navigation.jsp" %>

<main>
  <h2>Évaluation d’un polynôme P(x) = ax² + bx + c</h2>


  <% if (request.getAttribute("erreur") != null) { %>
  <p style="color:red;"><%= request.getAttribute("erreur") %></p>
  <% } %>

  <%-- Le formulaire va envoyer les données à l'url soit servletHorner--%>
  <form method="POST" action="${pageContext.request.contextPath}/servlethornermethode">
    <label for="a">a :</label>
    <input type="number"  name="a" id="a" required><br><br>

    <label for="b">b :</label>
    <input type="number"  name="b" id="b" required><br><br>

    <label for="c">c :</label>
    <input type="number"  name="c" id="c" required><br><br>

    <label for="x0">x0 :</label>
    <input type="number"  name="x0" id="x0" required><br><br>

    <button type="submit">Calculer P(x0)</button>
  </form>
</main>

<%@ include file="fragment/footer.jsp" %>
