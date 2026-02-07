package org.example.tp4;

import java.io.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

// On déclare la servlet et la rend accessible avec l'Url
@WebServlet(name = "servlettrinome", value = "/servlettrinome")
public class ServletTrinome extends HttpServlet {


    // Affiche la page trinome
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            request.getRequestDispatcher("trinome.jsp").forward(request, response);
        } catch (jakarta.servlet.ServletException e) {
            throw new IOException(e);
        }
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Récupère les valeurs envoyées par le formulaire
        Integer a = Integer.valueOf(request.getParameter("a")); // Conversion du str en Int
        Integer b = Integer.valueOf(request.getParameter("b"));
        Integer c = Integer.valueOf(request.getParameter("c"));

        // Affiche une erreur si a = 0
        if (a == 0) {
            request.setAttribute("erreur", "A ne peut pas valoir 0");
            try {
                request.getRequestDispatcher("trinome.jsp").forward(request, response); // on retourne sur la page avec un mesasge d'erreur
            } catch (jakarta.servlet.ServletException e) {
                throw new IOException(e);
            }
        }

        // Si c'est un vrai trinome, on calcul le discriminant.
        else {
            Integer delta = b * b - 4 * a * c; // discriminant

            if (delta < 0) {
                double real = -b / (2.0 * a);
                double imaginaire = Math.sqrt(-delta) / (2.0 * a);

                request.setAttribute("nbvaleurs", -1); // code spécial pour "complexe"
                request.setAttribute("discriminant", delta);
                request.setAttribute("a", a);
                request.setAttribute("b", b);
                request.setAttribute("c", c);
                request.setAttribute("realPart", real);
                request.setAttribute("imaginaryPart", imaginaire);

                try {
                    request.getRequestDispatcher("trinome-reponse.jsp").forward(request, response);
                } catch (jakarta.servlet.ServletException e) {
                    throw new IOException(e);
                }
            } else if (delta == 0) {
                request.setAttribute("nbvaleurs", 1); // une solution si delta = 0
                request.setAttribute("discriminant", delta);
                request.setAttribute("a", a); // Envoie la valeur "a" au fichier JSP
                request.setAttribute("b", b); // Envoie la valeur "b" au fichier JSP
                request.setAttribute("c", c); // Envoie la valeur "c" au fichier JSP
                request.setAttribute("v1", -b / (2.0 * a)); // solution 1
                request.setAttribute("v2", null); // solution 2

                try {
                    request.getRequestDispatcher("trinome-reponse.jsp").forward(request, response);
                } catch (jakarta.servlet.ServletException e) {
                    throw new IOException(e);
                }

            } else {
                request.setAttribute("nbvaleurs", 2); // 2 solutions si delta > 2
                request.setAttribute("v1", (-b + Math.sqrt(delta)) / (2.0 * a)); // solution 1
                request.setAttribute("v2", (-b - Math.sqrt(delta)) / (2.0 * a)); // solution 2
                request.setAttribute("discriminant", delta);
                request.setAttribute("a", a); // Envoie la valeur "a" au fichier JSP
                request.setAttribute("b", b); // Envoie la valeur "b" au fichier JSP
                request.setAttribute("c", c);// Envoie la valeur "c" au fichier JSP

                try {
                    // dans tous les cas, on envoie les résultats à la page trinome response
                    request.getRequestDispatcher("trinome-reponse.jsp").forward(request, response);
                } catch (jakarta.servlet.ServletException e) {
                    throw new IOException(e);
                }
            }
        }


    }
}