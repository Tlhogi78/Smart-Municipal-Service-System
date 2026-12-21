package com.municipal.servlet;

import com.municipal.dao.ServiceRequestDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

@WebServlet("/viewRequests")
public class ViewRequestsServlet extends HttpServlet {

    private ServiceRequestDAO requestDAO;

    @Override
    public void init() throws ServletException {
        WebApplicationContext context
                = WebApplicationContextUtils.getWebApplicationContext(
                        getServletContext());

        requestDAO = context.getBean(ServiceRequestDAO.class);
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute(
                "requests",
                requestDAO.getAllServiceRequests()
        );

        request.getRequestDispatcher(
                "/WEB-INF/jsp/service-request.jsp"
        ).forward(request, response);
    }
}
