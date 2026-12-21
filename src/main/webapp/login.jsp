<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>User Login | Library Management</title>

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
        font-size: 2rem;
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

    .link-group {
        text-align: center;
        margin-top: 15px;
    }

    .link-group a {
        color: #c2a45f;
        text-decoration: none;
        margin: 0 10px;
    }
</style>
</head>

<body>

<div class="relative h-full w-full">

    <div class="overlay"></div>
    <div class="frame"></div>

    <div class="relative z-10 h-full flex items-center justify-center">

        <div class="form-box">
            <h2 class="title-font">USER LOGIN</h2>

            <form id="loginForm" action="${pageContext.request.contextPath}/login" method="post">

                <label>Email:</label>
                <input type="text" name="Email" id="Email" required>

                <label>Password:</label>
                <input type="password" name="Password" id="Password" required>

                <button type="submit">Login</button>

                <div class="link-group">
                    <a href="ForwardPassword.jsp">Forgot Password</a>
                    <a href="AddEmployee.jsp">Sign Up</a>
                </div>

                <!-- Inline Error -->
                <div class="error">
                    <c:if test="${not empty errorMsg}">
                        ${errorMsg}
                    </c:if>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- Alert Message -->
<c:if test="${not empty errorMsg}">
    <script>
        alert("${errorMsg}");
    </script>
</c:if>

<!-- Client-side Validation -->
<script>
    const form = document.getElementById('loginForm');
    const errorDiv = document.querySelector('.error');

    form.addEventListener('submit', function(event) {
        errorDiv.textContent = "";

        if (!Email.value.trim() || !Password.value.trim()) {
            event.preventDefault();
            errorDiv.textContent = "All fields are required!";
        }
    });
</script>

</body>
</html>
