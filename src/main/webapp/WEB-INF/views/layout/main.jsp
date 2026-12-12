
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">

<head>

  <meta charset="UTF-8">

  <meta name="viewport"
        content="width=device-width, initial-scale=1">

  <title>Admin Dashboard</title>

  <!-- Bootstrap CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">

  <!-- Bootstrap Icons -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css"
        rel="stylesheet">

  <!-- Custom CSS -->
  <link rel="stylesheet"
        href="${pageContext.request.contextPath}/assets/css/admin.css">
  <script
          src="https://code.jquery.com/jquery-3.8.0.js"
          integrity="sha256-/kBJEgNvXFuC0vfFREdzfv7vyPT1es3X+YuHXzwOmtA="
          crossorigin="anonymous"></script>
</head>

<body>

<div class="admin-wrapper">

  <!-- Sidebar -->
  <jsp:include page="sidebar.jsp"/>

  <!-- Main area -->
  <div class="main-area">

    <!-- Header -->
    <jsp:include page="header.jsp"/>

    <!-- Content -->
    <main class="content">

      <jsp:include page="${contentPage}"/>

    </main>

    <!-- Footer -->
    <jsp:include page="footer.jsp"/>

  </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

<!-- Custom JS -->
<script>
  const toggle = document.getElementById("sidebarToggle");
  const sidebar = document.getElementById("sidebar");

  if (toggle && sidebar) {
    toggle.addEventListener("click", function () {
      sidebar.classList.toggle("show");
    });
  }
</script>

</body>

</html>
