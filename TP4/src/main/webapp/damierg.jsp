<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.lang.Integer" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Damier généré</title>
  <style>
    table.damier {
      border-collapse: collapse;
      margin: 2em auto;
    }
    table.damier td {
      width: 40px;
      height: 40px;
      border: 1px solid #333;
    }
  </style>
</head>
<body>
<%
  Integer rows = (Integer) request.getAttribute("rows");
  Integer cols = (Integer) request.getAttribute("cols");
  String color = (String) request.getAttribute("color");
%>

<%-- Titre + la taille du damier--%>
<h2 style="text-align:center;"> Damier de <%= rows %> x <%= cols %></h2>

<%-- on vérifie que les 3 paramètre existe avant de continuer--%>
<% if (rows != null && cols != null && color != null) { %>
<table class="damier">
  <%-- Pour chaque ligne, on créer une rangé--%>
  <% for (int i = 0; i < rows; i++) { %>
  <tr>
    <%-- Si i+j est pair, la case prend la couleur, sinon elle est blanche--%>
    <% for (int j = 0; j < cols; j++) {
      String cellColor = ((i + j) % 2 == 0) ? color : "#ffffff";
    %>
    <td style="background-color: <%= cellColor %>;"></td>
    <% } %>
  </tr>
  <% } %>
</table>

<% } else { %>
<p style="color:red; text-align:center;">Paramètres manquants pour générer le damier.</p>
<% } %>
<div style="text-align:center;">
  <a href="${pageContext.request.contextPath}/servletdamier">Retour</a>
</div>
</body>
</html>
