<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.dao.pojo.Demo" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Demo Requests</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f9f9f9;
            margin: 0;
            padding: 0;
        }

        h2 {
            text-align: center;
            color: #333;
            margin-top: 30px;
        }

        form {
            text-align: center;
            margin-top: 20px;
        }

        label {
            font-size: 16px;
            margin-right: 10px;
        }

        select {
            padding: 8px 12px;
            font-size: 15px;
            border-radius: 5px;
            border: 1px solid #ccc;
            outline: none;
        }

        button {
            padding: 8px 16px;
            font-size: 15px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            margin-left: 10px;
        }

        button:hover {
            background-color: #0056b3;
        }

        table {
            border-collapse: collapse;
            width: 80%;
            margin: 40px 230px;
            background-color: white;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
            border-radius: 8px;
            overflow: hidden;
        }

        th, td {
            padding: 14px 16px;
            border-bottom: 1px solid #eee;
            text-align: center;
            font-size: 15px;
        }

        th {
            background-color: #007bff;
            color: white;
        }

        tr:hover {
            background-color: #f1f1f1;
        }

        .pagination {
            text-align: center;
            margin-bottom: 40px;
        }

        .pagination a {
            text-decoration: none;
            color: #007bff;
            padding: 8px 12px;
            border: 1px solid #ccc;
            margin: 0 4px;
            border-radius: 4px;
        }

        .pagination a:hover {
            background-color: #007bff;
            color: white;
        }

        .pagination a.active {
            font-weight: bold;
            background-color: #007bff;
            color: white;
            border: none;
        }

        .no-data {
            text-align: center;
            color: red;
            font-size: 16px;
            margin-top: 30px;
        }
    </style>
</head>
<body>
<jsp:include page="adminSidebar.jsp" />

<h2>Scheduled Demo Requests</h2>

<%
    String selectedCourse = (String) request.getAttribute("selectedCourse");
%>

<form action="scheduledDemosServlet" method="get">
    <label>Category</label>
    <select name="course">
        <option value="">Select</option>
        <option value="JFS">Java Full Stack</option>
        <option value="MFS">MERN / MEAN Full Stack</option>
        <option value="Devops">Devops</option>
        <option value="PFS">Python Full Stack</option>
    </select>
    <button type="submit">Get</button>
</form>

<%
    List<Demo> demoList = (List<Demo>) request.getAttribute("demoList");
    if (demoList != null && !demoList.isEmpty()) {
%>
    <table>
        <tr>
            <th>Name</th>
            <th>Email</th>
            <th>Mobile</th>
            <th>Address</th>
            <th>Course</th>
            <th>Schedule Date</th>
        </tr>
        <%
        	
            for (Demo demo : demoList) {
        %>
        <tr>
            <td><%= demo.getName() %></td>
            <td><%= demo.getEmail() %></td>
            <td><%= demo.getNumber() %></td>
            <td><%= demo.getAddress() %></td>
            <td><%= demo.getCourse() %></td>
            <td><%= demo.getDate() %></td>
        </tr>
        <%
            }
        %>
    </table>
<%
    } else {
%>
    <p class="no-data">No demo requests found.</p>
<%
    }
%>

<%
    Integer currentPage = (Integer) request.getAttribute("currentPage");
    Integer totalPages = (Integer) request.getAttribute("totalPages");

    String courseParam = (selectedCourse != null && !selectedCourse.isEmpty())
                         ? "&course=" + selectedCourse
                         : "";
    if (currentPage != null && totalPages != null && totalPages > 1) {
%>
    <div class="pagination">
        <%
            for (int i = 1; i <= totalPages; i++) {
                String activeClass = (i == currentPage) ? "active" : "";
        %>
            <a href="scheduledDemosServlet?page=<%= i %><%= courseParam %>" class="<%= activeClass %>">
                <%= i %>
            </a>
        <%
            }
        %>
    </div>
<%
    }
%>

</body>
</html>
