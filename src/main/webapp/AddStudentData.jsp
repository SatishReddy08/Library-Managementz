<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Add Student | Library Management</title>

<!-- Tailwind CSS -->
<script src="https://cdn.tailwindcss.com"></script>

<!-- Google Fonts -->
<link href="https://fonts.googleapis.com/css2?family=Cinzel:wght@400;600;700&family=Playfair+Display:wght@400;600&display=swap" rel="stylesheet">

<style>
    body {
        margin: 0;
        height: 100vh;
        background-image: url('${pageContext.request.contextPath}/images/Lebraryimage.jpg');
        background-size: cover;
        background-position: center;
        background-repeat: no-repeat;
        font-family: 'Playfair Display', serif;
    }

    .overlay {
        background: rgba(15, 5, 5, 0.6);
        position: absolute;
        inset: 0;
    }

    .frame {
        border: 2px solid rgba(218, 185, 122, 0.6);
        position: absolute;
        inset: 30px;
    }

    .title-font {
        font-family: 'Cinzel', serif;
        color: #e8d9b5;
        letter-spacing: 4px;
        text-align: center;
        margin-bottom: 20px;
    }

    .form-box {
        background: rgba(0, 0, 0, 0.65);
        border: 1px solid rgba(218, 185, 122, 0.5);
        padding: 30px;
        border-radius: 8px;
        width: 380px;
    }

    .form-box label {
        display: block;
        color: #e8d9b5;
        font-size: 14px;
        letter-spacing: 1px;
        margin-top: 15px;
    }

    .form-box input {
        width: 100%;
        padding: 10px;
        margin-top: 5px;
        background: rgba(255,255,255,0.1);
        border: 1px solid rgba(218,185,122,0.4);
        color: #fff;
        border-radius: 5px;
    }

    .form-box button {
        background-color: #c2a45f;
        color: #1a0f05;
        padding: 10px;
        width: 100%;
        margin-top: 25px;
        font-weight: bold;
        letter-spacing: 2px;
        border-radius: 5px;
        cursor: pointer;
    }

    .form-box button:hover {
        background-color: #e8d9b5;
    }

    .error {
        color: #ffb4b4;
        font-size: 13px;
        margin-top: 12px;
        text-align: center;
    }
</style>
</head>

<body>

<div class="relative h-full w-full">

    <div class="overlay"></div>
    <div class="frame"></div>

    <div class="relative z-10 h-full flex items-center justify-center">

        <div class="form-box">
            <h2 class="title-font text-2xl">ADD STUDENTS</h2>

            <form id="AddstudentForm"
                  action="${pageContext.request.contextPath}/add_student"
                  method="post">

                <label>Student Name:</label>
                <input type="text" name="student_Name" required>

                <label>Email:</label>
                <input type="email" name="email" required>

                <label>Course:</label>
                <input type="text" name="course" required>

                <label>Year:</label>
                <input type="number" name="year" required>

                <button type="submit">ADD STUDENT</button>
                <div class="error" id="errorMessage"></div>
            </form>
        </div>
    </div>
</div>

<!-- ✅ ALERT MESSAGE FROM CONTROLLER -->
<c:if test="${not empty msg}">
    <script>
        alert("${msg}");
    </script>
</c:if>

<!-- ✅ SIMPLE CLIENT-SIDE VALIDATION -->
<script>
    const form = document.getElementById("AddstudentForm");
    const errorMessage = document.getElementById("errorMessage");

    form.addEventListener("submit", function (e) {
        errorMessage.textContent = "";

        const inputs = form.querySelectorAll("input");
        for (let input of inputs) {
            if (!input.value.trim()) {
                e.preventDefault();
                errorMessage.textContent = "⚠ All fields are required.";
                return;
            }
        }
    });
</script>

</body>
</html>
