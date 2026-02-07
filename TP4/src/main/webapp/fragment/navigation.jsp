<%
  String login = (String) session.getAttribute("login");
%>
<nav>
  <ul>
    <li><a href="index">Accueil</a></li>
    <li><a href="servletdamier">Damier</a></li>
    <li><a href="servlettrinome">Trinome</a></li>
    <% if (login != null) { %>
    <li><a href="servlethornermethode">Horner</a></li>
    <li><a href="servlethornerhistory">Historique d'Horner</a></li>
    <li><a href="servletlogout">Deconnexion</a></li>
    <% } else { %>
    <li><a href="servletlogin">Connexion</a></li>
    <% } %>
  </ul>
</nav>
