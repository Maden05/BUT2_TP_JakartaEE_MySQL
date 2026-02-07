<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  request.setAttribute("title", "Horner-Response");
  // On récupère la variable "saved" pour afficher un message de confirmation
  Boolean saved = (Boolean) request.getAttribute("saved");
  if (saved == null) saved = false;
%>

<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Résultat Horner</title>
  <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/horner-response.css">
</head>

<body>
<h2>Résultat — méthode de Horner</h2>

<table>
  <thead>
  <tr>
    <th>Paramètre</th>
    <th>Valeur</th>
  </tr>
  </thead>
  <tbody>
  <tr>
    <td>a</td>
    <td><%= request.getAttribute("a") %></td>
  </tr>
  <tr>
    <td>b</td>
    <td><%= request.getAttribute("b") %></td>
  </tr>
  <tr>
    <td>c</td>
    <td><%= request.getAttribute("c") %></td>
  </tr>
  <tr>
    <td>x0</td>
    <td><%= request.getAttribute("x0") %></td>
  </tr>
  <tr>
    <td><strong>P(x0)</strong></td>
    <td><strong><%= request.getAttribute("result") %></strong></td>
  </tr>
  </tbody>
</table>

<%-- Permet de reéenregistrer les données --%>
<% if (saved) { %>
<p style="color: green;">Le calcul a bien été enregistré dans l'historique.</p>
<% } else { %>
<form method="POST" action="<%= request.getContextPath() + "/servlethornermethode" %>">  <%-- Le formulaire va envoyer les données à l'url soit servletHorner --%>
  <input type="hidden" name="a" value="<%= request.getAttribute("a") %>" />
  <input type="hidden" name="b" value="<%= request.getAttribute("b") %>" />
  <input type="hidden" name="c" value="<%= request.getAttribute("c") %>" />
  <input type="hidden" name="x0" value="<%= request.getAttribute("x0") %>" />
  <input type="hidden" name="save" value="true" />
  <button type="submit">Enregistrer ce calcul dans l'historique</button>
</form>
<% } %>

<p><a href="${pageContext.request.contextPath}/servlethornermethode">Refaire un calcul</a></p>

</body>
</html>
