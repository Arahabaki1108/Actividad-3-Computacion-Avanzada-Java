/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package buttercup.actividad1triangulo.resources;


import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.RequestDispatcher;

/**
 *
 * @author Lisaa
 */
public class TrianguloServlet extends HttpServlet {
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
            HttpSession session = request.getSession();
            String nombre = request.getParameter("nombre");
            if(nombre != null){
                session.setAttribute("nombre", nombre);
            }
            String baseStr = request.getParameter("base");
            String alturaStr = request.getParameter("altura");
            
            try{
                double base = Double.parseDouble(baseStr);
                double altura = Double.parseDouble(alturaStr);
                
                Triangulo t = new Triangulo(base, altura);
                double area = t.area();
                double perimetro = t.perimetro();
                
                Cookie cBase = new Cookie("base", baseStr);
                Cookie cAltura = new Cookie("altura", alturaStr);
                Cookie cArea = new Cookie("area", String.valueOf(area));
                Cookie cPerimetro = new Cookie("perimetro", String.valueOf(perimetro));
                
                cBase.setMaxAge(24*60*60);
                cAltura.setMaxAge(24*60*60);
                cArea.setMaxAge(24*60*60);
                cPerimetro.setMaxAge(24*60*60);
                
                response.addCookie(cBase);
                response.addCookie(cAltura);
                response.addCookie(cArea);
                response.addCookie(cPerimetro);
                
                request.setAttribute("area", area);
                request.setAttribute("perimetro", perimetro);
                RequestDispatcher rd = request.getRequestDispatcher("solve.jsp");
                rd.forward(request, response);
            }
            catch (NumberFormatException e){
                response.sendRedirect("index.jsp");
            }
        }
}