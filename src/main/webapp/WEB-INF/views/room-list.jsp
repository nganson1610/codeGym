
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

  <form action="${pageContext.request.contextPath}/room"
        method="post">
    <input type="hidden" name="action" value="search">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <input type="text"
             name="keyword"
             class="form-control"
             maxlength="50"
             placeholder="keyword"
             required>
      <button type="submit"
              class="btn btn-primary">
         Tìm kiếm
      </button>
    </div>

  </form>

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
      <tr>
        <td>${item.stt}</td>
        <td>PT-${item.id}</td>
        <td>${item.hireFullName}</td>
        <td>${item.mobile}</td>
        <td>${item.startDate}</td>
        <td>${item.paymentName}</td>
        <td>${item.note}</td>
        <td>
          <input type="checkbox"
                 name="roomIds"
                 value="${item.id}"
                 class="form-check-input room-checkbox"
                 onclick="setIds(this)"
          >
        </td>
      </tr>

      </c:forEach>
      <tr>
        <td colspan="8" style="text-align: right">
          <button type="button"
                  class="btn btn-danger btn-sm"
                  onclick="confirmDelete()">
            <i class="bi bi-trash"></i> Xóa
          </button>
        </td>
      </tr>
    </table>
  </div>

</div>



<!-- DELETE MODAL -->
<div class="modal fade" id="deleteModal" tabindex="-1"
     aria-labelledby="deleteModalLabel" aria-hidden="true">

  <div class="modal-dialog modal-dialog-centered">
    <div class="modal-content">

      <div class="modal-header">
        <h5 class="modal-title" id="deleteModalLabel">
          Xác nhận xóa phòng
        </h5>

        <button type="button" class="btn-close"
                data-bs-dismiss="modal"></button>
      </div>

      <div class="modal-body">
        <div class="text-center mb-3">
          <i class="bi bi-exclamation-triangle text-danger"
             style="font-size: 50px;"></i>
        </div>

        <p class="text-center mb-1">
          Bạn có chắc chắn muốn xóa?
        </p>

        <p class="text-center fw-bold text-danger"
           id="deleteRoomName"></p>

        <p class="text-center text-muted small">
          Hành động này không thể hoàn tác.
        </p>
      </div>

      <div class="modal-footer">
        <button type="button"
                class="btn btn-secondary"
                data-bs-dismiss="modal">
          Hủy
        </button>

        <form action="${pageContext.request.contextPath}/room"
              method="post">

          <input type="hidden" name="action" value="delete">
          <input type="hidden" name="deleteRoomId" id="deleteRoomId">

          <button type="submit" class="btn btn-danger">
            <i class="bi bi-trash"></i> Xác nhận xóa
          </button>
        </form>
      </div>

    </div>
  </div>
</div>

<script >
  function confirmDelete() {
    const modal = new bootstrap.Modal(
            document.getElementById("deleteModal")
    );

    modal.show();
  }
  function setIds(element){
    if(element.checked){
      if($("#deleteRoomId").val() == ""){
        $("#deleteRoomId").val(element.value);
      }else{
        var roomIds = $("#deleteRoomId").val() + ";" + element.value;
        $("#deleteRoomId").val(roomIds);
      }
    }
    else{
      var roomIds = $("#deleteRoomId").val();
      var deleteId = element.value;
      roomIds = roomIds.split(";")
              .filter(item => item !== deleteId)
              .join(";");
      $("#deleteRoomId").val(roomIds);
    }
  }
</script>