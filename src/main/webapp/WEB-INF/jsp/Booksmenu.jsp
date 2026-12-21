<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.LibraryManagement.LibraryManagement.Model.Booksmenu" %>

<%
    List<Booksmenu> books = (List<Booksmenu>) request.getAttribute("books");
    if (books == null) books = new ArrayList<>();
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Books Menu | Library Management</title>

<!-- Tailwind CSS -->
<script src="https://cdn.tailwindcss.com"></script>

<!-- Google Fonts -->
<link href="https://fonts.googleapis.com/css2?family=Cinzel:wght@400;600;700&family=Playfair+Display:wght@400;600&display=swap" rel="stylesheet">

<style>
    body {
        margin: 0;
        min-height: 100vh;
        font-family: 'Playfair Display', serif;
        background-image: url('${pageContext.request.contextPath}/images/Lebraryimage.jpg');
        background-size: cover;
        background-position: center;
        background-repeat: no-repeat;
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
        margin: 30px 0;
        font-size: 2.5rem;
        letter-spacing: 2px;
    }

    /* ===== Scrollable Table Wrapper ===== */
    .table-wrapper {
        max-height: 420px;          /* controls scroll height */
        overflow-y: auto;           /* vertical scroll */
        width: 80%;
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
        position: sticky;           /* sticky header */
        top: 0;
        background-color: rgba(218, 185, 122, 0.9);
        color: #1a0f05;
        z-index: 2;
    }

    tr:hover {
        background-color: rgba(218,185,122,0.2);
    }

    .no-data {
        color: #ffb4b4;
        font-weight: bold;
        text-align: center;
        padding: 15px 0;
    }

    /* Scrollbar styling */
    .table-wrapper::-webkit-scrollbar {
        width: 8px;
    }

    .table-wrapper::-webkit-scrollbar-thumb {
        background: rgba(218,185,122,0.6);
        border-radius: 4px;
    }
</style>
</head>

<body>
<div class="relative min-h-screen w-full">
    <div class="overlay"></div>
    <div class="frame"></div>

    <div class="relative z-10 pt-10 pb-20">

        <h1>📚 Library Management Books Menu</h1>
        
        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>Book ID</th>
                        <th>Book Name</th>
                        <th>Rack ID</th>
                    </tr>
                </thead>
                <tbody>
                <% if (books.isEmpty()) { %>
                    <tr>
                        <td colspan="3" class="no-data">No books available</td>
                    </tr>
                <% } else { %>
                    <% for (Booksmenu book : books) { %>
                        <tr>
                            <td><%= book.getBook_ID() %></td>
                            <td><%= book.getBook_Name() %></td>
                            <td><%= book.getRack_ID() %></td>
                        </tr>
                    <% } %>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>
