package org.example.tp4;

import java.io.*;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

// Déclaration de la servlet accéssible via l'RL /
@WebServlet(name = "servletdamier", value = "/servletdamier")
public class ServletDamier extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            // Transfert vers la page damier qui contient le formulaire
            request.getRequestDispatcher("damier.jsp").forward(request, response);
        } catch (jakarta.servlet.ServletException e) {
            throw new IOException(e);
        }
    }

    // Méthode pour récupérer les données soumise dans le formulaire
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        // Récupération des données entrées dans le formulaire
        // Sous forme string car le formulaire renvoie tjr des str dans des requêtes HTTP.
        String rowsStr = request.getParameter("rows"); // name du input
        String colsStr = request.getParameter("cols");
        String color = request.getParameter("color");

        // On les convertit en INT
        int rows = Integer.parseInt(rowsStr);
        int cols = Integer.parseInt(colsStr);


        // on passe les données au damier visuel via l'objet request
        request.setAttribute("rows", rows);
        request.setAttribute("cols", cols);
        request.setAttribute("color", color);

        // On envoie les données au fichier d'affichage du damier
        try {
            // Prépare la redirection vers la page d'affichage et forward pour les données
            request.getRequestDispatcher("damierg.jsp").forward(request, response);
        } catch (jakarta.servlet.ServletException e) {
            throw new IOException(e);
        }
    }
}
