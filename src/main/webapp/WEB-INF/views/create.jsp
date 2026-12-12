
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container mt-4">
  <div class="card shadow-sm">

    <div class="card-header bg-primary text-white">
      <h5 class="mb-0">Thêm mới phòng</h5>
    </div>
    <div class="card-body">

      <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">
          <c:out value="${errorMessage}"/>
        </div>
      </c:if>

      <form action="${pageContext.request.contextPath}/room"
            method="post">
        <input type="hidden" name="action" value="create">
        <div class="mb-3">
          <label class="form-label">
            Tên người thuê trọ
            <span class="text-danger">*</span>
          </label>

          <input type="text"
                 name="hireFullName"
                 class="form-control"
                 maxlength="100"
                 value="<c:out value='${room.hireFullName}'/>"
                 placeholder="Nhập tên người thuê"
                 required>
        </div>

        <!-- Chọn Category cha -->
        <div class="mb-3">

          <label class="form-label">
            Danh mục cha
          </label>

          <select name="paymentId" class="form-select">
            <c:forEach var="p"
                       items="${paymentMethods}">

              <option value="${p.id}">
                <c:out value="${p.hireFullName}"/>
              </option>
            </c:forEach>

          </select>

        </div>
        <div class="mb-3">
          <label class="form-label">Số điện thoại</label>

          <input type="text"
                 name="mobile"
                 class="form-control"
                 maxlength="100"
                 value="<c:out value='${room.mobile}'/>"
                 placeholder="Nhập số điện thoái"
                 required>
        </div>

        <div class="mb-3">

          <label class="form-label">Mô tả</label>

          <textarea name="note"
                    class="form-control"
                    rows="4"
                    maxlength="500"
                    placeholder="Nhập mô tả"><c:out value="${room.note}"/></textarea>

        </div>

        <!-- Buttons -->
        <div class="d-flex gap-2">

          <button type="submit" class="btn btn-primary">
            <i class="bi bi-save"></i>
            Lưu dữ liệu
          </button>

          <a href="${pageContext.request.contextPath}/room"
             class="btn btn-secondary">
            Quay lại
          </a>

        </div>

      </form>

    </div>
  </div>

</div>
