
package com.ems.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;
import com.ems.service.impl.EmployeeServiceImpl;

@WebServlet("/admin/search-employee")
public class SearchEmployeeServlet extends HttpServlet {

    private EmployeeService employeeService;

    @Override
    public void init() throws ServletException {
        employeeService = new EmployeeServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        if (keyword == null || keyword.trim().isEmpty()) {

            response.sendRedirect(
                request.getContextPath() + "/admin/dashboard"
            );

            return;
        }

        List<Employee> employees =
            employeeService.searchEmployees(keyword.trim());

        request.setAttribute("employees", employees);
        request.setAttribute("keyword", keyword);

        request.getRequestDispatcher(
            "/WEB-INF/views/admin-dashboard.jsp"
        ).forward(request, response);
    }
}
