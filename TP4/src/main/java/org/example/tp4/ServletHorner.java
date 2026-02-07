package org.example.tp4;

import java.io.*;
import java.sql.*;
import java.text.DecimalFormat;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "servlethornermethode", value = "/servlethornermethode")
public class ServletHorner extends HttpServlet {

  // redirige vers le formulaire
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
          throws IOException {
    HttpSession session = request.getSession(false);
    if (session == null || session.getAttribute("user_id") == null) {
      // Redirection vers la servletLogin si pas connecté
      response.sendRedirect(request.getContextPath() + "/servletlogin");
      return;
    }

    try {
      request.getRequestDispatcher("horner.jsp").forward(request, response);
    } catch (jakarta.servlet.ServletException e) {
      throw new IOException(e);
    }
  }

  public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
    HttpSession session = request.getSession(false);
    if (session == null || session.getAttribute("user_id") == null) {
      // Redirection vers la servletLogin si pas connecté
      response.sendRedirect(request.getContextPath() + "/servletlogin");
      return;
    }

    Connection conn = null;
    PreparedStatement psInsert = null;

    try {
      // Récupération des paramètres et remplacement des virgules par des points
      String aStr = request.getParameter("a").replace(',', '.');
      String bStr = request.getParameter("b").replace(',', '.');
      String cStr = request.getParameter("c").replace(',', '.');
      String x0Str = request.getParameter("x0").replace(',', '.');

      // convertit les str en réel
      double a = Double.parseDouble(aStr);
      double b = Double.parseDouble(bStr);
      double c = Double.parseDouble(cStr);
      double x0 = Double.parseDouble(x0Str);

      System.out.println("Paramètres reçus : a=" + a + ", b=" + b + ", c=" + c + ", x0=" + x0);

      // Horner
      double s1 = a * x0;
      double s2 = s1 + b;
      double s3 = s2 * x0;
      double result = s3 + c;

      // Formatage pour l'affichage à deux chiffres après la virgule
      DecimalFormat df = new DecimalFormat("0.0#");

      // On récupère le user_id stocké dans la session
      int userId = (int) session.getAttribute("user_id");

      // Connexion à la BDD
      Class.forName("com.mysql.cj.jdbc.Driver"); // charge le driver
      String jdbc = "jdbc:mysql://localhost:3306/jee_m"; // ma BDD
      String user = "root";
      String mdp = "";
      conn = DriverManager.getConnection(jdbc, user, mdp);

      // Enregistre dans la base de données si je clique sur le bouton de save
      String save = request.getParameter("save");
      if ("true".equals(save)) {
        String sqlInsert = "INSERT INTO histo_horner (a, b, c, x0, resultat, user_id) VALUES (?, ?, ?, ?, ?, ?)";
        psInsert = conn.prepareStatement(sqlInsert);
        psInsert.setDouble(1, a);
        psInsert.setDouble(2, b);
        psInsert.setDouble(3, c);
        psInsert.setDouble(4, x0);
        psInsert.setDouble(5, result);
        psInsert.setInt(6, userId);

        psInsert.executeUpdate();
      }

      // Prépare les données pour la JSP
      request.setAttribute("a", df.format(a));
      request.setAttribute("b", df.format(b));
      request.setAttribute("c", df.format(c));
      request.setAttribute("x0", df.format(x0));
      request.setAttribute("result", df.format(result));

      request.getRequestDispatcher("horner-response.jsp").forward(request, response);

    } catch (Exception e) {
      e.printStackTrace();
      request.setAttribute("erreur", "Entrée invalide ou erreur serveur : " + e.getMessage());
      try {
        request.getRequestDispatcher("horner.jsp").forward(request, response);
      } catch (jakarta.servlet.ServletException ex) {
        throw new IOException(ex);
      }
    } finally {
      try { if (psInsert != null) psInsert.close(); } catch (SQLException ignored) {}
      try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
    }
  }
}
