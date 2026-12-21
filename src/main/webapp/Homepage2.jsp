<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Library of Antique Literature</title>

<script src="https://cdn.tailwindcss.com"></script>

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
        background: rgba(10, 5, 5, 0.65);
        position: absolute;
        inset: 0;
    }

    .frame {
        border: 2px solid rgba(218, 185, 122, 0.6);
        position: absolute;
        inset: 25px;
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
        border-bottom: 1px solid rgba(218,185,122,0.8);
    }
</style>
</head>

<body>

<div class="relative h-full w-full">
    <div class="overlay"></div>
    <div class="frame"></div>

    <div class="relative z-10 h-full flex flex-col justify-between">

        <!-- ================= NAVBAR ================= -->
        <div class="pt-12 text-center">
            <div class="flex justify-center items-center gap-16 title-font text-2xl md:text-3xl">

                <a href="Addbook.jsp" class="nav-link">ADD BOOK</a>
                <a href="Issuebook.jsp" class="nav-link">ISSUE BOOK</a>
                <a href="Returnbook.jsp" class="nav-link">RETURN BOOK</a>
                <a href="BookAvailability.jsp" class="nav-link">AVAILABILITY</a>

                <!-- STUDENTS CLICK DROPDOWN -->
                <div class="relative">
                    <span id="studentBtn" class="nav-link flex items-center gap-1">
                        STUDENTS <span class="text-sm">▾</span>
                    </span>

                    <div id="studentMenu"
                         class="hidden absolute left-1/2 -translate-x-1/2 mt-3
                                bg-black/90 border border-yellow-600/50
                                rounded-md min-w-[180px] z-50">

                        <a href="AddStudentData.jsp"
                           class="block px-4 py-2 text-sm text-[#e8d9b5] hover:bg-yellow-600/20">
                            Add Student
                        </a>

                        <a href="RemoveStudentData.jsp"
                           class="block px-4 py-2 text-sm text-[#e8d9b5] hover:bg-yellow-600/20">
                            Remove Student
                        </a>
                    </div>
                </div>

            </div>
        </div>

        <!-- ================= CENTER TITLE ================= -->
        <div class="text-center">
            <p class="title-font text-3xl mb-2">LIBRARY</p>
            <p class="title-font text-xl mb-3">IS A</p>
            <h1 class="title-font text-5xl md:text-6xl font-semibold">
                RESOURCE FOR KNOWLEDGE
            </h1>
        </div>

        <!-- ================= FOOTER ================= -->
        <div class="flex justify-end gap-10 px-20 pb-10 text-sm text-gray-200">
             <a href="${pageContext.request.contextPath}/department_list" class="hover:underline">
                View Department Details →
            </a>
        
            <a href="${pageContext.request.contextPath}/student_list" class="hover:underline">
                View Students →
            </a>
            <a href="${pageContext.request.contextPath}/books-menu" class="hover:underline">
                View Books →
            </a>
            <a href="${pageContext.request.contextPath}/issue_book_details" class="hover:underline">
                View Issue Books Details →
            </a>
            
        </div>

    </div>
</div>

<!-- ================= DROPDOWN SCRIPT ================= -->
<script>
    const btn = document.getElementById("studentBtn");
    const menu = document.getElementById("studentMenu");

    btn.addEventListener("click", (e) => {
        e.stopPropagation();
        menu.classList.toggle("hidden");
    });

    document.addEventListener("click", () => {
        menu.classList.add("hidden");
    });
</script>

</body>
</html>
