<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Library Management</title>

<!-- Tailwind CSS -->
<script src="https://cdn.tailwindcss.com"></script>

<!-- Google Fonts -->
<link href="https://fonts.googleapis.com/css2?family=Cinzel:wght@400;600;700&family=Playfair+Display:ital,wght@0,400;1,600&display=swap" rel="stylesheet">

<style>
    body {
        margin: 0;
        height: 100vh;
        /* Use local image from webapp/images folder */
        background-image: url('${pageContext.request.contextPath}/images/Lebraryimage.jpg');
        background-size: cover;
        background-position: center;
        background-repeat: no-repeat;
        font-family: 'Playfair Display', serif;
    }

    /* Dark cinematic overlay */
    .overlay {
        background: rgba(15, 5, 5, 0.55);
        position: absolute;
        inset: 0;
    }

    /* Golden border frame */
    .frame {
        border: 2px solid rgba(218, 185, 122, 0.6);
        position: absolute;
        inset: 30px;
    }

    .title-font {
        font-family: 'Cinzel', serif;
        color: #e8d9b5;
        letter-spacing: 4px;
    }

    .nav-link {
        color: #e8d9b5;
        font-size: 16px;
        letter-spacing: 3px;
        padding-bottom: 4px;
        cursor: pointer;
    }

    .nav-link:hover {
        text-decoration: underline;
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

    <!-- Overlay -->
    <div class="overlay"></div>

    <!-- Golden Frame -->
    <div class="frame"></div>

    <!-- Content -->
    <div class="relative z-10 h-full flex flex-col justify-between">

        <!-- ===== NAVBAR ===== -->
        <div class="pt-12 text-center">
            <div class="flex justify-center items-center gap-12 title-font text-4xl md:text-3xl">

                <a href="#login" class="nav-link">ADD BOOK</a>
                <a href="#login" class="nav-link">ISSUE BOOK</a>
                <a href="#login" class="nav-link">RETURN BOOK</a>
                <a href="#login" class="nav-link">AVAILABILITY</a>

                <!-- STUDENTS CLICK DROPDOWN -->
                <div class="relative">
                    <span id="studentBtn" class="nav-link flex items-center gap-1">
                        EMPLOYEES <span class="text-sm">▾</span>
                    </span>

                    <div id="studentMenu"
                         class="hidden absolute left-1/2 -translate-x-1/2 mt-3
                                bg-black/90 border border-yellow-600/50
                                rounded-md min-w-[180px] z-50">

                        <a href="AddStudentData.jsp"
                           class="block px-4 py-2 text-sm text-[#e8d9b5] hover:bg-yellow-600/20">
                            Add Employee
                        </a>

                        <a href="RemoveStudentData.jsp"
                           class="block px-4 py-2 text-sm text-[#e8d9b5] hover:bg-yellow-600/20">
                            Remove Employee
                        </a>
                    </div>
                </div>

            </div>
        </div>


        <!-- ===== LOGIN ===== -->
<div class="relative h-full w-full" id="login">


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


        <!-- ===== FOOTER ===== -->
         <div class="flex justify-between px-20 pb-10 text-sm text-gray-200">
                  <span> </span><span></span> <span></span><span></span>> 
   
                 <a href="${pageContext.request.contextPath}/student_list" class="hover:underline">
                    View Students →
                 </a>
   
                 <a href="${pageContext.request.contextPath}/books-menu" class="hover:underline">
                      View Books →
                 </a>
        </div>

    </div>
</div>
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

