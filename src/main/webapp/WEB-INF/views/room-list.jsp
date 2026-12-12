
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container mt-4">

  <div class="d-flex justify-content-between align-items-center mb-3">
    <h4>Danh sách phòng cho thuê</h4>
    <a href="${pageContext.request.contextPath}/room?action=create"
       class="btn btn-primary">
      <i class="bi bi-plus-circle"></i>
      Thêm mới
    </a>
  </div>
  <div class="card-body">
    <table class="table table-bordered table-hover align-middle">
      <thead class="table-light">

      <tr>
        <th width="70">STT</th>
        <th>Mã phòng trọ</th>
        <th>Tên người thuê trọ</th>
        <th>Số điện thoại</th>
        <th>Ngày bắt đầu thuê</th>
        <th width="130">Hình thức thanh toán</th>
        <th class="text-center">Ghi chú</th>
        <th></th>
      </tr>
      </thead>
      <tbody>

      <c:forEach var="item" items="${rooms}">
      <td>${item.id}</td>
      <td>PT-${item.id}</td>
      <td>${item.hireFullName}</td>
      <td>${item.mobile}</td>
      <td>${item.startDate}</td>
      <td>${item.paymentName}</td>
      <td>${item.note}</td>
      <td>
        <a href="${pageContext.request.contextPath}/room?action=delete"
           class="btn btn-primary">
          <i class="bi bi-plus-circle"></i>
          Xóa
        </a>
      </td>
      </c:forEach>
    </table>
  </div>

</div>
