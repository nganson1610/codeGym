
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<header class="topbar d-flex align-items-center
               justify-content-between px-4">

  <div class="d-flex align-items-center gap-3">

    <button class="btn btn-light d-lg-none"
            id="sidebarToggle">
      <i class="bi bi-list fs-4"></i>
    </button>

    <h5 class="mb-0 fw-bold">Admin Dashboard</h5>

  </div>

  <div class="d-flex align-items-center gap-3">

    <button class="btn btn-light position-relative">
      <i class="bi bi-bell fs-5"></i>
      <span class="notification-dot"></span>
    </button>

    <div class="dropdown">
      <button class="btn d-flex align-items-center gap-2"
              data-bs-toggle="dropdown">
        <span class="fw-semibold"> ${sessionScope.CURRENT_USER.fullName}</span>
        <i class="bi bi-chevron-down"></i>
      </button>
      <ul class="dropdown-menu dropdown-menu-end">

        <li>
          <a class="dropdown-item" href="#">
            Setup
          </a>
        </li>
        <li><hr class="dropdown-divider"></li>
        <li>

          <form method="POST"
                action="${pageContext.request.contextPath}/admin/auth?action=logout">
            <button class="btn btn-danger btn-sm">
              Logout
            </button>
          </form>
        </li>

      </ul>

    </div>

  </div>

</header>
<script type="text/javascript">
  $("dropdown").click(function (){
    sidebar.classList.toggle("show");
  });
</script>