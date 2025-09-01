<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<div id="header-wrapper">
	<div id="top-tools">
		<div class="top-tools-c">
			<div class="top-tools-left">

				<div class="top-tools-btn" onclick="OpenMobile()">Mobile</div>


				<div class="Choose-tool" id="chooseTimeZone" style="width: 80px"
					onclick="showHideTimeZone(this)">
					<span id="selectedTimeZone">GMT +7</span><i></i>
					<ul id="ddlTimeZone" style="display: none;">
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-11)" id="timeZone_-11">GMT -11</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-10)" id="timeZone_-10">GMT -10</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-9)" id="timeZone_-9">GMT -9</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-8)" id="timeZone_-8">GMT -8</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-7)" id="timeZone_-7">GMT -7</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-6)" id="timeZone_-6">GMT -6</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-5)" id="timeZone_-5">GMT -5</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-4.5)" id="timeZone_-4.5">GMT
							-4.5</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-4)" id="timeZone_-4">GMT -4</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-3.5)" id="timeZone_-3.5">GMT
							-3.5</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-3)" id="timeZone_-3">GMT -3</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-2)" id="timeZone_-2">GMT -2</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(-1)" id="timeZone_-1">GMT -1</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(0)" id="timeZone_0">GMT 0</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(1)" id="timeZone_1">GMT +1</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(2)" id="timeZone_2">GMT +2</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(3)" id="timeZone_3">GMT +3</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(3.5)" id="timeZone_3.5">GMT +3.5</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(4)" id="timeZone_4">GMT +4</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(5)" id="timeZone_5">GMT +5</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(5.5)" id="timeZone_5.5">GMT +5.5</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(5.75)" id="timeZone_5.75">GMT
							+5.75</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(6)" id="timeZone_6">GMT +6</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(6.5)" id="timeZone_6.5">GMT +6.5</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(7)" id="timeZone_7">GMT +7</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(8)" id="timeZone_8">GMT +8</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(9)" id="timeZone_9">GMT +9</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(9.5)" id="timeZone_9.5">GMT +9.5</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(10)" id="timeZone_10">GMT +10</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(10.5)" id="timeZone_10.5">GMT
							+10.5</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(11)" id="timeZone_11">GMT +11</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(12)" id="timeZone_12">GMT +12</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopTimeZone(13)" id="timeZone_13">GMT +13</li>
					</ul>
				</div>

				<div class="Choose-tool" id="chooseOddsType" style="width: 120px"
					onclick="showHideOddsType(this)">
					<span id="selectedOddsType">Tỷ lệ Malay</span><i></i>
					<ul id="ddlOddsType" style="display: none;">
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopOddsType(4)" id="oddsType_4">Tỷ lệ thập
							phân</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopOddsType(1)" id="oddsType_1">Tỷ lệ Hong
							Kong</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopOddsType(2)" id="oddsType_2">Tỷ lệ Indo</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopOddsType(3)" id="oddsType_3">Tỷ lệ Mỹ</li>
						<li onmouseover="overDropDownBG(this)"
							onmouseleave="leaveDropDownBG(this)"
							onclick="changeTopOddsType(5)" id="oddsType_5">Tỷ lệ Malay</li>

					</ul>
				</div>


				<div class="theme-div">
					<label for="DarkModeCheck" class="theme"> <input
						type="checkbox" name="DarkModeCheck" id="DarkModeCheck"
						onclick="SwithcDark();"><span class="theme-style"></span></label>
				</div>
			</div>

			<div class="top-tools-left2" onclick="OpenFacorites()">
				<span style="color: #ffde00;">Quảng cáo chi phí thấp hiệu quả
					cao tại bongdalu.com, vui lòng liên lạc qua Email
					abongdalu@gmail.com</span>
			</div>

			<div class="top-tools-right">

				<a href="https://www.facebook.com/bongdalu" target="_blank"><span
					class="share facebook"></span></a> <a
					href="https://twitter.com/bongdalu?lang=vi" target="_blank"><span
					class="share twitter"></span></a>

			</div>

		</div>
	</div>
	<div style="display: none"></div>
	<div id="top">
		<div id="topAdDiv"></div>
		<div class="top">
			<span id="logoSpan" onclick="window.location.href = 'index.html'"
				style="cursor: pointer;"> <img class="weblogo"
				src="images/COM.png" style="height: 32px;">

			</span>

		</div>
	</div>
	<div id="fulltab">
		<div id="newtop">
			<ul id="menu">
				<li id="ball1"><a href="index.html" class="tab_on"><i></i>Bóng
						đá</a></li>
				<li id="ball2"><a href="bong-ro/index.html" class=""><i></i>Bóng
						rổ</a></li>
				<li id="ball3"><a href="tennis/index.html" class=""><i></i>Tennis</a></li>

				<li id="ball5"><a href="bong-chay/index.html" class=""><i></i>Bóng
						chày</a></li>

			</ul>

			<ul class="menu2" id="menu1" style="">
				<li><a href="index.html" class="sub1_1 on">Tỷ số trực tuyến</a></li>
				<li><a href="ket-qua-bong-da.html" class="sub1_2 ">Kết quả</a></li>
				<li><a href="lich-thi-dau.html" class="sub1_3 ">Lịch thi
						đấu</a></li>
				<li><a href="soi-keo/index.html" class="sub1_7 ">6in1</a></li>
				<li><a href="http://data.bongdalu.com/ty-le-chau-au/"
					class="sub1_8">Tỷ lệ kèo châu Âu</a></li>
				<li><a href="http://football.bongdalu.com/" class="sub1_9">Kho
						dữ liệu</a></li>
				<li style="background: none;"><a href="news/index.html"
					class="sub1_10 ">Nhận định</a></li>
			</ul>
			<ul class="menu2" id="menu2" style="text-align: left; display: none">
				<li><a href="bong-ro/index.html" class="sub2_1 on">Tỷ số
						trực tuyến</a></li>
				<li><a href="basketball/results.html" class="sub2_2 ">Kết
						quả</a></li>
				<li><a href="basketball/fixtures.html" class="sub2_3 ">Lịch
						thi đấu</a></li>
				<li><a href="basketball/comp.html" class="sub2_4 ">So sánh
						tỷ lệ</a></li>
				<li style="background: none;"><a
					href="http://basketball.bongdalu.com/" class="sub2_6 ">Kho dữ
						liệu</a></li>
			</ul>

		</div>
	</div>
</div>