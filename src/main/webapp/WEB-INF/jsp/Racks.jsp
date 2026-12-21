<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.LibraryManagement.LibraryManagement.Model.Racks" %>

<%
    List<Racks> rack = (List<Racks>) request.getAttribute("rack");
    if (rack == null) rack = new ArrayList<>();
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Department Data | Library Management</title>

<script src="https://cdn.tailwindcss.com"></script>
<link href="https://fonts.googleapis.com/css2?family=Cinzel:wght@400;600;700&family=Playfair+Display:wght@400;600&display=swap" rel="stylesheet">

<style>
    body {
        margin: 0;
        height: 100vh;
        font-family: 'Playfair Display', serif;
        background-image: url('${pageContext.request.contextPath}/images/Lebraryimage.jpg');
        background-size: cover;
        background-position: center;
        overflow: hidden;
    }

    .overlay {
        background: rgba(15, 5, 5, 0.6);
        position: absolute;
        inset: 0;
    }

    .frame {
        border: 2px solid rgba(218, 185, 122, 0.6);
        position: absolute;
        inset: 20px;
    }

    h1 {
        font-family: 'Cinzel', serif;
        text-align: center;
        color: #e8d9b5;
        margin: 20px 0;
        font-size: 2.3rem;
        letter-spacing: 2px;
    }

    .table-wrapper {
        max-height: 420px;
        overflow-y: auto;
        width: 85%;
        margin: auto;
        background: rgba(0,0,0,0.65);
        border: 1px solid rgba(218,185,122,0.5);
        border-radius: 8px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        color: #e8d9b5;
    }

    th, td {
        padding: 12px;
        text-align: center;
        border-bottom: 1px solid rgba(218,185,122,0.4);
    }

    th {
        position: sticky;
        top: 0;
        background: rgba(218, 185, 122, 0.9);
        color: #1a0f05;
    }

    tr:hover {
        background-color: rgba(218,185,122,0.2);
    }

    .no-data {
        color: #ffb4b4;
        font-weight: bold;
        text-align: center;
    }
</style>
</head>

<body>

<div class="relative h-full w-full">
    <div class="overlay"></div>
    <div class="frame"></div>

    <div class="relative z-10 pt-6">
        <h1>📚 Library Management Departments</h1>

        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>Rack_ID</th>
                        <th>Department_Name</th>
                    </tr>
                </thead>
                <tbody>
                <% if (rack.isEmpty()) { %>
                    <tr>
                        <td colspan="2" class="no-data">No Department available</td>
                    </tr>
                <% } else { 
                       for (Racks r : rack) { %>
                    <tr>
                        <td><%= r.getRack_ID() %></td>
                        <td><%= r.getDepartment() %></td>
                    </tr>
                <% } } %>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>
