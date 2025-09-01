<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<main id="main" class="">
	<div id="content" class="content-area page-wrapper" role="main">
		<div class="row row-main">
			<div class="large-12 col">
				<div class="col-inner">
					<div class="woocommerce">
						<div class="woocommerce-notices-wrapper"></div>
						<div class="woocommerce-form-coupon-toggle">
							<div class="woocommerce-info message-wrapper">
								<div class="message-container container medium-text-center">
									Bạn có mã ưu đãi? <a href="#" class="showcoupon">Ấn vào đây
										để nhập mã</a>
								</div>
							</div>
						</div>

						<div class="woocommerce-notices-wrapper"></div>
						<div></div>

						<div class="row pt-0 ">
							<div class="large-7 col  ">
								<div id="customer_details">
									<div class="clear">
										<div class="woocommerce-billing-fields">
											<h3>Thông tin thanh toán</h3>
											<div class="woocommerce-billing-fields__field-wrapper">
												<p class="form-row form-row-first validate-required"
													id="billing_first_name_field" data-priority="10">
													<label for="billing_first_name" class="">Họ và tên
														&nbsp;<abbr class="required" title="bắt buộc">*</abbr>
													</label><span class="woocommerce-input-wrapper"> <input
														type="text" class="input-text " id="billing_first_name"
														placeholder="" value="" autocomplete="given-name"></span>
												</p>


												<p
													class="form-row address-field validate-required form-row-wide"
													id="billing_address_1_field" data-priority="50">
													<label for="billing_address_1" class="">Địa
														chỉ&nbsp;<abbr class="required" title="bắt buộc">*</abbr>
													</label><span class="woocommerce-input-wrapper"><input
														type="text" class="input-text " id="billing_address_1"
														placeholder="Địa chỉ" value=""
														autocomplete="address-line1" data-placeholder="Địa chỉ"></span>
												</p>



												<p
													class="form-row address-field validate-state form-row-wide"
													id="billing_state_field" style="display: none"
													data-o_class="form-row form-row-wide address-field validate-state">
													<label for="billing_state" class="">Bang /
														Hạt&nbsp;<span class="optional">(tuỳ chọn)</span>
													</label><span class="woocommerce-input-wrapper"><input
														type="hidden" id="billing_state" placeholder=""
														data-input-classes="" class="hidden"></span>
												</p>
												<p
													class="form-row form-row-wide validate-required validate-phone"
													id="billing_phone_field" data-priority="100">
													<label for="billing_phone" class="">Số điện
														thoại&nbsp;<abbr class="required" title="bắt buộc">*</abbr>
													</label><span class="woocommerce-input-wrapper"> <input
														type="tel" class="input-text " id="billing_phone"
														placeholder="" value="" autocomplete="tel"></span>
												</p>
											</div>
										</div>
									</div>
									<div class="clear">
										<div class="woocommerce-shipping-fields"></div>
										<div class="woocommerce-additional-fields">
											<h3>Thông tin bổ sung</h3>
											<div class="woocommerce-additional-fields__field-wrapper">
												<p class="form-row notes" id="order_comments_field"
													data-priority="">
													<label for="order_comments" class="">Ghi chú đơn
														hàng&nbsp;<span class="optional">(tuỳ chọn)</span>
													</label><span class="woocommerce-input-wrapper"><textarea
															class="input-text " id="order_comments"
															placeholder="Ghi chú về đơn hàng, ví dụ: thời gian hay chỉ dẫn địa điểm giao hàng chi tiết hơn."
															rows="2" cols="5"></textarea></span>
												</p>
											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="large-5 col">
								<div class="col-inner is-well">
									<div class="checkout-sidebar sm-touch-scroll">
										<h3 id="order_review_heading">Đơn hàng của bạn</h3>
										<div id="order_review"
											class="woocommerce-checkout-review-order">
											<table
												class="shop_table woocommerce-checkout-review-order-table">
												<thead>
													<tr>
														<th class="product-name">Sản phẩm</th>
														<th class="product-total">Tạm tính</th>
													</tr>
												</thead>
												<tbody>
													<c:forEach var="item" items="${giohangs}">
														<tr class="cart_item">
															<td class="product-name">

																${item.value.product.tenSanPham}<strong
																class="product-quantity">×&nbsp;${item.value.soLuong}</strong>
															</td>


															<td class="product-total"><span
																class="woocommerce-Price-amount amount"><bdi>${item.value.tongGia}<span
																		class="woocommerce-Price-currencySymbol">₫</span></bdi></span></td>
															<td></td>
														</tr>


													</c:forEach>
												</tbody>

												<tfoot>

													<tr class="cart-subtotal">
														<th>Tạm tính</th>
														<td><span class="woocommerce-Price-amount amount"><bdi
																	id="tongTien">
																<span class="woocommerce-Price-currencySymbol">₫</span></bdi></span>
														</td>
													</tr>

													<tr class="order-total">
														<th>Tổng</th>
														<td><strong><span
																class="woocommerce-Price-amount amount"><bdi
																		id="tongTien2">
																	<span class="woocommerce-Price-currencySymbol">₫</span></bdi></span></strong>
														</td>
													</tr>


												</tfoot>
											</table>
											<div id="payment" class="woocommerce-checkout-payment">
												<ul class="wc_payment_methods payment_methods methods">

													<li class="wc_payment_method payment_method_cod"><input
														id="payment_method_cod" type="radio" class="input-radio"
														checked="checked" value="cod" data-order_button_text="">
														<label for="payment_method_cod"> Trả tiền mặt khi
															nhận hàng (Áp dụng cho khách hàng tại Hà Nội) </label>
														<div class="payment_box payment_method_cod"
															style="display: none;">
															<p>▶ Quý khách vui lòng liên hệ Hotline CSKH : 0522
																50 50 22 sau khi đặt hàng để được xác nhận nhanh hơn.</p>
														</div></li>
													<li class="wc_payment_method payment_method_bacs"><input
														id="payment_method_bacs" type="radio" class="input-radio"
														value="bacs" data-order_button_text=""> <label
														for="payment_method_bacs"> Chuyển khoản ngân hàng
													</label>
														<div class="payment_box payment_method_bacs">
															<p>▶ Thực hiện thanh toán vào ngay tài khoản ngân
																hàng của chúng tôi. Vui lòng sử dụng Mã đơn hàng của bạn
																điền trong phần Nội dung thanh toán. Đơn hàng sẽ đươc
																giao sau khi Hương Phúc An xác nhận chuyển khoản từ
																khách hàng.</p>
														</div></li>
												</ul>
												<div class="form-row place-order">
													<noscript>
														Trình duyệt của bạn không hỗ trợ JavaScript, hoặc nó bị vô
														hiệu hóa, hãy đảm bảo bạn nhấp vào <em>Cập nhật giỏ
															hàng</em> trước khi bạn thanh toán. Bạn có thể phải trả nhiều
														hơn số tiền đã nói ở trên, nếu bạn không làm như vậy. <br />

													</noscript>

													<div class="woocommerce-terms-and-conditions-wrapper">

													</div>


													<button class="button alt" id="place_order">Đặt
														hàng</button>

												</div>
											</div>
										</div>
										<div class="woocommerce-privacy-policy-text">
											<p>
												* Đơn hàng sẽ được hệ thống tiếp nhận và xử lý sau khoảng 15
												- 30 phút.<br> * Sau khi đặt hàng thành công, phí vận
												chuyển sẽ được bộ phận CSKH thông báo trực tiếp thông qua
												tin nhắn hoặc điện thoại.<br> * Email thông tin đơn
												hàng có thể bị các dịch vụ email (Gmail, Outlook, v.v...)
												hiểu nhầm thành thư rác. Trong trường hợp không nhận được
												thông tin đơn hàng qua email, Quý khách vui lòng kiểm tra
												lại thư mục Thư rác (hoặc Spam, Junk, v.v...) trong tài
												khoản của mình.<br> * Thông tin cá nhân của bạn sẽ được
												sử dụng để tăng trải nghiệm sử dụng website, quản lý truy
												cập vào tài khoản của bạn, và cho các mục đích cụ thể khác
												được mô tả trong <a
													href="https://huongphucan.vn/ho-tro-khach-hang/chinh-sach-bao-mat/"
													class="woocommerce-privacy-policy-link" target="_blank">chính
													sách riêng tư</a>.
											</p>
										</div>
									</div>
								</div>
							</div>
						</div>

					</div>
				</div>
			</div>
		</div>
	</div>

