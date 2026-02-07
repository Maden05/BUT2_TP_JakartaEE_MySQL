<%@ page pageEncoding="UTF-8"%>
<%@ include file="fragment/header.jsp" %>
<%@ include file="fragment/navigation.jsp" %>

<main>

  <%-- L'utilisateur remplie le formulaire avec le nb de colonne, de ligne et la couleur--%>
  <form method="POST" action="servletdamier">
    <label for="rows">Nombre de lignes</label>
    <input type="number" name="rows" id="rows" min="1" required> <%-- valeur minimum de 1--%>

    <label for="cols">Nombre de colonnes</label>
    <input type="number" name="cols" id="cols" min="1" required>

    <label for="color">Choisir une couleur</label>
    <input type="color" name="color" id="color" value="#000000"> <%-- 'required' retiré car non autorisé ici--%>

    <button type="submit">Générer</button>
  </form>

</main>

<%@ include file="fragment/footer.jsp" %>
