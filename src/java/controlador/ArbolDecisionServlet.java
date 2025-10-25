package controlador;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import modelo.Nodo;

@WebServlet(name = "ArbolDecisionServlet", urlPatterns = {"/ArbolDecisionServlet"})
public class ArbolDecisionServlet extends HttpServlet {

    private Nodo raiz;

    @Override
    public void init() throws ServletException {
        // Crear árbol de decisiones (ejemplo simple de animales)
        raiz = new Nodo("¿El animal vive en el agua?");
        Nodo nodo1 = new Nodo("¿Tiene aletas?");
        Nodo nodo2 = new Nodo("¿Tiene pelo?");
        Nodo nodo3 = new Nodo("Es un pez");
        Nodo nodo4 = new Nodo("Es un delfín");
        Nodo nodo5 = new Nodo("Es un gato");
        Nodo nodo6 = new Nodo("Es un ave");
        Nodo nodo7 = new Nodo("Es un perro");

        // Relaciones del árbol
        raiz.setSi(nodo1);   // Sí vive en el agua
        raiz.setNo(nodo2);   // No vive en el agua

        nodo1.setSi(nodo3);  // Tiene aletas → pez
        nodo1.setNo(nodo4);  // No tiene aletas → delfín

        nodo2.setSi(nodo7);  // Tiene pelo → perro
        nodo2.setNo(nodo6);  // No tiene pelo → ave

        // Hojas (respuestas finales)
        nodo3.setSi(null);
        nodo3.setNo(null);
        nodo4.setSi(null);
        nodo4.setNo(null);
        nodo5.setSi(null);
        nodo5.setNo(null);
        nodo6.setSi(null);
        nodo6.setNo(null);
        nodo7.setSi(null);
        nodo7.setNo(null);
    }

    private Nodo avanzar(Nodo nodo, String respuesta) {
        if (nodo == null || nodo.esHoja()) return nodo;

        if ("si".equalsIgnoreCase(respuesta) && nodo.getSi() != null) {
            return nodo.getSi();
        } else if ("no".equalsIgnoreCase(respuesta) && nodo.getNo() != null) {
            return nodo.getNo();
        } else {
            return nodo;
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession sesion = request.getSession();
        Nodo actual = (Nodo) sesion.getAttribute("nodoActual");
        if (actual == null) {
            actual = raiz;
        }
        request.setAttribute("pregunta", actual.getPregunta());
        RequestDispatcher rd = request.getRequestDispatcher("decision.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String respuesta = request.getParameter("respuesta");
        HttpSession sesion = request.getSession();
        Nodo actual = (Nodo) sesion.getAttribute("nodoActual");

        if (actual == null) {
            actual = raiz;
        }

        Nodo siguiente = avanzar(actual, respuesta);

        // Si llegamos a una hoja, mostramos resultado
        if (siguiente.esHoja()) {
            request.setAttribute("resultado", siguiente.getPregunta());
            sesion.invalidate();
            RequestDispatcher rd = request.getRequestDispatcher("resultado.jsp");
            rd.forward(request, response);
        } else {
            sesion.setAttribute("nodoActual", siguiente);
            request.setAttribute("pregunta", siguiente.getPregunta());
            RequestDispatcher rd = request.getRequestDispatcher("decision.jsp");
            rd.forward(request, response);
        }
    }
}
