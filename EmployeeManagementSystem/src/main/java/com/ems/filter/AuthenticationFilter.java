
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

public class AuthenticationFilter implements Filter {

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

        // Allow public pages and resources
        if (path.equals("/login") ||
            path.equals("/register") ||
            path.equals("/home") ||
            path.equals("/index.jsp") ||
            path.startsWith("/css/") ||
            path.startsWith("/images/") ||
            path.equals("/logout")) {

            chain.doFilter(request, response);
            return;
        }

        // Check logged-in user
        HttpSession session = req.getSession(false);

        if (session == null ||
            session.getAttribute("loggedInUser") == null) {

            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
