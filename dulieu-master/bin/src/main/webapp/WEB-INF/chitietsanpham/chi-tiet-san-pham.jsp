<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<main id="main" class="">
	<div class="shop-container">
		<div class="container">
			<div class="woocommerce-notices-wrapper"></div>
			<div
				class="category-filtering container text-center product-filter-row show-for-medium">
				<a href="#product-sidebar" data-open="#product-sidebar"
					data-pos="left" class="filter-button uppercase plain"> <i
					class="icon-equalizer"></i> <strong>Lọc</strong>
				</a>
			</div>
		</div>
		<div id="product-661"
			class="product type-product post-661 status-publish first instock product_cat-huong-nhang-thao-moc product_cat-huong-nhang-vong product_tag-huong-nhang-sach product_tag-huong-vong-24h product_tag-pa-hv68 has-post-thumbnail shipping-taxable purchasable product-type-simple">
			<div class="product-container">
				<div class="product-main">
					<div class="row content-row mb-0">
						<div class="product-gallery col large-6">
							<div
								class="product-images relative mb-half has-hover woocommerce-product-gallery woocommerce-product-gallery--with-images woocommerce-product-gallery--columns-4 images"
								data-columns="4" style="opacity: 1;">
								<div class="badge-container is-larger absolute left top z-1"></div>
								<div class="image-tools absolute top show-on-hover right z-3"></div>
								<figure
									class="woocommerce-product-gallery__wrapper product-gallery-slider slider slider-nav-small mb-half is-draggable flickity-enabled"
									data-flickity-options="{
&quot;cellAlign&quot;: &quot;center&quot;,
&quot;wrapAround&quot;: true,
&quot;autoPlay&quot;: false,
&quot;prevNextButtons&quot;:true,
&quot;adaptiveHeight&quot;: true,
&quot;imagesLoaded&quot;: true,
&quot;lazyLoad&quot;: 1,
&quot;dragThreshold&quot; : 15,
&quot;pageDots&quot;: false,
&quot;rightToLeft&quot;: false       }"
									tabindex="0">
									<div class="flickity-viewport"
										style="height: 555px; touch-action: pan-y;">
										<div class="flickity-slider"
											style="left: 0px; transform: translateX(0%);">
											<div data-thumb=""
												class="woocommerce-product-gallery__image slide first is-selected"
												style="position: absolute; left: 0%;">
												<a href=""><img width="600" height="600"
													src="${model.get().img}" class="wp-post-image skip-lazy"
													alt="hương sạch nhang sạch Phúc An sản phẩm hương nhang vòng thảo mộc thiên nhiên"
													loading="lazy"
													title="hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nhang-vòng-thảo-mộc-thiên-nhiên"
													data-caption="hương sạch nhang sạch Phúc An sản phẩm hương nhang vòng thảo mộc thiên nhiên"
													data-src="" data-large_image=""
													data-large_image_width="1000"
													data-large_image_height="1000" srcset=""
													sizes="(max-width: 600px) 100vw, 600px"></a>
											</div>


										</div>
									</div>


								</figure>
								<div class="image-tools absolute bottom left z-3">
									<a href="#product-zoom"
										class="zoom-button button is-outline circle icon tooltip hide-for-small tooltipstered">
										<i class="icon-expand"></i>
									</a>
								</div>
							</div>
							<div
								class="product-thumbnails thumbnails slider-no-arrows slider row row-small row-slider slider-nav-small small-columns-4 is-draggable flickity-enabled"
								data-flickity-options="{
