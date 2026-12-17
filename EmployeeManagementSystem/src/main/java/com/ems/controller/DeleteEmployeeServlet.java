
package com.ems.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.service.EmployeeService;
import com.ems.service.impl.EmployeeServiceImpl;

@WebServlet("/admin/delete-employee")
public class DeleteEmployeeServlet extends HttpServlet {

    private EmployeeService employeeService;

    @Override
    public void init() throws ServletException {
        employeeService = new EmployeeServiceImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int employeeId = Integer.parseInt(
                request.getParameter("id")
            );

            boolean deleted =
                employeeService.deleteEmployee(employeeId);

            if (deleted) {
                response.sendRedirect(
                    request.getContextPath() +
                    "/admin/dashboard?success=deleted"
                );
            } else {
                response.sendRedirect(
                    request.getContextPath() +
                    "/admin/dashboard?error=delete"
                );
            }

        } catch (NumberFormatException e) {
            response.sendRedirect(
                request.getContextPath() +
                "/admin/dashboard?error=invalid"
            );
        }
    }
}
