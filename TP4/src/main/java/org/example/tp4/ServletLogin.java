package org.example.tp4;

import java.io.*;
import java.sql.*;
import java.security.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet(name = "servletlogin", value = "/servletlogin")
public class ServletLogin extends HttpServlet {

  // Cela affiche la page login.php
  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
          throws IOException {
    try {
      request.getRequestDispatcher("login.jsp").forward(request, response);
    } catch (ServletException e) {
      throw new IOException(e);
    }
  }

  @Override
  public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
    // on recup lew données
    String identifiant = request.getParameter("login");
    String motDePasse = request.getParameter("mdp");

    // Vérifie si le champ identifiant est vide ou absent idem pour mdp
    if (identifiant == null || identifiant.isEmpty() || motDePasse == null || motDePasse.isEmpty()) {
      response.sendRedirect("login.jsp?error=1");
      return;
    }

    Connection conn = null; // représente la connexion avec la base de données
    PreparedStatement ps = null; // un objet pour préparer et exécuter des requêtes SQL avec des paramètres
    ResultSet rs = null; //l’objet qui contient les résultats renvoyés par une requête SQL

    try {
      // Charger le driver JDBC nécessaire à la connexion à la BDD
      Class.forName("com.mysql.cj.jdbc.Driver");

      // URL de la base de données
      String jdbc = "jdbc:mysql://localhost:3306/jee_m";
      String user = "root"; // s'assurer que l'utilisateur ait accès
      String mdp = ""; // "" ""

      // Connexion à la BDD
      conn = DriverManager.getConnection(jdbc, user, mdp);

      // Hachage MD5 du mot de passe
      String hashedPwd = hashMD5(motDePasse);

      String sql = "SELECT * FROM user WHERE login = ? AND mdp = ?";
      // Necessaire à l'éxécution de la requete SQL
      ps = conn.prepareStatement(sql);
      ps.setString(1, identifiant); // 1 = premier "?"
      ps.setString(2, hashedPwd); // idem

      rs = ps.executeQuery(); // execute et recup les résultat

      // Si un utilisateur est trouvé, on récupère la session et on stocke les attribut pour garder la connexion
      if (rs.next()) {
        HttpSession session = request.getSession();
        session.setAttribute("login", identifiant); // on la stocke dans la session
        int userId = rs.getInt("user_id"); // on récupère le user_id
        session.setAttribute("user_id", userId); // on la stocke dans la session
        response.sendRedirect(request.getContextPath() + "/index");;// redirection verd la page principal
      } else {
        response.sendRedirect("login.jsp?error=2"); // Identifiants incorrects ou inexistant
      }

    } catch (Exception e) {
      e.printStackTrace();
      response.sendRedirect("login.jsp?error=3"); // Erreur serveur
    } finally {
      try { if (rs != null) rs.close(); } catch (SQLException e) {}
      try { if (ps != null) ps.close(); } catch (SQLException e) {}
      try { if (conn != null) conn.close(); } catch (SQLException e) {}
    }
  }


  // Fonction utilitaire pour hacher une chaîne en MD5
  private String hashMD5(String input) {
    try {
      // On récup une instance pour utiliser MD5
      MessageDigest md = MessageDigest.getInstance("MD5");
      // input.getBytes convertit la chaine en tableau de bytes et md.digest retourne un tableau de bytes
      byte[] digest = md.digest(input.getBytes());

      // contruit la chaine final (hash en héxadécimal)
      StringBuilder sb = new StringBuilder();
      for (byte b : digest) {
        sb.append(String.format("%02x", b & 0xff));
      }
      return sb.toString();
    } catch (NoSuchAlgorithmException e) {
      throw new RuntimeException("Erreur de hachage MD5", e);
    }
  }
}

// INSERT INTO user (login, mdp) VALUES ('user', MD5('user'));