&quot;cellAlign&quot;: &quot;left&quot;,
&quot;wrapAround&quot;: false,
&quot;autoPlay&quot;: false,
&quot;prevNextButtons&quot;: true,
&quot;asNavFor&quot;: &quot;.product-gallery-slider&quot;,
&quot;percentPosition&quot;: true,
&quot;imagesLoaded&quot;: true,
&quot;pageDots&quot;: false,
&quot;rightToLeft&quot;: false,
&quot;contain&quot;: true
}"
								tabindex="0"></div>
						</div>
						<div
							class="product-info summary col-fit col entry-summary product-summary text-left form-flat">
							<h1 class="product-title product_title entry-title">${model.get().tenSanPham}</h1>
							<div class="is-divider small"></div>
							<div class="woocommerce-product-rating">
								<div class="star-rating star-rating--inline" role="img"
									aria-label="Được xếp hạng 4.00 5 sao">
									<span style="width: 80%"><strong class="rating">4.00</strong>
										trên 5 dựa trên <span class="rating">1</span> đánh giá</span>
								</div>
								<a href="#reviews" class="woocommerce-review-link"
									rel="nofollow">(<span class="count">1</span> đánh giá của
									khách hàng)
								</a>
							</div>
							<div class="price-wrapper">
								<p class="price product-page-price ">
									<span class="woocommerce-Price-amount amount"><bdi>${model.get().giaGoc}<span
											class="woocommerce-Price-currencySymbol">₫</span></bdi></span>
								</p>
							</div>
							<div class="product-short-description">${model.get().moTa}
							</div>
							<form class="cart">
								<div class="quantity buttons_added form-flat">
									<input type="button" value="-" id="buttonTru"
										class="minus button is-form"> <label
										class="screen-reader-text" for="quantity_${model.get().id}">Hương
										Nhang Vòng (1 ngày) số lượng</label> <input type="number"
										id="quantity_${model.get().id}" class="input-text qty text"
										step="1" min="1" max="" value="1" title="SL" size="4"
										placeholder="" inputmode="numeric"> <input
										type="button" value="+" id="buttonCong"
										class="plus button is-form"> <input type="hidden"
										value="${model.get().id}" name="id" id="rowid"
										class="plus button is-form">
								</div>

								<button type="submit"
									class="single_add_to_cart_button button alt">Thêm vào
									giỏ hàng</button>
							</form>

							<a href="https://huongphucan.vn/thanh-toan/" target="_self"
								class="button primary is-large expand"> <i
								class="icon-shopping-bag"></i> <span>Thanh Toán</span>
							</a><a href="tel:+84522505022" target="_self"
								class="button alert is-large expand"> <i class="icon-phone"></i>
								<span>Hotline: 0971.111.661</span>
							</a>
							<div class="product_meta">
								<span class="sku_wrapper">Mã: <span class="sku">PA-HV68</span></span>
								<span class="posted_in">Danh mục: <a
									href="https://huongphucan.vn/danh-muc-san-pham/huong-nhang-thao-moc/"
									rel="tag">Hương Nhang Thảo Mộc</a>, <a
									href="https://huongphucan.vn/danh-muc-san-pham/huong-nhang-vong/"
									rel="tag">Hương Vòng - Nhang Vòng</a></span> <span class="tagged_as">Từ
									khóa: <a
									href="https://huongphucan.vn/tu-khoa-san-pham/huong-nhang-sach/"
									rel="tag">Hương Nhang Sạch</a>, <a
									href="https://huongphucan.vn/tu-khoa-san-pham/huong-vong-24h/"
									rel="tag">hương vòng 24h</a>, <a
									href="https://huongphucan.vn/tu-khoa-san-pham/pa-hv68/"
									rel="tag">PA-HV68</a>
								</span>
							</div>
							<div class="social-icons share-icons share-row relative">
								<a
									href="https://www.facebook.com/sharer.php?u=https://huongphucan.vn/san-pham/huong-nhang-vong-1-ngay/"
									data-label="Facebook"
									onclick="window.open(this.href,this.title,'width=500,height=500,top=300px,left=300px');  return false;"
									rel="noopener noreferrer nofollow" target="_blank"
									class="icon primary button round tooltip facebook tooltipstered"><i
									class="icon-facebook"></i></a><a
									href="https://twitter.com/share?url=https://huongphucan.vn/san-pham/huong-nhang-vong-1-ngay/"
									onclick="window.open(this.href,this.title,'width=500,height=500,top=300px,left=300px');  return false;"
									rel="noopener noreferrer nofollow" target="_blank"
									class="icon primary button round tooltip twitter tooltipstered"><i
									class="icon-twitter"></i></a><a
									href="https://pinterest.com/pin/create/button/?url=https://huongphucan.vn/san-pham/huong-nhang-vong-1-ngay/&amp;media=https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nhang-vòng-thảo-mộc-thiên-nhiên.jpg&amp;description=H%C6%B0%C6%A1ng%20Nhang%20V%C3%B2ng%20%281%20ng%C3%A0y%29"
									onclick="window.open(this.href,this.title,'width=500,height=500,top=300px,left=300px');  return false;"
									rel="noopener noreferrer nofollow" target="_blank"
									class="icon primary button round tooltip pinterest tooltipstered"><i
									class="icon-pinterest"></i></a><a
									href="https://www.linkedin.com/shareArticle?mini=true&amp;url=https://huongphucan.vn/san-pham/huong-nhang-vong-1-ngay/&amp;title=H%C6%B0%C6%A1ng%20Nhang%20V%C3%B2ng%20%281%20ng%C3%A0y%29"
									onclick="window.open(this.href,this.title,'width=500,height=500,top=300px,left=300px');  return false;"
									rel="noopener noreferrer nofollow" target="_blank"
									class="icon primary button round tooltip linkedin tooltipstered"><i
									class="icon-linkedin"></i></a><a
									href="https://tumblr.com/widgets/share/tool?canonicalUrl=https://huongphucan.vn/san-pham/huong-nhang-vong-1-ngay/"
									target="_blank"
									class="icon primary button round tooltip tumblr tooltipstered"
									onclick="window.open(this.href,this.title,'width=500,height=500,top=300px,left=300px');  return false;"
									rel="noopener noreferrer nofollow"><i class="icon-tumblr"></i></a>
							</div>
						</div>
						<div id="product-sidebar"
							class="col large-2 hide-for-medium product-sidebar-small">
							<aside id="flatsome_recent_posts-9"
								class="widget flatsome_recent_posts">
								<span class="widget-title shop-sidebar">Bài viết gần đây</span>
								<div class="is-divider small"></div>
								<ul>
									<c:forEach var="item" items="${newDTO.listResult}">
										<li class="recent-blog-posts-li"><div
												class="flex-row recent-blog-posts align-top pt-half pb-half">
												<div class="flex-col mr-half">
													<div class="badge post-date  badge-outline">
														<div class="badge-inner bg-fill"
															style="background: url(https://huongphucan.vn/wp-content/uploads/2019/12/Hoàng-Đàn-nguyên-liệu-quý-có-trong-hương-nhang-hảo-hạng-150x150.jpg); border: 0;"></div>
													</div>
												</div>
												<div class="flex-col flex-grow">
													<a href="https://huongphucan.vn/blog/2019/12/08/hoang-dan/"
														title="Gỗ cây Hoàng Đàn nguyên liệu quý có trong hương nhang hảo hạng.">Gỗ
														cây Hoàng Đàn nguyên liệu quý có trong hương nhang hảo
														hạng.</a> <span class="post_comments op-7 block is-xsmall"><a
														href="https://huongphucan.vn/blog/2019/12/08/hoang-dan/#comments"><strong>2</strong>
															Bình luận</a></span>
												</div>
											</div></li>
									</c:forEach>
								</ul>
							</aside>
						</div>
					</div>
				</div>
				<div class="product-footer">
					<div class="container">
						<div
							class="woocommerce-tabs wc-tabs-wrapper container tabbed-content">
							<ul
								class="tabs wc-tabs product-tabs small-nav-collapse nav nav-uppercase nav-tabs nav-normal nav-left"
								role="tablist">
								<li class="description_tab active" id="tab-title-description"
									role="tab" aria-controls="tab-description"><a
									href="#tab-description"> Mô tả </a></li>
								<li class="additional_information_tab"
									id="tab-title-additional_information" role="tab"
									aria-controls="tab-additional_information"><a
									href="#tab-additional_information"> Thông tin bổ sung </a></li>
								<li class="reviews_tab" id="tab-title-reviews" role="tab"
									aria-controls="tab-reviews"><a href="#tab-reviews">
										Đánh giá (1) </a></li>
							</ul>
							<div class="tab-panels">
								<div
									class="woocommerce-Tabs-panel woocommerce-Tabs-panel--description panel entry-content active"
									id="tab-description" role="tabpanel"
									aria-labelledby="tab-title-description" style="">



									${model.get().moTaChiTiet}</div>
								<div
									class="woocommerce-Tabs-panel woocommerce-Tabs-panel--additional_information panel entry-content "
									id="tab-additional_information" role="tabpanel"
									aria-labelledby="tab-title-additional_information" style="">
									<table class="woocommerce-product-attributes shop_attributes">
										<tbody>
											<tr
												class="woocommerce-product-attributes-item woocommerce-product-attributes-item--attribute_pa_thuong-hieu">
												<th class="woocommerce-product-attributes-item__label">Thương
													hiệu</th>
												<td class="woocommerce-product-attributes-item__value"><p>
														<a
															href="https://huongphucan.vn/thuong-hieu/huong-nhang-phuc-an/"
															rel="tag">Hương Nhang Phúc An</a>
													</p></td>
											</tr>
											<tr
												class="woocommerce-product-attributes-item woocommerce-product-attributes-item--attribute_pa_nha-san-xuat">
												<th class="woocommerce-product-attributes-item__label">Nhà
													sản xuất</th>
												<td class="woocommerce-product-attributes-item__value"><p>
														<a
															href="https://huongphucan.vn/nha-san-xuat/huong-nhang-phuc-an/"
															rel="tag">Hương Nhang Phúc An</a>
													</p></td>
											</tr>
											<tr
												class="woocommerce-product-attributes-item woocommerce-product-attributes-item--attribute_pa_ten-san-pham">
												<th class="woocommerce-product-attributes-item__label">Tên
													sản phẩm</th>
												<td class="woocommerce-product-attributes-item__value"><p>Hương
														nhang vòng thảo mộc Phúc An</p></td>
											</tr>
											<tr
												class="woocommerce-product-attributes-item woocommerce-product-attributes-item--attribute_pa_thanh-phan">
												<th class="woocommerce-product-attributes-item__label">Thành
													phần</th>
												<td class="woocommerce-product-attributes-item__value"><p>100%
														thảo mộc thiên nhiên</p></td>
											</tr>
											<tr
												class="woocommerce-product-attributes-item woocommerce-product-attributes-item--attribute_pa_kich-thuoc">
												<th class="woocommerce-product-attributes-item__label">Kích
													thước</th>
												<td class="woocommerce-product-attributes-item__value"><p>đường
														kính 14cm</p></td>
											</tr>
											<tr
												class="woocommerce-product-attributes-item woocommerce-product-attributes-item--attribute_pa_thoi-gian-chay">
												<th class="woocommerce-product-attributes-item__label">Thời
													gian cháy</th>
												<td class="woocommerce-product-attributes-item__value"><p>~24
														giờ</p></td>
											</tr>
											<tr
												class="woocommerce-product-attributes-item woocommerce-product-attributes-item--attribute_pa_mat-do-khoi">
												<th class="woocommerce-product-attributes-item__label">Mật
													độ khói</th>
												<td class="woocommerce-product-attributes-item__value"><p>30%</p></td>
											</tr>
											<tr
												class="woocommerce-product-attributes-item woocommerce-product-attributes-item--attribute_pa_dac-tinh">
												<th class="woocommerce-product-attributes-item__label">Đặc
													tính</th>
												<td class="woocommerce-product-attributes-item__value"><p>Không
														sử dụng hóa chất, Sử dụng được cho phòng máy lạnh</p></td>
											</tr>
											<tr
												class="woocommerce-product-attributes-item woocommerce-product-attributes-item--attribute_pa_quy-cach-dong-goi">
												<th class="woocommerce-product-attributes-item__label">Quy
													cách đóng gói</th>
												<td class="woocommerce-product-attributes-item__value"><p>Hộp
														10 vòng, Vỏ hộp &amp; bao nilon &amp; gói chống ẩm</p></td>
											</tr>
										</tbody>
									</table>
								</div>
								<div
									class="woocommerce-Tabs-panel woocommerce-Tabs-panel--reviews panel entry-content "
									id="tab-reviews" role="tabpanel"
									aria-labelledby="tab-title-reviews" style="">
									<div id="reviews" class="woocommerce-Reviews row">
										<div id="comments" class="col large-7">
											<h3 class="woocommerce-Reviews-title normal">
												1 đánh giá cho <span>Hương Nhang Vòng (1 ngày)</span>
											</h3>
											<ol class="commentlist">
												<li class="review even thread-even depth-1"
													id="li-comment-3221"><div id="comment-3221"
														class="comment_container review-item flex-row align-top">
														<div class="flex-col">
															<img alt=""
																src="https://huongphucan.vn/wp-content/litespeed/avatar/5b1999df99eb9545fe9b5826b102c2c1.jpg"
																srcset="https://huongphucan.vn/wp-content/litespeed/avatar/936496f5dcdbcff8c78c377a51d2b9b9.jpg 2x"
																class="avatar avatar-60 photo" height="60" width="60"
																loading="lazy">
														</div>
														<div class="comment-text flex-col flex-grow">
															<div class="star-rating" role="img"
																aria-label="Được xếp hạng 4 5 sao">
																<span style="width: 80%">Được xếp hạng <strong
																	class="rating">4</strong> 5 sao
																</span>
															</div>
															<p class="meta">
																<strong class="woocommerce-review__author">Minh
																</strong> <span class="woocommerce-review__dash">–</span>
																<time class="woocommerce-review__published-date"
																	datetime="2019-07-27T14:46:56+07:00">27/07/2019</time>
															</p>
															<div class="description">
																<p>Hương tốt, rất thơm lại cháy được lâu</p>
															</div>
														</div>
													</div></li>
											</ol>
										</div>
										<div id="review_form_wrapper" class="large-5 col">
											<div id="review_form" class="col-inner">
												<div class="review-form-inner has-border">
													<div id="respond" class="comment-respond">
														<h3 id="reply-title" class="comment-reply-title">
															Thêm đánh giá <small><a rel="nofollow"
																id="cancel-comment-reply-link"
																href="/san-pham/huong-nhang-vong-1-ngay/#respond"
																style="display: none;">Hủy</a></small>
														</h3>
														<form action="https://huongphucan.vn/wp-comments-post.php"
															method="post" id="commentform" class="comment-form"
															novalidate="">
															<div class="comment-form-rating">
																<label for="rating">Đánh giá của bạn&nbsp;<span
																	class="required">*</span></label>
																<p class="stars">
																	<span> <a class="star-1" href="#">1</a> <a
																		class="star-2" href="#">2</a> <a class="star-3"
																		href="#">3</a> <a class="star-4" href="#">4</a> <a
																		class="star-5" href="#">5</a>
																	</span>
																</p>
																<select name="rating" id="rating" required=""
																	style="display: none;"><option value="">Xếp
																		hạng…</option>
																	<option value="5">Rất tốt</option>
																	<option value="4">Tốt</option>
																	<option value="3">Trung bình</option>
																	<option value="2">Không tệ</option>
																	<option value="1">Rất tệ</option>
																</select>
															</div>
															<p class="comment-form-comment">
																<label for="comment">Nhận xét của bạn&nbsp;<span
																	class="required">*</span></label>
																<textarea id="comment" name="comment" cols="45" rows="8"
																	required=""></textarea>
															</p>
															<p class="comment-form-author">
																<label for="author">Tên&nbsp;<span
																	class="required">*</span></label><input id="author"
																	name="author" type="text" value="" size="30"
																	required="">
															</p>
															<p class="comment-form-email">
																<label for="email">Email&nbsp;<span
																	class="required">*</span></label><input id="email" name="email"
																	type="email" value="" size="30" required="">
															</p>
															<p class="comment-form-cookies-consent">
																<input id="wp-comment-cookies-consent"
																	name="wp-comment-cookies-consent" type="checkbox"
																	value="yes"> <label
																	for="wp-comment-cookies-consent">Lưu tên của
																	tôi, email, và trang web trong trình duyệt này cho lần
																	bình luận kế tiếp của tôi.</label>
															</p>
															<p class="form-submit">
																<input name="submit" type="submit" id="submit"
																	class="submit" value="Gửi đi"> <input
																	type="hidden" name="comment_post_ID" value="661"
																	id="comment_post_ID"> <input type="hidden"
																	name="comment_parent" id="comment_parent" value="0">
															</p>
															<input type="hidden" id="ak_js" name="ak_js" value="233">
															<textarea name="ak_hp_textarea" cols="45" rows="8"
																maxlength="100" style="display: none !important;"></textarea>
														</form>
													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="related related-products-wrapper product-section">
							<h3
								class="product-section-title container-width product-section-title-related pt-half pb-half uppercase">
								Sản phẩm tương tự</h3>
							<div
								class="row large-columns-3 medium-columns-3 small-columns-2 row-small slider row-slider slider-nav-reveal slider-nav-push is-draggable flickity-enabled"
								data-flickity-options="{&quot;imagesLoaded&quot;: true, &quot;groupCells&quot;: &quot;100%&quot;, &quot;dragThreshold&quot; : 5, &quot;cellAlign&quot;: &quot;left&quot;,&quot;wrapAround&quot;: true,&quot;prevNextButtons&quot;: true,&quot;percentPosition&quot;: true,&quot;pageDots&quot;: false, &quot;rightToLeft&quot;: false, &quot;autoPlay&quot; : false}"
								tabindex="0">
								<div class="flickity-viewport"
									style="height: 488.562px; touch-action: pan-y;">
									<div class="flickity-slider"
										style="left: 0px; transform: translateX(-266.66%);">
										<div
											class="product-small col has-hover product type-product post-633 status-publish instock product_cat-huong-nhang-thao-moc product_cat-huong-nhang-the product_tag-huong-nhang-sach product_tag-moc-que-huong product_tag-pa-hq26 has-post-thumbnail shipping-taxable purchasable product-type-simple is-selected"
											style="position: absolute; left: 266.66%;">
											<div class="col-inner">
												<div class="badge-container absolute left top z-1"></div>
												<div class="product-small box ">
													<div class="box-image">
														<div class="image-zoom">
															<a href="https://huongphucan.vn/san-pham/moc-que-huong/">
																<img width="300" height="300"
																src="https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-Mộc-Quế-Hương-300x300.jpg"
																class="attachment-woocommerce_thumbnail size-woocommerce_thumbnail"
																alt="hương sạch nhang sạch Phúc An sản phẩm Mộc Quế Hương"
																loading="lazy"
																srcset="https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-Mộc-Quế-Hương-300x300.jpg 300w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-Mộc-Quế-Hương-150x150.jpg 150w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-Mộc-Quế-Hương-768x768.jpg 768w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-Mộc-Quế-Hương-600x600.jpg 600w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-Mộc-Quế-Hương-100x100.jpg 100w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-Mộc-Quế-Hương.jpg 1000w"
																sizes="(max-width: 300px) 100vw, 300px">
															</a>
														</div>
														<div class="image-tools is-small top right show-on-hover"></div>
														<div
															class="image-tools is-small hide-for-small bottom left show-on-hover"></div>
														<div
															class="image-tools grid-tools text-center hide-for-small bottom hover-slide-in show-on-hover">
															<a href="?add-to-cart=633" data-quantity="1"
																class="add-to-cart-grid no-padding is-transparent product_type_simple add_to_cart_button ajax_add_to_cart"
																data-product_id="633" data-product_sku="PA-HQ28"
																aria-label="Thêm “Mộc Quế Hương - Hương Nhang Quế” vào giỏ hàng"
																rel="nofollow"><div
																	class="cart-icon tooltip is-small tooltipstered">
																	<strong>+</strong>
																</div></a> <a class="quick-view quick-view-added" data-prod="633"
																href="#quick-view">Xem nhanh</a>
														</div>
													</div>
													<div
														class="box-text box-text-products text-center grid-style-2">
														<div class="title-wrapper">
															<p
																class="name product-title woocommerce-loop-product__title">
																<a href="https://huongphucan.vn/san-pham/moc-que-huong/"
																	class="woocommerce-LoopProduct-link woocommerce-loop-product__link">Mộc
																	Quế Hương – Hương Nhang Quế</a>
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
																class="woocommerce-Price-amount amount"><bdi>36.000<span
																		class="woocommerce-Price-currencySymbol">₫</span></bdi></span></span>
														</div>
													</div>
												</div>
											</div>
										</div>
										<div
											class="product-small col has-hover product type-product post-465 status-publish instock product_cat-huong-nhang-thao-moc product_cat-huong-nhang-the product_tag-huong-nhang-sach product_tag-huong-thao-moc product_tag-pa-htm29 has-post-thumbnail shipping-taxable purchasable product-type-simple is-selected"
											style="position: absolute; left: 299.99%;">
											<div class="col-inner">
												<div class="badge-container absolute left top z-1"></div>
												<div class="product-small box ">
													<div class="box-image">
														<div class="image-zoom">
															<a href="https://huongphucan.vn/san-pham/huong-thao-moc/">
																<img width="300" height="300"
																src="https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-300x300.jpg"
																class="attachment-woocommerce_thumbnail size-woocommerce_thumbnail"
																alt="Phúc An hình ảnh sản phẩm hương nhang thảo mộc tự nhiên"
																loading="lazy"
																srcset="https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-300x300.jpg 300w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-150x150.jpg 150w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-768x768.jpg 768w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-600x600.jpg 600w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-100x100.jpg 100w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên.jpg 800w"
																sizes="(max-width: 300px) 100vw, 300px">
															</a>
														</div>
														<div class="image-tools is-small top right show-on-hover"></div>
														<div
															class="image-tools is-small hide-for-small bottom left show-on-hover"></div>
														<div
															class="image-tools grid-tools text-center hide-for-small bottom hover-slide-in show-on-hover">
															<a href="?add-to-cart=465" data-quantity="1"
																class="add-to-cart-grid no-padding is-transparent product_type_simple add_to_cart_button ajax_add_to_cart"
																data-product_id="465" data-product_sku="PA-HTM29"
																aria-label="Thêm “Hương Nhang Thảo Mộc” vào giỏ hàng"
																rel="nofollow"><div
																	class="cart-icon tooltip is-small tooltipstered">
																	<strong>+</strong>
																</div></a> <a class="quick-view quick-view-added" data-prod="465"
																href="#quick-view">Xem nhanh</a>
														</div>
													</div>
													<div
														class="box-text box-text-products text-center grid-style-2">
														<div class="title-wrapper">
															<p
																class="name product-title woocommerce-loop-product__title">
																<a
																	href="https://huongphucan.vn/san-pham/huong-thao-moc/"
																	class="woocommerce-LoopProduct-link woocommerce-loop-product__link">Hương
																	Nhang Thảo Mộc</a>
															</p>
														</div>
														<div class="price-wrapper">
															<div class="star-rating" role="img"
																aria-label="Được xếp hạng 4.50 5 sao">
																<span style="width: 90%">Được xếp hạng <strong
																	class="rating">4.50</strong> 5 sao
																</span>
															</div>
															<span class="price"><span
																class="woocommerce-Price-amount amount"><bdi>29.000<span
																		class="woocommerce-Price-currencySymbol">₫</span></bdi></span></span>
														</div>
													</div>
												</div>
											</div>
										</div>
										<div
											class="product-small col has-hover product type-product post-743 status-publish last instock product_cat-huong-nhang-thao-moc product_cat-huong-nu product_tag-huong-nhang-sach product_tag-huong-nu-thao-moc product_tag-pa-hn99 has-post-thumbnail shipping-taxable purchasable product-type-simple is-selected"
											style="position: absolute; left: 333.32%;">
											<div class="col-inner">
												<div class="badge-container absolute left top z-1"></div>
												<div class="product-small box ">
													<div class="box-image">
														<div class="image-zoom">
															<a
																href="https://huongphucan.vn/san-pham/huong-nu-thao-moc-dac-biet/">
																<img width="300" height="300"
																src="https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-nụ-thảo-mộc-loại-đặc-biệt-300x300.jpg"
																class="attachment-woocommerce_thumbnail size-woocommerce_thumbnail"
																alt="Phúc An sản phẩm hương nhang nụ thảo mộc loại đặc biệt"
																loading="lazy"
																srcset="https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-nụ-thảo-mộc-loại-đặc-biệt-300x300.jpg 300w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-nụ-thảo-mộc-loại-đặc-biệt-150x150.jpg 150w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-nụ-thảo-mộc-loại-đặc-biệt-768x768.jpg 768w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-nụ-thảo-mộc-loại-đặc-biệt-600x600.jpg 600w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-nụ-thảo-mộc-loại-đặc-biệt-100x100.jpg 100w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-nụ-thảo-mộc-loại-đặc-biệt.jpg 1000w"
																sizes="(max-width: 300px) 100vw, 300px">
															</a>
														</div>
														<div class="image-tools is-small top right show-on-hover"></div>
														<div
															class="image-tools is-small hide-for-small bottom left show-on-hover"></div>
														<div
															class="image-tools grid-tools text-center hide-for-small bottom hover-slide-in show-on-hover">
															<a href="?add-to-cart=743" data-quantity="1"
																class="add-to-cart-grid no-padding is-transparent product_type_simple add_to_cart_button ajax_add_to_cart"
																data-product_id="743" data-product_sku="PA-HN99"
																aria-label="Thêm “Hương Nụ Thảo Mộc - đặc biệt” vào giỏ hàng"
																rel="nofollow"><div
																	class="cart-icon tooltip is-small tooltipstered">
																	<strong>+</strong>
																</div></a> <a class="quick-view quick-view-added" data-prod="743"
																href="#quick-view">Xem nhanh</a>
														</div>
													</div>
													<div
														class="box-text box-text-products text-center grid-style-2">
														<div class="title-wrapper">
															<p
																class="name product-title woocommerce-loop-product__title">
																<a
																	href="https://huongphucan.vn/san-pham/huong-nu-thao-moc-dac-biet/"
																	class="woocommerce-LoopProduct-link woocommerce-loop-product__link">Hương
																	Nụ Thảo Mộc – đặc biệt</a>
															</p>
														</div>
														<div class="price-wrapper">
															<span class="price"><span
																class="woocommerce-Price-amount amount"><bdi>99.000<span
																		class="woocommerce-Price-currencySymbol">₫</span></bdi></span></span>
														</div>
													</div>
												</div>
											</div>
										</div>
										<div
											class="product-small col has-hover product type-product post-565 status-publish first instock product_cat-huong-nhang-thao-moc product_cat-huong-nhang-the product_cat-huong-nhang-thuoc-bac product_tag-huong-bac-co-truyen product_tag-huong-nhang-sach product_tag-pa-htb99 has-post-thumbnail shipping-taxable purchasable product-type-simple"
											aria-hidden="true" style="position: absolute; left: 366.66%;">
											<div class="col-inner">
												<div class="badge-container absolute left top z-1"></div>
												<div class="product-small box ">
													<div class="box-image">
														<div class="image-zoom">
															<a
																href="https://huongphucan.vn/san-pham/huong-bac-co-truyen-dac-biet/">
																<img width="300" height="300"
																src="https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nhang-thuốc-bắc-cổ-truyền-loại-đặc-biệt-300x300.jpg"
																class="attachment-woocommerce_thumbnail size-woocommerce_thumbnail"
																alt="hương sạch nhang sạch Phúc An sản phẩm hương nhang thuốc bắc cổ truyền loại đặc biệt"
																loading="lazy"
																srcset="https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nhang-thuốc-bắc-cổ-truyền-loại-đặc-biệt-300x300.jpg 300w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nhang-thuốc-bắc-cổ-truyền-loại-đặc-biệt-150x150.jpg 150w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nhang-thuốc-bắc-cổ-truyền-loại-đặc-biệt-768x768.jpg 768w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nhang-thuốc-bắc-cổ-truyền-loại-đặc-biệt-600x600.jpg 600w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nhang-thuốc-bắc-cổ-truyền-loại-đặc-biệt-100x100.jpg 100w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nhang-thuốc-bắc-cổ-truyền-loại-đặc-biệt.jpg 1000w"
																sizes="(max-width: 300px) 100vw, 300px">
															</a>
														</div>
														<div class="image-tools is-small top right show-on-hover"></div>
														<div
															class="image-tools is-small hide-for-small bottom left show-on-hover"></div>
														<div
															class="image-tools grid-tools text-center hide-for-small bottom hover-slide-in show-on-hover">
															<a href="?add-to-cart=565" data-quantity="1"
																class="add-to-cart-grid no-padding is-transparent product_type_simple add_to_cart_button ajax_add_to_cart"
																data-product_id="565" data-product_sku="PA-HTB99"
																aria-label="Thêm “Hương Bắc Cổ Truyền - đặc biệt” vào giỏ hàng"
																rel="nofollow"><div
																	class="cart-icon tooltip is-small tooltipstered">
																	<strong>+</strong>
																</div></a> <a class="quick-view quick-view-added" data-prod="565"
																href="#quick-view">Xem nhanh</a>
														</div>
													</div>
													<div
														class="box-text box-text-products text-center grid-style-2">
														<div class="title-wrapper">
															<p
																class="name product-title woocommerce-loop-product__title">
																<a
																	href="https://huongphucan.vn/san-pham/huong-bac-co-truyen-dac-biet/"
																	class="woocommerce-LoopProduct-link woocommerce-loop-product__link">Hương
																	Bắc Cổ Truyền – đặc biệt</a>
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
																class="woocommerce-Price-amount amount"><bdi>99.000<span
																		class="woocommerce-Price-currencySymbol">₫</span></bdi></span></span>
														</div>
													</div>
												</div>
											</div>
										</div>
										<div
											class="product-small col has-hover product type-product post-1761 status-publish instock product_cat-huong-nhang-thao-moc product_cat-huong-nhang-vong product_tag-huong-nhang-sach product_tag-huong-vong-24h product_tag-pa-hv89 has-post-thumbnail shipping-taxable purchasable product-type-simple"
											aria-hidden="true" style="position: absolute; left: 133.33%;">
											<div class="col-inner">
												<div class="badge-container absolute left top z-1"></div>
												<div class="product-small box ">
													<div class="box-image">
														<div class="image-zoom">
															<a
																href="https://huongphucan.vn/san-pham/huong-nhang-vong-24h-dac-biet/">
																<img width="300" height="300"
																src="https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-vòng-thảo-mộc-loại-đặc-biệt-300x300.jpg"
																class="attachment-woocommerce_thumbnail size-woocommerce_thumbnail"
																alt="Phúc An sản phẩm hương nhang vòng thảo mộc loại đặc biệt"
																loading="lazy"
																srcset="https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-vòng-thảo-mộc-loại-đặc-biệt-300x300.jpg 300w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-vòng-thảo-mộc-loại-đặc-biệt-150x150.jpg 150w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-vòng-thảo-mộc-loại-đặc-biệt-768x768.jpg 768w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-vòng-thảo-mộc-loại-đặc-biệt-600x600.jpg 600w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-vòng-thảo-mộc-loại-đặc-biệt-100x100.jpg 100w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-sản-phẩm-hương-nhang-vòng-thảo-mộc-loại-đặc-biệt.jpg 1000w"
																sizes="(max-width: 300px) 100vw, 300px">
															</a>
														</div>
														<div class="image-tools is-small top right show-on-hover"></div>
														<div
															class="image-tools is-small hide-for-small bottom left show-on-hover"></div>
														<div
															class="image-tools grid-tools text-center hide-for-small bottom hover-slide-in show-on-hover">
															<a href="?add-to-cart=1761" data-quantity="1"
																class="add-to-cart-grid no-padding is-transparent product_type_simple add_to_cart_button ajax_add_to_cart"
																data-product_id="1761" data-product_sku="PA-HV89"
																aria-label="Thêm “Hương Nhang Vòng 24h – đặc biệt” vào giỏ hàng"
																rel="nofollow"><div
																	class="cart-icon tooltip is-small tooltipstered">
																	<strong>+</strong>
																</div></a> <a class="quick-view quick-view-added" data-prod="1761"
																href="#quick-view">Xem nhanh</a>
														</div>
													</div>
													<div
														class="box-text box-text-products text-center grid-style-2">
														<div class="title-wrapper">
															<p
																class="name product-title woocommerce-loop-product__title">
																<a
																	href="https://huongphucan.vn/san-pham/huong-nhang-vong-24h-dac-biet/"
																	class="woocommerce-LoopProduct-link woocommerce-loop-product__link">Hương
																	Nhang Vòng 24h – đặc biệt</a>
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
																class="woocommerce-Price-amount amount"><bdi>89.000<span
																		class="woocommerce-Price-currencySymbol">₫</span></bdi></span></span>
														</div>
													</div>
												</div>
											</div>
										</div>
										<div
											class="product-small col has-hover product type-product post-580 status-publish instock product_cat-huong-nhang-thao-moc product_cat-huong-nhang-the product_tag-huong-bai-co-truyen product_tag-huong-nhang-sach product_tag-pa-hb36 has-post-thumbnail shipping-taxable purchasable product-type-simple"
											aria-hidden="true" style="position: absolute; left: 166.66%;">
											<div class="col-inner">
												<div class="badge-container absolute left top z-1"></div>
												<div class="product-small box ">
													<div class="box-image">
														<div class="image-zoom">
															<a
																href="https://huongphucan.vn/san-pham/huong-bai-co-truyen/">
																<img width="300" height="300"
																src="https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-bài-cổ-truyền-300x300.jpg"
																class="attachment-woocommerce_thumbnail size-woocommerce_thumbnail"
																alt="Phúc An hình ảnh sản phẩm Hương Bài Cổ Truyền"
																loading="lazy"
																srcset="https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-bài-cổ-truyền-300x300.jpg 300w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-bài-cổ-truyền-150x150.jpg 150w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-bài-cổ-truyền-768x768.jpg 768w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-bài-cổ-truyền-600x600.jpg 600w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-bài-cổ-truyền-100x100.jpg 100w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-bài-cổ-truyền.jpg 800w"
																sizes="(max-width: 300px) 100vw, 300px">
															</a>
														</div>
														<div class="image-tools is-small top right show-on-hover"></div>
														<div
															class="image-tools is-small hide-for-small bottom left show-on-hover"></div>
														<div
															class="image-tools grid-tools text-center hide-for-small bottom hover-slide-in show-on-hover">
															<a href="?add-to-cart=580" data-quantity="1"
																class="add-to-cart-grid no-padding is-transparent product_type_simple add_to_cart_button ajax_add_to_cart"
																data-product_id="580" data-product_sku="PA-HB36"
																aria-label="Thêm “Hương Bài - Nhang Bài Cổ Truyền” vào giỏ hàng"
																rel="nofollow"><div
																	class="cart-icon tooltip is-small tooltipstered">
																	<strong>+</strong>
																</div></a> <a class="quick-view quick-view-added" data-prod="580"
																href="#quick-view">Xem nhanh</a>
														</div>
													</div>
													<div
														class="box-text box-text-products text-center grid-style-2">
														<div class="title-wrapper">
															<p
																class="name product-title woocommerce-loop-product__title">
																<a
																	href="https://huongphucan.vn/san-pham/huong-bai-co-truyen/"
																	class="woocommerce-LoopProduct-link woocommerce-loop-product__link">Hương
																	Bài – Nhang Bài Cổ Truyền</a>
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
																class="woocommerce-Price-amount amount"><bdi>39.000<span
																		class="woocommerce-Price-currencySymbol">₫</span></bdi></span></span>
														</div>
													</div>
												</div>
											</div>
										</div>
										<div
											class="product-small col has-hover product type-product post-696 status-publish last instock product_cat-huong-nhang-thao-moc product_cat-huong-nu product_tag-huong-nhang-sach product_tag-huong-nu-thao-moc product_tag-pa-hn79 has-post-thumbnail shipping-taxable purchasable product-type-simple"
											aria-hidden="true" style="position: absolute; left: 199.99%;">
											<div class="col-inner">
												<div class="badge-container absolute left top z-1"></div>
												<div class="product-small box ">
													<div class="box-image">
														<div class="image-zoom">
															<a
																href="https://huongphucan.vn/san-pham/huong-nu-thao-moc/">
																<img width="300" height="300"
																src="https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nụ-thảo-mộc-thiên-nhiên-300x300.jpg"
																class="attachment-woocommerce_thumbnail size-woocommerce_thumbnail"
																alt="hương sạch nhang sạch Phúc An sản phẩm hương nhang vòng thảo mộc thiên nhiên"
																loading="lazy"
																srcset="https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nụ-thảo-mộc-thiên-nhiên-300x300.jpg 300w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nụ-thảo-mộc-thiên-nhiên-150x150.jpg 150w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nụ-thảo-mộc-thiên-nhiên-768x768.jpg 768w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nụ-thảo-mộc-thiên-nhiên-600x600.jpg 600w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nụ-thảo-mộc-thiên-nhiên-100x100.jpg 100w, https://huongphucan.vn/wp-content/uploads/2019/07/hương-sạch-nhang-sạch-Phúc-An-sản-phẩm-hương-nụ-thảo-mộc-thiên-nhiên.jpg 1000w"
																sizes="(max-width: 300px) 100vw, 300px">
															</a>
														</div>
														<div class="image-tools is-small top right show-on-hover"></div>
														<div
															class="image-tools is-small hide-for-small bottom left show-on-hover"></div>
														<div
															class="image-tools grid-tools text-center hide-for-small bottom hover-slide-in show-on-hover">
															<a href="?add-to-cart=696" data-quantity="1"
																class="add-to-cart-grid no-padding is-transparent product_type_simple add_to_cart_button ajax_add_to_cart"
																data-product_id="696" data-product_sku="PA-HN68"
																aria-label="Thêm “Hương Nụ Thảo Mộc” vào giỏ hàng"
																rel="nofollow"><div
																	class="cart-icon tooltip is-small tooltipstered">
																	<strong>+</strong>
																</div></a> <a class="quick-view quick-view-added" data-prod="696"
																href="#quick-view">Xem nhanh</a>
														</div>
													</div>
													<div
														class="box-text box-text-products text-center grid-style-2">
														<div class="title-wrapper">
															<p
																class="name product-title woocommerce-loop-product__title">
																<a
																	href="https://huongphucan.vn/san-pham/huong-nu-thao-moc/"
																	class="woocommerce-LoopProduct-link woocommerce-loop-product__link">Hương
																	Nụ Thảo Mộc</a>
															</p>
														</div>
														<div class="price-wrapper">
															<span class="price"><span
																class="woocommerce-Price-amount amount"><bdi>68.000<span
																		class="woocommerce-Price-currencySymbol">₫</span></bdi></span></span>
														</div>
													</div>
												</div>
											</div>
										</div>
										<div
											class="product-small col has-hover product type-product post-535 status-publish first instock product_cat-huong-nhang-thao-moc product_cat-huong-nhang-the product_tag-huong-nhang-sach product_tag-huong-thao-moc product_tag-pa-htm33 has-post-thumbnail shipping-taxable purchasable product-type-simple"
											aria-hidden="true" style="position: absolute; left: 233.33%;">
											<div class="col-inner">
												<div class="badge-container absolute left top z-1"></div>
												<div class="product-small box ">
													<div class="box-image">
														<div class="image-zoom">
															<a
																href="https://huongphucan.vn/san-pham/huong-nhang-thao-moc-dac-biet/">
																<img width="300" height="300"
																src="https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-loại-đặc-biệt-300x300.jpg"
																class="attachment-woocommerce_thumbnail size-woocommerce_thumbnail"
																alt="Phúc An hình ảnh sản phẩm hương nhang thảo mộc tự nhiên"
																loading="lazy"
																srcset="https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-loại-đặc-biệt-300x300.jpg 300w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-loại-đặc-biệt-150x150.jpg 150w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-loại-đặc-biệt-768x768.jpg 768w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-loại-đặc-biệt-600x600.jpg 600w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-loại-đặc-biệt-100x100.jpg.webp 100w, https://huongphucan.vn/wp-content/uploads/2019/07/Phúc-An-hình-ảnh-sản-phẩm-hương-nhang-thảo-mộc-tự-nhiên-loại-đặc-biệt.jpg 800w"
																sizes="(max-width: 300px) 100vw, 300px">
															</a>
														</div>
														<div class="image-tools is-small top right show-on-hover"></div>
														<div
															class="image-tools is-small hide-for-small bottom left show-on-hover"></div>
														<div
															class="image-tools grid-tools text-center hide-for-small bottom hover-slide-in show-on-hover">
															<a href="?add-to-cart=535" data-quantity="1"
																class="add-to-cart-grid no-padding is-transparent product_type_simple add_to_cart_button ajax_add_to_cart"
																data-product_id="535" data-product_sku="PA-HTM33"
																aria-label="Thêm “Hương Thảo Mộc (đặc biệt)” vào giỏ hàng"
																rel="nofollow"><div
																	class="cart-icon tooltip is-small tooltipstered">
																	<strong>+</strong>
																</div></a> <a class="quick-view quick-view-added" data-prod="535"
																href="#quick-view">Xem nhanh</a>
														</div>
													</div>
													<div
														class="box-text box-text-products text-center grid-style-2">
														<div class="title-wrapper">
															<p
																class="name product-title woocommerce-loop-product__title">
																<a
																	href="https://huongphucan.vn/san-pham/huong-nhang-thao-moc-dac-biet/"
																	class="woocommerce-LoopProduct-link woocommerce-loop-product__link">Hương
																	Thảo Mộc (đặc biệt)</a>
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
																class="woocommerce-Price-amount amount"><bdi>38.000<span
																		class="woocommerce-Price-currencySymbol">₫</span></bdi></span></span>
														</div>
													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
								<button
									class="flickity-button flickity-prev-next-button previous"
									type="button" aria-label="Previous">
									<svg class="flickity-button-icon" viewBox="0 0 100 100">
										<path d="M 10,50 L 60,100 L 70,90 L 30,50  L 70,10 L 60,0 Z"
											class="arrow"></path></svg>
								</button>
								<button class="flickity-button flickity-prev-next-button next"
									type="button" aria-label="Next">
									<svg class="flickity-button-icon" viewBox="0 0 100 100">
										<path d="M 10,50 L 60,100 L 70,90 L 30,50  L 70,10 L 60,0 Z"
											class="arrow" transform="translate(100, 100) rotate(180) "></path></svg>
								</button>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</main>
<script>
jQuery(document).ready(function ($) {
	
	var qty   = parseInt($('#quantity_${model.get().id}').val());
	var  rowid = $('#rowid').val(); 
	$("#buttonCong").click(function(){
		
        qty += 1;
      
        
	  });
    $("#buttonTru").click(function(){
		
        qty -= 1;
    
	  });
    var $input = $('#buttonCong, #buttonTru');
    
     
     $("form").submit(function(){
    	 var data = {
                 'rowid'  : rowid,

                 'qty'    : qty

             };
    	 
    	 $.ajax({
    	 		type : "POST",
    	 		contentType : "application/json",
    	 		url : "/api/add-gio-hang",
    	 		dataType : 'json',
    	         data : JSON.stringify(data) ,
    	 		success : function(data) { 
    	 			window.location.href='/web/chi-tiet-san-pham?id='+rowid
    	 		},
    	 		error : function(e) {
    	 			console.log("ERROR: ", e);
    	 		}
    	 	});
    	  });
    
     
     
 
});
</script>

