
package com.alumni.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.alumni.model.Alumni;
import com.alumni.dao.AlumniDAO;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Alumni a = new Alumni();

        a.setUsername(request.getParameter("username"));
        a.setPassword(request.getParameter("password"));
        a.setEmail(request.getParameter("email"));
        a.setBatch(request.getParameter("batch"));
        a.setCompany(request.getParameter("company"));
        a.setCity(request.getParameter("city"));
        a.setMentoring(request.getParameter("mentoring"));

        AlumniDAO dao = new AlumniDAO();

        response.setContentType("text/html");

        if (dao.register(a)) {

            response.getWriter().println(
                "<h2>Registration Successful!</h2>"
                + "<a href='login.html'>Login Here</a>"
            );

        } else {

            response.getWriter().println(
                "<h2>Registration Failed!</h2>"
                + "<a href='register.html'>Try Again</a>"
            );
        }
    }
}
