package com.municipal.servlet;

import com.municipal.dao.ServiceRequestDAO;
import com.municipal.model.ServiceRequest;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.ServletConfig;
import java.io.IOException;

import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

@WebServlet("/submitRequest")
public class ServiceRequestServlet extends HttpServlet {

    private ServiceRequestDAO requestDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);

        WebApplicationContext context
                = WebApplicationContextUtils.getWebApplicationContext(
                        getServletContext());

        requestDAO = context.getBean(ServiceRequestDAO.class);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String citizenName = request.getParameter("citizenName");
        String email = request.getParameter("email");
        String serviceType = request.getParameter("serviceType");
        String description = request.getParameter("description");
        String address = request.getParameter("address");

        ServiceRequest serviceRequest = new ServiceRequest(
                citizenName,
                email,
                serviceType,
                description,
                address
        );

        boolean success
                = requestDAO.addServiceRequest(serviceRequest);

        if (success) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/request-form.html?success=true");
        } else {
            response.sendRedirect(
                    request.getContextPath()
                    + "/request-form.html?error=true");
        }
    }
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<ServiceRequest> requests
                = requestDAO.getAllServiceRequests();

        request.setAttribute("requests", requests);

        request.getRequestDispatcher(
                "/WEB-INF/jsp/service-request.jsp")
                .forward(request, response);
    }
}


