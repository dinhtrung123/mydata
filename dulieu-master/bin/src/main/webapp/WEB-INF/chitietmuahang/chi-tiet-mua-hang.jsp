


<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<div class="table-responsive">
	<table class="table table-bordered">
		<thead>
			<tr>
				<th><input type="checkbox" id="checkAll"></th>
				<th>Tên Sản Phẩm</th>
				<th>Số Lượng Sản Phẩm</th>
				<th>Giá</th>
				<th>Tổng Giá</th>
				<th>Ngày Đặt</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="item" items="${donHangChiTiets}">
				<tr>
					<td><input type="checkbox" id="check_${item.id}"
						value="${item.id}"></td>
					<td>${item.tenSanPham}</td>
					<td>${item.soLuongSanPham}</td>
					<td>${item.giaBan}</td>
					<td>${item.soTien}</td>
					<td>${item.createddate}</td>
					<td><c:url var="editURL" value="/admin-new">

							<c:param name="id" value="${item.id}" />
						</c:url> <c:url var="updateNewURL" value="/quan-tri/bai-viet/chinh-sua">
							<c:param name="id" value="${item.id}" />
						</c:url> <a class="btn btn-sm btn-primary btn-edit" data-toggle="tooltip"
						title="Cập nhật bài viết" href='${updateNewURL}'><i
							class="fa fa-pencil-square-o" aria-hidden="true"></i> </a></td>

				</tr>

			</c:forEach>


		</tbody>
	</table>
</div>