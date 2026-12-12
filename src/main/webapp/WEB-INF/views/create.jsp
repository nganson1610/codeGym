
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container mt-4">
  <div class="card shadow-sm">

    <div class="card-header bg-primary text-white">
      <h5 class="mb-0">Thêm mới phòng</h5>
    </div>


    <div class="card-body">
      <c:if test="${not empty sessionScope.errorMessage}">

        <div class="alert alert-success alert-dismissible fade show">

          <c:out value="${sessionScope.errorMessage}"/>

          <button type="button"
                  class="btn-close"
                  data-bs-dismiss="alert">
          </button>

        </div>

        <c:remove var="errorMessage" scope="session"/>

      </c:if>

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
                 maxlength="50"
                 minlength="5"
                 placeholder="Nhập tên người thuê"
                 required>
        </div>

        <!-- Chọn Category cha -->
        <div class="mb-3">

          <label class="form-label">
            Phương thức thanh toán
          </label>

          <select name="paymentId" class="form-select" required>
            <option value="">-- Chọn phương thức thanh toán --</option>

            <c:forEach var="p" items="${paymentMethods}">
              <option value="${p.id}">
                <c:out value="${p.paymentName}" />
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

                 placeholder="Nhập số điện thoái"
                 required>
        </div>

        <div class="mb-3">
          <label for="start_date" class="form-label">
            Ngày bắt đầu thuê
          </label>

          <input type="date"
                 class="form-control"
                 id="start_date"
                 name="start_date"
                 required>
        </div>

        <div class="mb-3">

          <label class="form-label">Mô tả</label>

          <textarea name="note"
                    class="form-control"
                    rows="4"
                    maxlength="200"
                    placeholder="Nhập mô tả"></textarea>

        </div>

        <!-- Buttons -->
        <div class="d-flex gap-2">

          <button type="submit" class="btn btn-primary">
            <i class="bi bi-save"></i>
            Lưu dữ liệu
          </button>

          <a href="${pageContext.request.contextPath}/room"
             class="btn btn-secondary">
            HỦY
          </a>

        </div>

      </form>

    </div>
  </div>

</div>
