
package com.ems.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.ems.model.User;

public class AuthorizationFilter implements Filter {

    @Override
    public void init(FilterConfig config) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
                         throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String path = req.getServletPath();

        HttpSession session = req.getSession(false);

        if (session == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String role = user.getRole();

        if (path.startsWith("/admin/") &&
            !"ADMIN".equals(role)) {

            res.sendRedirect(req.getContextPath() +
                    "/employee/dashboard");

            return;
        }

        if (path.startsWith("/employee/") &&
            !"EMPLOYEE".equals(role)) {

            res.sendRedirect(req.getContextPath() +
                    "/admin/dashboard");

            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {

    }
}
