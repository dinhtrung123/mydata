<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<main id="main" class="">
	<div class="row category-page-row">
		<div class="col large-9">
			<div class="shop-container">
				<div class="term-description">
					<!-- <p>
						Hương Nhang Thảo Mộc được sản xuất từ 100% nguyên liệu từ thiên
						nhiên như: Tăm tre, <a
							href="https://huongphucan.vn/bai-viet/cay-boi-loi/"
							target="_blank" rel="noopener noreferrer">Vỏ Cây Bời Lời</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/cam-thao/" target="_blank"
							rel="noopener noreferrer">Cam Thảo</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/bo-ket/" target="_blank"
							rel="noopener noreferrer">Bồ Kết</a>, <a
							href="https://huongphucan.vn/bai-viet/hoang-dan/">Hoàng Đàn</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/thao-qua/" target="_blank"
							rel="noopener noreferrer">Thảo Quả</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/cay-huong-bai/"
							target="_blank" rel="noopener noreferrer">Rễ Hương Bài</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/nhua-thau-nguyen-lieu-dac-biet-lam-nen-huong-nhang-thuoc-bac/"
							target="_blank" rel="noopener noreferrer">Nhựa Sau</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/hoa-ngau-kho/"
							target="_blank" rel="noopener noreferrer">Hoa Ngâu</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/nhuc-dau-khau/"
							target="_blank" rel="noopener noreferrer">Nhục Đậu Khấu</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/dai-hoang/" target="_blank"
							rel="noopener noreferrer">Đại Hoàng</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/dinh-huong/"
							target="_blank" rel="noopener noreferrer">Đinh Hương</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/te-tan/" target="_blank"
							rel="noopener noreferrer">Tế Tân</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/hoa-hoi/" target="_blank"
							rel="noopener noreferrer">Hoa Hồi</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/nhua-tram/" target="_blank"
							rel="noopener noreferrer">Nhựa Trám</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/xuyen-khung/"
							target="_blank" rel="noopener noreferrer">Xuyên Khung</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/tieu-hoi-huong/"
							target="_blank" rel="noopener noreferrer">Tiểu Hồi</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/tuyet-tung/"
							target="_blank" rel="noopener noreferrer">Tuyết Tùng</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/duong-quy/" target="_blank"
							rel="noopener noreferrer">Đương Quy</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/vo-que-quan/"
							target="_blank" rel="noopener noreferrer">Vỏ Quế Quan</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/trac-bach-diep/"
							target="_blank" rel="noopener noreferrer">Trắc Bách Diệp</a>,&nbsp;<a
							href="https://huongphucan.vn/bai-viet/song-ly-to/"
							target="_blank" rel="noopener noreferrer">Song Ly</a>.
					</p>
					<p>
						Tất cả những <a
							href="https://huongphucan.vn/san-pham-huong-nhang/"
							target="_blank" rel="noopener noreferrer">sản phẩm Hương
							(Nhang) Thảo Mộc</a> do <a href="https://huongphucan.vn/"
							target="_blank" rel="noopener noreferrer">Phúc An</a> sản xuất
						đều đạt chất lượng là <a
							href="https://huongphucan.vn/tu-khoa-san-pham/huong-sach/"
							target="_blank" rel="noopener noreferrer">hương (nhang) sạch</a>
						và được kiểm nghiệm chặt chẽ, nghiêm ngặt. Với mùi thơm tổng hòa
						của các vị thảo mộc tự nhiên khi sử dụng ít khói, không gây kích
						ứng mắt mũi, không đậu tàn (cong tàn). Sản phẩm được dùng phổ biến
						tại các gia đình, văn phòng, chung cư sử dụng máy lạnh (điều hòa).
					</p> -->
				</div>
				<div class="woocommerce-notices-wrapper"></div>
				<div
					class="products row row-small large-columns-3 medium-columns-2 small-columns-1 has-shadow row-box-shadow-1 row-box-shadow-2-hover">
					<c:forEach var="item" items="${model}">
						<div
							class="product-small col has-hover product type-product post-661 status-publish last instock product_cat-huong-nhang-thao-moc product_cat-huong-nhang-vong product_tag-huong-nhang-sach product_tag-huong-vong-24h product_tag-pa-hv68 has-post-thumbnail shipping-taxable purchasable product-type-simple">
							<div class="col-inner">
								<div class="badge-container absolute left top z-1"></div>
								<div class="product-small box ">
									<div class="box-image">
										<div class="image-zoom">
											<a href="/web/chi-tiet-san-pham?id=${item.id}"> <img
												width="300" height="300" src="${item.img}"
												class="attachment-woocommerce_thumbnail size-woocommerce_thumbnail"
												alt="hương sạch nhang sạch Phúc An sản phẩm hương nhang vòng thảo mộc thiên nhiên"
												loading="lazy" srcset=""
												sizes="(max-width: 300px) 100vw, 300px">
											</a>
										</div>
										<div class="image-tools is-small top right show-on-hover"></div>
										<div
											class="image-tools is-small hide-for-small bottom left show-on-hover"></div>
										<div
											class="image-tools grid-tools text-center hide-for-small bottom hover-slide-in show-on-hover">
											<a href="?add-to-cart=661" data-quantity="1"
												class="add-to-cart-grid no-padding is-transparent product_type_simple add_to_cart_button ajax_add_to_cart"
												data-product_id="661" data-product_sku="PA-HV68"
												aria-label="Thêm “Hương Nhang Vòng (1 ngày)” vào giỏ hàng"
												rel="nofollow"><div
													class="cart-icon tooltip is-small tooltipstered">
													<strong>+</strong>
												</div></a> <a class="quick-view quick-view-added" data-prod="661"
												href="#quick-view">Xem nhanh</a>
										</div>
									</div>
									<div
										class="box-text box-text-products text-center grid-style-2">
										<div class="title-wrapper">
											<p class="name product-title woocommerce-loop-product__title">
												<a
													href="https://huongphucan.vn/san-pham/huong-nhang-vong-1-ngay/"
													class="woocommerce-LoopProduct-link woocommerce-loop-product__link">${item.tenSanPham}</a>
											</p>
										</div>
										<div class="price-wrapper">
											<div class="star-rating" role="img"
												aria-label="Được xếp hạng 4.00 5 sao">
												<span style="width: 80%">Được xếp hạng <strong
													class="rating">4.00</strong> 5 sao
												</span>
											</div>
											<span class="price"><span
												class="woocommerce-Price-amount amount"><bdi>${item.giaGoc}<span
														class="woocommerce-Price-currencySymbol">₫</span></bdi></span></span>
										</div>
									</div>
								</div>
							</div>
						</div>
					</c:forEach>
				</div>
				<div class="container">
					<nav class="woocommerce-pagination">
						<!-- <ul class="page-numbers nav-pagination links text-center">
							<li><span aria-current="page" class="page-number current">1</span></li>
							<li>
							<a class="page-number"
								href="https://huongphucan.vn/danh-muc-san-pham/huong-nhang-thao-moc/page/2/">2</a></li>
								
							<li>
							<a class="next page-number"
								href="https://huongphucan.vn/danh-muc-san-pham/huong-nhang-thao-moc/page/2/"><i
									class="icon-angle-right"></i></a></li>
						</ul> -->
					</nav>
				</div>
			</div>
		</div>
		<div class="large-3 col hide-for-medium ">
			<div class="is-sticky-column is-affixed" style="position: relative;">
				<div class="is-sticky-column__inner"
					style="position: relative; transform: translate3d(0px, 0px, 0px);">
					<div id="shop-sidebar" class="sidebar-inner">
						<aside id="woocommerce_product_categories-3"
							class="widget woocommerce widget_product_categories">
							<span class="widget-title shop-sidebar">Danh mục sản phẩm</span>
							<div class="is-divider small"></div>
							<ul class="product-categories">
								<c:forEach var="item" items="${danhMucSanPhamEntity}">
									<li id="menu-item-1147"
										class="menu-item menu-item-type-taxonomy menu-item-object-product_cat menu-item-1147">
										<a href="/web/danh-sach-san-pham?id=${item.id}">
											${item.tenDanhMucSanPham}</a>
									</li>
								</c:forEach>
							</ul>
						</aside>
						<aside id="woocommerce_price_filter-5"
							class="widget woocommerce widget_price_filter">
							<span class="widget-title shop-sidebar">Lọc sản phẩm theo
								giá</span>
							<div class="is-divider small"></div>
							<form method="get"
								action="https://huongphucan.vn/danh-muc-san-pham/huong-nhang-thao-moc/">
								<div class="price_slider_wrapper">
									<div
										class="price_slider ui-slider ui-corner-all ui-slider-horizontal ui-widget ui-widget-content"
										style="">
										<div class="ui-slider-range ui-corner-all ui-widget-header"
											style="left: 0%; width: 100%;"></div>
										<span tabindex="0"
											class="ui-slider-handle ui-corner-all ui-state-default"
											style="left: 0%;"></span><span tabindex="0"
											class="ui-slider-handle ui-corner-all ui-state-default"
											style="left: 100%;"></span>
									</div>
									<div class="price_slider_amount" data-step="10">
										<input type="text" id="min_price" name="min_price"
											value="29000" data-min="29000" placeholder="Giá thấp nhất"
											style="display: none;"> <input type="text"
											id="max_price" name="max_price" value="186000"
											data-max="186000" placeholder="Giá cao nhất"
											style="display: none;">
										<button type="submit" class="button">Lọc</button>
										<div class="price_label" style="">
											Giá <span class="from">29.000₫</span> — <span class="to">186.000₫</span>
										</div>
										<div class="clear"></div>
									</div>
								</div>
							</form>
						</aside>
						<aside id="categories-7" class="widget widget_categories">
							<span class="widget-title shop-sidebar">Chuyên mục</span>
							<div class="is-divider small"></div>
							<ul>
								<li class="cat-item cat-item-45"><a
									href="https://huongphucan.vn/chuyen-muc/chia-se-kien-thuc/"
									title="Chuyên mục này Phúc An xin chia sẻ đến Quý khách hàng về cách lựa chọn hương nhang sạch và một số kinh nghiệm trong nghi thức thờ cúng, lễ bái tâm linh, theo phong tục tập quán, truyền thống Việt Nam.">Chia
										sẻ kiến thức</a> (10)</li>
								<li class="cat-item cat-item-44"><a
									href="https://huongphucan.vn/chuyen-muc/diem-den-van-hoa-tam-linh/"
									title="Giới thiệu về những điểm đến văn hóa tâm linh ở Việt Nam, những Đền, Chùa nổi tiếng&nbsp;">Điểm
										đến văn hóa tâm linh</a> (5)</li>
								<li class="cat-item cat-item-51"><a
									href="https://huongphucan.vn/chuyen-muc/nguyen-lieu-thao-moc/"
									title="Để sản xuất ra những sản phẩm hương nhang thì nguyên liệu thảo mộc thiên nhiên là phần không thể thiếu. Chuyên mục giới thiệu đến Quý khách hàng chi tiết những nguyên liệu thảo mộc được dùng trong quá trình sản xuất hương sạch của Phúc An. Các đặc tính cơ bản và hương thơm của từng loại thảo mộc có trong sản phẩm hương nhang được chia sẻ đến Quý khách hàng có sự quan tâm đến chủ đề này.
">Nguyên
										liệu thảo mộc</a> (22)</li>
							</ul>
						</aside>
						<aside id="flatsome_recent_posts-8"
							class="widget flatsome_recent_posts">
							<span class="widget-title shop-sidebar">Bài viết gần đây</span>
							<div class="is-divider small"></div>
							<ul>
								<c:forEach var="item" items="${newDTO.listResult}">
									<li class="recent-blog-posts-li">
										<div
											class="flex-row recent-blog-posts align-top pt-half pb-half">
											<div class="flex-col mr-half">
												<div class="badge post-date  badge-outline">
													<div class="badge-inner bg-fill"
														style="background: url(${item.thumbnail}); border: 0;"></div>
												</div>
											</div>
											<div class="flex-col flex-grow">
												<c:url var="updateNewURL" value="/web/chi-tiet-bai-viet">
													<c:param name="id" value="${item.id}" />
												</c:url>
												<a href="${updateNewURL}" title="${item.title}">${item.title}</a>
												<span class="post_comments op-7 block is-xsmall"><a
													href=""><strong>2</strong> Bình luận</a></span>
											</div>
										</div>
									</li>

								</c:forEach>



							</ul>
						</aside>
					</div>
				</div>
			</div>
		</div>
	</div>
</main>
</html>