<%@ page pageEncoding="UTF-8"%>
<%
  request.setAttribute("title", "Trinome-Response");
%>
<%@ include file="fragment/header.jsp" %>
<%@ include file="fragment/navigation.jsp" %>

<main>
  <%
    Integer nb = (Integer) request.getAttribute("nbvaleurs");
    Integer a = (Integer) request.getAttribute("a");
    Integer b = (Integer) request.getAttribute("b");
    Integer c = (Integer) request.getAttribute("c");
    Integer delta = (Integer) request.getAttribute("discriminant");
    Double v1 = (Double) request.getAttribute("v1");
    Double v2 = (Double) request.getAttribute("v2");
    String v1Str = v1 != null ? String.format("%.2f", v1) : "";
    String v2Str = v2 != null ? String.format("%.2f", v2) : "";
    Double real = (Double) request.getAttribute("realPart");
    Double imaginary = (Double) request.getAttribute("imaginaryPart");
  %>

  <h2>Résolution de l'équation du second degré</h2>

  <p>
    Équation :
    <strong>
      <%= a %>x<sup>2</sup>
      <% if (b >= 0) { %>+<% } %><%= b %>x
      <% if (c >= 0) { %>+<% } %><%= c %> = 0
    </strong>
  </p>
  <p>Discriminant (Δ) : <strong><%= delta %></strong></p>

  <% if (nb != null && nb == -1) { %>
  <p>Deux solutions complexes :</p>
  <ul>
    <li>x1 = <strong><%= String.format("%.2f", real) %> + <%= String.format("%.2f", imaginary) %>i</strong></li>
    <li>x2 = <strong><%= String.format("%.2f", real) %> - <%= String.format("%.2f", imaginary) %>i</strong></li>
  </ul>

  <% } else if (nb != null && nb == 2) { %>
  <p>Deux solutions réelles :</p>
  <ul>
    <li>x1 = <strong><%= v1Str %></strong></li>
    <li>x2 = <strong><%= v2Str %></strong></li>
  </ul>

  <% } else if (nb != null && nb == 1) { %>
  <p>Une solution réelle :</p>
  <ul>
    <li>x = <strong><%= v1Str %></strong></li>
  </ul>

  <% } else { %>
  <p style="color:red;">Pas de solution réelle.</p>
  <% } %>

  <p><a href="${pageContext.request.contextPath}/servlettrinome">Nouvel essai</a></p>
</main>

<%@ include file="fragment/footer.jsp" %>
