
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

@WebServlet("/employee/change-password")
public class ChangePasswordServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() {
        userService = new UserServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("loggedInUser") == null) {

            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.getRequestDispatcher(
                "/WEB-INF/views/change-password.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("loggedInUser") == null) {

            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");

        String currentPassword =
                request.getParameter("currentPassword");

        String newPassword =
                request.getParameter("newPassword");

        String confirmPassword =
                request.getParameter("confirmPassword");

        // Check current password
        User existingUser = userService.login(
                user.getEmail(), currentPassword);

        if (existingUser == null) {
            request.setAttribute("error",
                    "Current password is incorrect.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/change-password.jsp")
                    .forward(request, response);
            return;
        }

        // Validate new password
        if (newPassword == null || newPassword.trim().isEmpty()) {
            request.setAttribute("error",
                    "New password cannot be empty.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/change-password.jsp")
                    .forward(request, response);
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            request.setAttribute("error",
                    "New password and confirm password do not match.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/change-password.jsp")
                    .forward(request, response);
            return;
        }

        if (newPassword.equals(currentPassword)) {
            request.setAttribute("error",
                    "New password must be different from current password.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/change-password.jsp")
                    .forward(request, response);
            return;
        }

        boolean updated = userService.updatePassword(
                user.getUserId(), newPassword);

        if (updated) {
            request.setAttribute("success",
                    "Password changed successfully. Please log in again.");

            session.invalidate();

            request.getRequestDispatcher(
                    "/WEB-INF/views/login.jsp")
                    .forward(request, response);
        } else {
            request.setAttribute("error",
                    "Unable to change password. Please try again.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/change-password.jsp")
                    .forward(request, response);
        }
    }
}
