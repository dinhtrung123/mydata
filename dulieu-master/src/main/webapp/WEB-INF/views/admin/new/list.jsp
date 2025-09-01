<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:url var="NewURL" value="/admin/quan-tri/bai-viet/danh-sach" />
<c:url var="APIurl" value="/api/new" />

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Trang chủ</title>
</head>
<body>

	<div class="main-content">
		<form action="<c:url value='/admin/quan-tri/gio-hang/danh-sach'/>"
			id="formSubmit" method="get">

			<div class="main-content-inner">
				<div class="breadcrumbs ace-save-state" id="breadcrumbs">
					<ul class="breadcrumb">
						<li><i class="ace-icon fa fa-home home-icon"></i> <a href="#">Trang
								chủ</a></li>
					</ul>
					<!-- /.breadcrumb -->
				</div>
				<div class="page-content">
					<div class="row">
						<div class="col-xs-12">
							<c:if test="${not empty message}">
								<div class="alert alert-${alert}">${message}</div>

							</c:if>

							<div class="widget-box table-filter">
								<div class="table-btn-controls">
									<div class="pull-right tableTools-container">
										<div class="dt-buttons btn-overlap btn-group">
											<c:url var="createNewURL"
												value="/admin/quan-tri/gio-hang/danh-sach/chitiet" />
											<a flag="info"
												class="dt-button buttons-colvis btn btn-white btn-primary btn-bold"
												data-toggle="tooltip" title='Thêm bài viết'
												href='${createNewURL}'> <span> <i
													class="fa fa-plus-circle bigger-110 purple"></i>
											</span>
											</a>
											<button id="btnDelete" type="button"
												onclick="warningBeforeDelete()"
												class="dt-button buttons-html5 btn btn-white btn-primary btn-bold"
												data-toggle="tooltip" title='Xóa bài viết'>
												<span> <i class="fa fa-trash-o bigger-110 pink"></i>
												</span>
											</button>
										</div>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-xs-12">
									<div class="table-responsive">
										<table class="table table-bordered">
											<thead>
												<tr>
													<th><input type="checkbox" id="checkAll"></th>
													<th>Tên Sản Phẩm</th>
													<th>Số Lượng Sản Phẩm</th>
													<th>Tổng Tiền</th>
													<th>Thâo Tác</th>
												</tr>
											</thead>
											<tbody>
												<c:forEach var="item" items="${listDonHang}">
													<tr>
														<td><input type="checkbox" id="check_${item.id}"
															value="${item.id}"></td>
														<td>${item.hoTen }</td>
														<td>${item.soDienThoai}</td>
														<td>${item.tongTien}</td>
														<td>
															<%--													 <c:url var="editURL" value="/admin-new">--%>
															<%--														 <c:param name="type" value="edit"/>--%>
															<%--														 <c:param name="id" value="${item.id}"/>--%>
															<%--													 </c:url>--%> <c:url var="updateNewURL"
																value="/admin/quan-tri/gio-hang/danh-sach/chitiet">
																<c:param name="id" value="${item.id}" />
															</c:url> <a class="btn btn-sm btn-primary btn-edit"
															data-toggle="tooltip" title="Cập nhật bài viết"
															href='${updateNewURL}'><i
																class="fa fa-pencil-square-o" aria-hidden="true"></i> </a>
														</td>

													</tr>

												</c:forEach>


											</tbody>
										</table>
										<ul class="pagination" id="pagination"></ul>
										<input type="hidden" value="" id="page" name="page"> <input
											type="hidden" value="" id="limit" name="limit">
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</form>
	</div>
	<!-- /.main-content -->
	<script type="text/javascript">
		var totalPage =  ${tongsotrang};
		var currentPage = ${currentPage};
       var limit =${limit} ;
		$(function () {
			window.pagObj = $('#pagination').twbsPagination({
				totalPages: totalPage,
				visiblePages: 10,
                startPage : currentPage ,
				onPageClick: function (event, page) {
					if(currentPage !=page)
					{
						$('#limit').val(limit) ;
						$('#page').val(page) ;
						$('#formSubmit').submit();
					}
				}
			})
		});
		

	</script>
</body>
</html>