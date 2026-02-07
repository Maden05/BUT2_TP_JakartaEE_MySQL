package org.example.tp4;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;


// Déclaration de la servlet avec son URL
@WebServlet(name = "servletIndex", value = "/index")
public class ServletIndex extends HttpServlet {

  public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    // on set un attribut title qui prend comme valeur "Accueil"
    request.setAttribute("title", "Accueil");

    // On envoie la ligne du dessus au fichier jsp
    request.getRequestDispatcher("index.jsp").forward(request, response);
  }
}
