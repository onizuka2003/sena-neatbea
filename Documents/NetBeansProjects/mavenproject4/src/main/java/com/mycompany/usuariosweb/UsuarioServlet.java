package com.mycompany.usuariosweb;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/UsuarioServlet")
public class UsuarioServlet extends HttpServlet {

    private final UsuarioDAO dao = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Usuario> lista = dao.listar();
        request.setAttribute("usuarios", lista);
        request.getRequestDispatcher("usuarios.jsp").forward(request, response);
    }

   @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    System.out.println("Entró a doPost");

    request.setCharacterEncoding("UTF-8");
    String accion = request.getParameter("accion");
    System.out.println("Acción: " + accion);

    if ("guardar".equals(accion)) {
        String nombre = request.getParameter("nombre");
        System.out.println("Nombre recibido: " + nombre);

        if (nombre != null && !nombre.trim().isEmpty()) {
            dao.insertar(nombre.trim());
            System.out.println("Terminó insertar");
        }
    } else if ("eliminar".equals(accion)) {
        int id = Integer.parseInt(request.getParameter("id"));
        dao.eliminar(id);
        System.out.println("Terminó eliminar");
    }

    response.sendRedirect("UsuarioServlet");
}
}