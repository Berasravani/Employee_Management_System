
package com.ems.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.ems.model.User;
import com.ems.service.UserService;
import com.ems.service.impl.UserServiceImpl;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = new UserServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
            "/WEB-INF/views/login.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            request.setAttribute("error",
                "Please enter email and password!");

            request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp"
            ).forward(request, response);

            return;
        }

        User user = userService.login(email.trim(), password);

        if (user != null) {

            HttpSession session = request.getSession();
            session.setAttribute("loggedInUser", user);
            session.setMaxInactiveInterval(30 * 60);

            if ("ADMIN".equals(user.getRole())) {

                response.sendRedirect(
                    request.getContextPath() +
                    "/admin/dashboard"
                );

            } else if ("EMPLOYEE".equals(user.getRole())) {

                response.sendRedirect(
                    request.getContextPath() +
                    "/employee/dashboard"
                );

            } else {

                session.invalidate();

                request.setAttribute("error",
                    "Invalid user role!");

                request.getRequestDispatcher(
                    "/WEB-INF/views/login.jsp"
                ).forward(request, response);
            }

        } else {

            request.setAttribute("error",
                "Invalid email or password!");

            request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp"
            ).forward(request, response);
        }
    }
}
