package com.alumni.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.alumni.dao.AlumniDAO;
import com.alumni.model.Alumni;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        AlumniDAO dao = new AlumniDAO();

        List<Alumni> list = dao.getAllAlumni();

        request.setAttribute("alumniList", list);

        RequestDispatcher rd =
            request.getRequestDispatcher("welcome.jsp");

        rd.forward(request, response);
    }
}
