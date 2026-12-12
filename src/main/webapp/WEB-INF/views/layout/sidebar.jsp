
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<aside class="sidebar" id="sidebar">

    <div class="sidebar-brand">
        <i class="bi bi-grid-1x2-fill fs-3"></i>
        <span>ADMIN PANEL</span>
    </div>

    <div class="sidebar-menu">

        <small class="menu-title">MENU</small>

        <a href="${pageContext.request.contextPath}/dashboard"
           class="menu-item ${activeMenu == 'dashboard' ? 'active' : ''}">

            <i class="bi bi-speedometer2"></i>
            <span>Dashboard</span>

        </a>

        <a href="${pageContext.request.contextPath}/users"
           class="menu-item ${activeMenu == 'users' ? 'active' : ''}">
            <i class="bi bi-people"></i>
            <span>Quản lys ngươời dùng</span>
        </a>

        <a href="${pageContext.request.contextPath}/room" class="menu-item">
            <i class="bi bi-box-seam"></i>
            <span>Danh sách phòng</span>
        </a>

    </div>

</aside>
