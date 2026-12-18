
package com.alumni.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.alumni.dao.AlumniDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        AlumniDAO dao = new AlumniDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("welcome");

        } else {

            response.setContentType("text/html");

            response.getWriter().println(
                "<h3>Invalid Username or Password!</h3>"
                + "<a href='login.html'>Try Again</a>"
            );
        }
    }
}
