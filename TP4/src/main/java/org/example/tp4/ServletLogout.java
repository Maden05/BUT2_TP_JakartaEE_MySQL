package org.example.tp4;

import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

// On déclare la servlet et on la rend accéssible via l'URL
@WebServlet(name = "servletlogout", value = "/servletlogout")
public class ServletLogout extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    HttpSession session = request.getSession(false); // on récup la session en cours
    if (session != null) {
      session.invalidate(); // Déconnexion
    }
    response.sendRedirect(request.getContextPath() + "/index");
  }
}

