package org.example.tp4;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "servletHornerHistory", value = "/servlethornerhistory")
public class ServletHornerHistory extends HttpServlet {

  // Affichage de l'historique
  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    HttpSession session = request.getSession(false);
    if (session == null || session.getAttribute("user_id") == null) {
      response.sendRedirect(request.getContextPath() + "/servletlogin"); // Retour accueil via servlet

      return;
    }

    int userId = (int) session.getAttribute("user_id");


    // list vide pour stocker les résultat de la requete ndans une liste de tableaux de chaine de caractere
    List<String[]> history = new ArrayList<>();

    try (
            // on ouvre la connexion à la BDD
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jee_m", "root", "");
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT id, a, b, c, x0, resultat FROM histo_horner WHERE user_id = ? ORDER BY id DESC")
    ) {
      Class.forName("com.mysql.cj.jdbc.Driver");
      ps.setInt(1, userId); // injecte la valeur user_id dans la requete

      try (ResultSet rs = ps.executeQuery()) { // lancement de la requet dans la BDD
        while (rs.next()) { // on parcours chaque ligne récup / renvoie trud s'il y a qqch sinon false
          String[] row = new String[]{ // pour chaque ligne, on créer un tableau de chaine de caractère
                  String.valueOf(rs.getInt("id")), // on récup la données en int / on la convertit en str
                  String.valueOf(rs.getDouble("a")),
                  String.valueOf(rs.getDouble("b")),
                  String.valueOf(rs.getDouble("c")),
                  String.valueOf(rs.getDouble("x0")),
                  String.valueOf(rs.getDouble("resultat"))
          };
          history.add(row); // On ajoute ce tableau à la liste history qui stockera toutes les lignes récupérées.
        }
      }

      request.setAttribute("history", history); // permet à la jsp d'accéder à ette liste
      request.getRequestDispatcher("horner-history.jsp").forward(request, response);

    } catch (Exception e) {
      e.printStackTrace();
      response.sendError(500, "Erreur serveur");
    }
  }

  // Suppression d’une ligne de l’historique
  @Override
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    HttpSession session = request.getSession(false);
    if (session == null || session.getAttribute("user_id") == null) {
      response.sendRedirect(request.getContextPath() + "/servletlogin"); // Retour accueil via servlet

      return;
    }

    int userId = (int) session.getAttribute("user_id");
    String idStr = request.getParameter("delete_id");

    if (idStr != null && !idStr.isEmpty()) {
      try {
        int id = Integer.parseInt(idStr);

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jee_m", "root", "");
                PreparedStatement ps = conn.prepareStatement("DELETE FROM histo_horner WHERE id = ? AND user_id = ?")
        ) {
          ps.setInt(1, id); // Ca empêche que un utilisateur puisse supprimer un calcul qui ne lui apprtient pas.
          ps.setInt(2, userId);
          ps.executeUpdate();
        }

      } catch (Exception e) {
        e.printStackTrace();
      }
    }
    // Recharge la page après suppression
    response.sendRedirect("servlethornerhistory");
  }
}
