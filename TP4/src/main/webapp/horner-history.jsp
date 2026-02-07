<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>

<%@ include file="fragment/header.jsp" %>
<%@ include file="fragment/navigation.jsp" %>

<main>
  <h2>Historique des calculs Horner</h2>

  <%-- On récupère la valeur history --%>
  <%
    List<String[]> history = (List<String[]>) request.getAttribute("history");
    if (history == null || history.isEmpty()) {
  %>
  <p>Aucun calcul enregistré.</p>
  <%
  } else {
  %>
  <table>
    <thead>
    <tr>
      <th>ID</th>
      <th>a</th>
      <th>b</th>
      <th>c</th>
      <th>x0</th>
      <th>Résultat</th>
      <th>Action</th>
    </tr>
    </thead>
    <tbody>

    <%-- Pour chaque ligne récupéré --%>
    <%
      for (String[] row : history) {
    %>
    <tr>
      <td><%= row[0] %></td>   <%-- Correspond à la 1er colonne de la ligne récup soit "id", dans rs.getInt dans ServletHH --%>
      <td><%= row[1] %></td>
      <td><%= row[2] %></td>
      <td><%= row[3] %></td>
      <td><%= row[4] %></td>
      <td><%= row[5] %></td>
      <td>
        <form action="${pageContext.request.contextPath}/servlethornerhistory" method="post">
          <input type="hidden" name="delete_id" value="<%= row[0] %>" />
          <button type="submit">Supprimer</button>
        </form>
      </td>
    </tr>
    <%
      }
    %>
    </tbody>
  </table>
  <%
    }
  %>

  <p><a href="${pageContext.request.contextPath}/servlethornermethode">↩ Retour au calcul</a></p>
</main>

<%@ include file="fragment/footer.jsp" %>
