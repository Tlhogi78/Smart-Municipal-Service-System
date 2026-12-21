<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.municipal.model.ServiceRequest" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Municipal Service Requests</title>
    </head>
    <body>

        <h1>Municipal Service Requests</h1>

        <table border="1" cellpadding="10">
            <tr>
                <th>Request ID</th>
                <th>Citizen Name</th>
                <th>Email</th>
                <th>Service Type</th>
                <th>Description</th>
                <th>Address</th>
                <th>Status</th>
            </tr>

            <%
                List<ServiceRequest> requests =
                    (List<ServiceRequest>) request.getAttribute("requests");

                if (requests != null && !requests.isEmpty()) {

                    for (ServiceRequest serviceRequest : requests) {
            %>

            <tr>
                <td><%= serviceRequest.getRequestId() %></td>
                <td><%= serviceRequest.getCitizenName() %></td>
                <td><%= serviceRequest.getEmail() %></td>
                <td><%= serviceRequest.getServiceType() %></td>
                <td><%= serviceRequest.getDescription() %></td>
                <td><%= serviceRequest.getAddress() %></td>
                <td><%= serviceRequest.getStatus() %></td>
            </tr>

            <%
                    }

                } else {
            %>

            <tr>
                <td colspan="7">No service requests found.</td>
            </tr>

            <%
                }
            %>

        </table>

    </body>
</html>