</main>
<script src="prototype.js"></script>
<script src="jquery.js"></script>
<script>

	 
    var $j = jQuery.noConflict();
    function currencyFormat(num) {
		 return num.toFixed(0).replace(/(\d)(?=(\d{3})+(?!\d))/g, '$1,')
	 }
    $j(document).ready(function(){
    	$j('#tongTien').html(currencyFormat(${tongTien}));
    	$j('#tongTien2').html(currencyFormat(${tongTien}));
    	var ketqua="";
    	 $j('#place_order').click(function(){
    		 var isGenderMale = $j('#payment_method_bacs').prop('checked');
    	        if(isGenderMale){
    	        	ketqua = $j('#payment_method_bacs').val();
    	        	
    	        }else{
    	        	ketqua	=$j('#payment_method_cod').val();
    	        }
    	        window.location.href = "/web/don-hang"
    	  	  $j.ajax({
    	          type: "POST",
    	          contentType: "application/json",
    	          url: "/api/add-don-hang",
    	          dataType: 'json',
    	          data: JSON.stringify({
    	        	  "hoTen": $j('#billing_first_name').val(),
                      "soDienThoai": $j('#billing_phone').val(),
                      "diaChi": $j('#billing_address_1').val(),
                      "hinhThuc" :ketqua
                     
    	          }),
    	          success: function (data) { 
    	             alert("thanh cong");
    	             
    	          },
    	          error: function (e) {
    	              console.log("ERROR: ", e);
    	          }
    	      });
    
    	      
    	    });
    	
    	    
    	});

</script>