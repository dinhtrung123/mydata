<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<script src="//code.jquery.com/jquery-1.11.1.min.js"></script>
<c:url var="APIurl" value="/api/fixture" />

<c:url var="APIurlPhongDo" value="/api/fixturehistory" />
<c:url var="APIfixturedoidau" value="/api/fixturedoidau" />


Include the above in your HEAD tag ---------->
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Trang chủ</title>
</head>

<body>
	<div class="main-content">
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


						<div class="innerPage">

							<link
								href="/content/matchHead?v=8gN3iaOR75rnMLSvGjV5xm_yHAdOjZfx6fOhSI6zH2k1"
								rel="stylesheet">

							<div class="fbheader" id="fbheader">
								<div class="row1">
									<span class="LName"> <span
										onclick="window.open('//football.bongdalu808.com/leagueinfo/60')"
										class="sclassLink">VĐQG Trung Quốc</span>
									</span> <span class="time" name="timeData"
										data-t="6/29/2024 11:00:00 AM" data-tf="13"> <script>
											document
													.write(
															timeToText(
																	ToLocalTime('6/29/2024 11:00:00 AM'),
																	13))
										</script> 29/06/2024 18:00 Thứ bảy
									</span>
								</div>
								<div class="row">
									<div class="home" onclick="handleClick()"
										data-url="//football.bongdalu808.com/team/summary/42492">
										<div class="sclassName" id="sclassName">Wuhan Three
											Towns</div>
										<img id="imghome" name="" src="" width="80" height="80"
											alt="Wuhan Three Towns"> <i
											class="icon iconfont icon-font-collect-off" data-tid="42492"></i>
									</div>

									<div class="vs">
										<div class="row" id="headVs">
											<div id="mScore">
												<div class="end">
													<div class="score" id="score"></div>

													<div style="width: 40%; float: left;">
														<div class="row state ">Hết</div>
														<span class="row"
															style="color: var(- -textcolor-3); font-size: 14px;">
															(<span title="Score 1st Half">0-1</span>,<span
															title="Score 2nd Half">1-1</span>)
														</span>
													</div>


													<div class="score" id="score2"></div>
												</div>
											</div>
										</div>
									</div>

									<div class="guest" onclick="handleClick()"
										data-url="//football.bongdalu808.com/team/summary/804">
										<i class="icon iconfont icon-font-collect-off" data-tid="804"></i>
										<img id="imgaway" name="" src="" width="80" height="80"
											alt="Angola">
										<div class="sclassName" id="sclassName1"></div>
									</div>


								</div>

							</div>
						</div>

						<ul class="mintopnav v2">
							<li id="menu1" class="on"><a href="/match/live-2536557">Chi
									tiết</a></li>
							<li id="menu2" class=""><a href="/match/h2h-2536557">Phân
									tích</a></li>
							<li id="menu3" class=""><a href="/oddscomp/2536557">So
									sánh TL</a></li>
							<li id="menu9" class=""><a href="/textlive/2536557">Bình
									luận trực tiếp</a></li>
						</ul>

						<link
							href="//maxcdn.bootstrapcdn.com/bootstrap/3.3.0/css/bootstrap.min.css"
							rel="stylesheet" id="bootstrap-css">
						<script
							src="//maxcdn.bootstrapcdn.com/bootstrap/3.3.0/js/bootstrap.min.js"></script>
						<script src="//code.jquery.com/jquery-1.11.1.min.js"></script>
						<!------ Include the above in your HEAD tag ---------->

						<nav class="navbar navbar-default navbar-static-top">
						<div class="container-fluid">
							<div class="navbar-header">
								<button type="button" class="navbar-toggle collapsed"
									data-toggle="collapse"
									data-target="#bs-example-navbar-collapse-1">
									<span class="sr-only">Toggle navigation</span> <span
										class="icon-bar"></span> <span class="icon-bar"></span> <span
										class="icon-bar"></span>
								</button>
								<a class="navbar-brand" href="#"> ADMIN </a>
							</div>
							<div class="collapse navbar-collapse"
								id="bs-example-navbar-collapse-1">
								<ul class="nav navbar-nav navbar-right">
									<li><a
										href="http://www.sciax2.it/forum/utenti/-kik_226760/"
										target="_blank">Return back</a></li>
									<li class="dropdown "><a href="#" class="dropdown-toggle"
										data-toggle="dropdown" role="button" aria-expanded="false">
											Settings <span class="caret"></span>
									</a>
										<ul class="dropdown-menu" role="menu">
											<li class="dropdown-header">SETTINGS</li>
											<li class=""><a href="#">Link</a></li>
											<li class=""><a href="#">Other Link</a></li>
											<li class=""><a href="#">Other Link</a></li>
											<li class="divider"></li>
											<li><a href="#">Logout</a></li>
										</ul></li>
								</ul>
							</div>
						</div>
						</nav>
						<div class="container-fluid">
							<div class="col col-md-3">
								<div class="panel-group" id="accordion">
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" data-parent="#accordion"
													href="#collapse1"> Files</a>
											</h4>
										</div>
										<div id="collapse1" class="panel-collapse collapse in">
											<ul class="list-group">
												<li class="list-group-item"><span class="badge">253</span>
													New</li>
												<li class="list-group-item"><span class="badge">17</span>
													Deleted</li>
												<li class="list-group-item"><span class="badge">3</span>
													Reported</li>
											</ul>
										</div>
									</div>
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" data-parent="#accordion"
													href="#collapse2"> Blog</a>
											</h4>
										</div>
										<div id="collapse2" class="panel-collapse collapse">
											<ul class="list-group">
												<li class="list-group-item"><span class="badge">12</span>
													New</li>
												<li class="list-group-item"><span class="badge">5</span>
													Deleted</li>
											</ul>
										</div>
									</div>
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" data-parent="#accordion"
													href="#collapse3"> Settings</a>
											</h4>
										</div>
										<div id="collapse3" class="panel-collapse collapse">
											<ul class="list-group">
												<li class="list-group-item"><span class="badge">1</span>
													Users Reported</li>
												<li class="list-group-item"><span class="badge">5</span>
													User Waiting Activation</li>
											</ul>
										</div>
									</div>
								</div>
							</div>
							<div class="col col-md-9">
								<div class="row">
									<div class="col col-md-5">
										<h4>Phân tích chủ nhà</h4>
										Số bàn thủng <span class="pull-right strong"
											id="pull-banthung"> </span>
										<div class="progress">
											<div class="progress-bar progress-bar-danger"
												id="progress-bar-banthung" role="progressbar"
												aria-valuenow="50" aria-valuemin="0" aria-valuemax="100"
												style="width: 15%"></div>
										</div>

										Số bàn ghi <span class="pull-right strong" id="pull-banghi">+
											30%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-success"
												id="progress-bar-banghi" role="progressbar"
												aria-valuenow="30" aria-valuemin="0" aria-valuemax="100"
												style="width: 30%">30%</div>
										</div>

										Ghi phạt góc <span class="pull-right strong" id="pull-ghigoc">+
											8%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-warning"
												id="progress-bar-ghigoc" role="progressbar"
												aria-valuenow="8" aria-valuemin="0" aria-valuemax="100"
												style="width: 8%">8%</div>
										</div>
										Bị phạt góc <span class="pull-right strong" id="pull-bighigoc">+
											8%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-warning"
												id="progress-bar-bighigoc" role="progressbar"
												aria-valuenow="8" aria-valuemin="0" aria-valuemax="100"
												style="width: 8%">8%</div>
										</div>
										Thẻ Vàng <span class="pull-right strong" id="pull-thevang">+
											8%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-warning"
												id="progress-bar-thevang" role="progressbar"
												aria-valuenow="8" aria-valuemin="0" aria-valuemax="100"
												style="width: 8%">8%</div>
										</div>

									</div>
									<div class="col col-md-5">
										<h4>Phân tích đội khách</h4>
										Số bàn thủng<span class="pull-right strong"
											id="pull-banthung2">+ 45%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-success"
												id="progress-bar-banthung2" role="progressbar"
												aria-valuenow="45" aria-valuemin="0" aria-valuemax="100"
												style="width: 45%">45%</div>
										</div>

										Số bàn ghi<span class="pull-right strong" id="pull-banghi2">+
											57%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-success"
												id="progress-bar-banghi2" role="progressbar"
												aria-valuenow="57" aria-valuemin="0" aria-valuemax="100"
												style="width: 57%">57%</div>
										</div>

										Ghi phạt góc<span class="pull-right strong" id="pull-ghigoc2">+
											25%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-success"
												id="progress-bar-ghigoc2" role="progressbar"
												aria-valuenow="25" aria-valuemin="0" aria-valuemax="100"
												style="width: 25%">25%</div>
										</div>

										Bị phạt góc <span class="pull-right strong"
											id="pull-bighigoc2">+ 8%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-warning"
												id="progress-bar-bighigoc2" role="progressbar"
												aria-valuenow="8" aria-valuemin="0" aria-valuemax="100"
												style="width: 8%">8%</div>
										</div>
										Thẻ Vàng <span class="pull-right strong" id="pull-thevang2">+
											8%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-warning"
												id="progress-bar-thevang2" role="progressbar"
												aria-valuenow="8" aria-valuemin="0" aria-valuemax="100"
												style="width: 8%">8%</div>
										</div>
									</div>

									<div class="col col-md-5">
										<h4>Phân tích đối đầu</h4>
										Tỷ lệ trận đấu ghi nhiều bàn<span class="pull-right strong"
											id="pull-tranghiban">+ 45%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-success"
												id="progress-bar-tranghiban" role="progressbar"
												aria-valuenow="45" aria-valuemin="0" aria-valuemax="100"
												style="width: 45%">45%</div>
										</div>

										Tỷ lệ trận ghi nhiều góc<span class="pull-right strong"
											id="pull-tranghigoc">+ 57%</span>
										<div class="progress">
											<div class="progress-bar progress-bar-success"
												id="progress-bar-tranghigoc" role="progressbar"
												aria-valuenow="57" aria-valuemin="0" aria-valuemax="100"
												style="width: 57%">57%</div>
										</div>


									</div>
								</div>
							</div>
						</div>

						<div class="porletP" id="porletP5">

							<div>
								<h2 class="team-table-title">Thành tích đối đầu</h2>
								<table id="myTable" width="100%" border="0" align="center"
									cellpadding="0" cellspacing="0" class="team-table-other">
									<tbody>
										<tr align="center" class="other-title">
											<td colspan="16"><a
												onclick="javascript:openFbTeam(4411)"
												style="cursor: pointer">Zorya</a> &nbsp; <input
												onclick="initMatchListShow(3,1)" type="checkbox"
												id="cb_sos3"><label style="cursor: pointer"
												for="cb_sos3">Chủ</label>&nbsp;&nbsp; <input
												onclick="initMatchListShow(3,2)" type="checkbox"
												id="checkboxleague3" value="119" name="checkboxleague3">
												<label style="cursor: pointer" for="checkboxleague3">Giải
													đấu tương đồng</label> &nbsp;&nbsp; <input
												onclick="showOdds_all(3,3)" type="checkbox" id="ftType_3"><label
												style="cursor: pointer" for="ftType_3">HT</label>&nbsp;&nbsp;
												<select id="selectMatchCount3" class="countSelect"
												onchange="initMatchListShow(3,3)">
													<option value="1">1 trận gần</option>
													<option value="2">2 trận gần</option>
													<option value="3">3 trận gần</option>
													<option value="4">4 trận gần</option>
													<option value="5">5 trận gần</option>
													<option value="6">6 trận gần</option>
													<option value="7">7 trận gần</option>
													<option value="8">8 trận gần</option>
													<option value="9">9 trận gần</option>
													<option value="10" selected="'selected'">10 trận
														gần</option>
													<option value="11">11 trận gần</option>
													<option value="12">12 trận gần</option>
													<option value="13">13 trận gần</option>
													<option value="14">14 trận gần</option>
													<option value="15">15 trận gần</option>
													<option value="16">16 trận gần</option>
													<option value="17">17 trận gần</option>
													<option value="18">18 trận gần</option>
													<option value="19">19 trận gần</option>
													<option value="20">20 trận gần</option>
											</select></td>
										</tr>

										<tr name="vsBarTr">
											<td colspan="16">
												<div class="x-bar" style="">
													<div class="tit">
														<span class="home left"> Chủ <span id="hW_v3">2
																(20%)</span>
														</span> <span class="draw"> Hòa <span id="d_v3">3
																(30%)</span>
														</span> <span class="away right"> Khách <span id="gW_v3">5
																(50%)</span>
														</span>
													</div>
													<div class="bar">
														<span style="width: 20%;" class="home left" id="hWBar_v3"></span>
														<span class="draw" id="dBar_v3"></span> <span
															style="width: 50%;" class="away right" id="gWBar_v3"></span>
													</div>
												</div>
												<div class="x-bar" style="">
													<div class="tit">
														<span class="home left"> <span id="hsAvg_v3">1.1Bàn</span>
														</span> <span class="explain"> Ghi điểm/trận </span> <span
															class="away right"> <span id="gsAvg_v3">2Bàn</span>
														</span>
													</div>
													<div class="bar">
														<span class="home left" id="hsAvgRate_v3"
															style="width: 35%;"></span> <span class="away right"
															id="gsAvgRate_v3" style="width: 65%;"></span>
													</div>
												</div>

												<ul class="y-bar" style="">
													<li class="group">
														<div class="tit">
															Tỷ lệ Châu Á <span id="ahCount_v3">(10 Trận)</span>
														</div>
														<div class="bars">
															<div class="item">
																<div class="o-win bar" id="ahWBar_v3"
																	style="height: 70%;">
																	<span class="value win-f">70%</span> <span class="txt">Chủ</span>
																</div>
															</div>
															<div class="item">
																<div class="o-draw bar" id="ahDBar_v3"
																	style="height: 0%;">
																	<span class="value draw-f">0%</span> <span class="txt">Hòa</span>

																</div>
															</div>
															<div class="item">
																<div class="o-lose bar" id="ahLBar_v3"
																	style="height: 30%;">
																	<span class="value lose-f">30%</span> <span class="txt">Khách</span>
																</div>
															</div>
														</div>
													</li>
													<li class="group">
														<div class="tit">
															Tỷ lệ tài xỉu <span id="ouCount_v3">(10 Trận)</span>
														</div>
														<div class="bars">
															<div class="item">
																<div class="o-win bar" id="ouWBar_v3"
																	style="height: 60%;">
																	<span class="value win-f">60%</span> <span class="txt">Tài</span>
																</div>
															</div>
															<div class="item">
																<div class="o-draw bar" id="ouDBar_v3"
																	style="height: 0%;">
																	<span class="value draw-f">0%</span> <span class="txt">Hòa</span>

																</div>
															</div>
															<div class="item">
																<div class="o-lose bar" id="ouLBar_v3"
																	style="height: 40%;">
																	<span class="value lose-f">40%</span> <span class="txt">Xỉu</span>
																</div>
															</div>
														</div>
													</li>
												</ul>
											</td>
										</tr>

										<tr align="center" name="vsHeadTr">
											<th width="70" rowspan="2">Giải đấu</th>
											<th width="60" rowspan="2">Ngày</th>
											<th width="120" rowspan="2">Chủ</th>
											<th width="55" rowspan="2" id="FScore_3">Tỷ số</th>
											<th width="120" rowspan="2">Khách</th>
											<th width="55" rowspan="2" id="FCorner_3">Phạt góc</th>
											<th width="144px" colspan="4" class="ll no-b-l"><select
												onchange="showOdds_s(3,1);" id="sSelect_3">
													<option value="474">Sbobet</option>
													<option value="281">Bet365</option>
													<option value="18">12Bet</option>
													<option value="545">Crown</option>
													<option value="0">1x2</option>
													<option value="90">Easybet</option>
													<option value="115">William Hill</option>
													<option value="80">Macauslot</option>
													<option value="82">Ladbrokes</option>
											</select> &nbsp; <select onchange="showOdds_s(3,2);" id="sType_3">
													<option value="0">Ban đầu</option>
													<option value="1">Cuối cùng</option>
											</select></th>
											<th width="144px" colspan="4" class="ll no-b-l"><select
												onchange="showOdds_h(3,1);" id="hSelect_3">
													<option value="31">Sbobet</option>
													<option value="8">Bet365</option>
													<option value="24">12bet</option>
													<option value="3">Crown</option>
													<option value="12">Easybets</option>
											</select> &nbsp; <select onchange="showOdds_h(3,2);" id="hType_3">
													<option value="0">Ban đầu</option>
													<option value="1">Cuối cùng</option>
											</select></th>
											<th width="35" class="rl ll" rowspan="2">T/X</th>
										</tr>
										<tr align="center" name="vsHeadTr" ahpanlu="" oupanlu="">
											<th width="35" class="ll">Chủ</th>
											<th width="35">Hòa</th>
											<th width="35">Khách</th>
											<th width="35">T/B</th>
											<th width="35" class="ll">Chủ</th>
											<th width="35">HDP</th>
											<th width="35">Khách</th>
											<th width="35">HDP</th>
										</tr>





										<tr name="nodataTr" style="display: none;">
											<td colspan="16"
												style="line-height: 70px; font-weight: bold;">Không có
												dữ liệu!</td>
										</tr>
									</tbody>
								</table>

							</div>
						</div>

						<div class="porletP" id="porletP5">

							<div>
								<h2 class="team-table-title">Thành tích gần đây</h2>
								<table id="myTablehome" width="100%" border="0" align="center"
									cellpadding="0" cellspacing="0" class="team-table-other">
									<tbody>
										<tr align="center" class="other-title">
											<td colspan="16"><a
												onclick="javascript:openFbTeam(4411)"
												style="cursor: pointer">Zorya</a> &nbsp; <input
												onclick="initMatchListShow(3,1)" type="checkbox"
												id="cb_sos3"><label style="cursor: pointer"
												for="cb_sos3">Chủ</label>&nbsp;&nbsp; <input
												onclick="initMatchListShow(3,2)" type="checkbox"
												id="checkboxleague3" value="119" name="checkboxleague3">
												<label style="cursor: pointer" for="checkboxleague3">Giải
													đấu tương đồng</label> &nbsp;&nbsp; <input
												onclick="showOdds_all(3,3)" type="checkbox" id="ftType_3"><label
												style="cursor: pointer" for="ftType_3">HT</label>&nbsp;&nbsp;
												<select id="selectMatchCount3" class="countSelect"
												onchange="initMatchListShow(3,3)">
													<option value="1">1 trận gần</option>
													<option value="2">2 trận gần</option>
													<option value="3">3 trận gần</option>
													<option value="4">4 trận gần</option>
													<option value="5">5 trận gần</option>
													<option value="6">6 trận gần</option>
													<option value="7">7 trận gần</option>
													<option value="8">8 trận gần</option>
													<option value="9">9 trận gần</option>
													<option value="10" selected="'selected'">10 trận
														gần</option>
													<option value="11">11 trận gần</option>
													<option value="12">12 trận gần</option>
													<option value="13">13 trận gần</option>
													<option value="14">14 trận gần</option>
													<option value="15">15 trận gần</option>
													<option value="16">16 trận gần</option>
													<option value="17">17 trận gần</option>
													<option value="18">18 trận gần</option>
													<option value="19">19 trận gần</option>
													<option value="20">20 trận gần</option>
											</select></td>
										</tr>

										<tr name="vsBarTr">
											<td colspan="16">
												<div class="x-bar" style="">
													<div class="tit">
														<span class="home left"> Chủ <span id="hW_v3">2
																(20%)</span>
														</span> <span class="draw"> Hòa <span id="d_v3">3
																(30%)</span>
														</span> <span class="away right"> Khách <span id="gW_v3">5
																(50%)</span>
														</span>
													</div>
													<div class="bar">
														<span style="width: 20%;" class="home left" id="hWBar_v3"></span>
														<span class="draw" id="dBar_v3"></span> <span
															style="width: 50%;" class="away right" id="gWBar_v3"></span>
													</div>
												</div>
												<div class="x-bar" style="">
													<div class="tit">
														<span class="home left"> <span id="hsAvg_v3">1.1Bàn</span>
														</span> <span class="explain"> Ghi điểm/trận </span> <span
															class="away right"> <span id="gsAvg_v3">2Bàn</span>
														</span>
													</div>
													<div class="bar">
														<span class="home left" id="hsAvgRate_v3"
															style="width: 35%;"></span> <span class="away right"
															id="gsAvgRate_v3" style="width: 65%;"></span>
													</div>
												</div>

												<ul class="y-bar" style="">
													<li class="group">
														<div class="tit">
															Tỷ lệ Châu Á <span id="ahCount_v3">(10 Trận)</span>
														</div>
														<div class="bars">
															<div class="item">
																<div class="o-win bar" id="ahWBar_v3"
																	style="height: 70%;">
																	<span class="value win-f">70%</span> <span class="txt">Chủ</span>
																</div>
															</div>
															<div class="item">
																<div class="o-draw bar" id="ahDBar_v3"
																	style="height: 0%;">
																	<span class="value draw-f">0%</span> <span class="txt">Hòa</span>

																</div>
															</div>
															<div class="item">
																<div class="o-lose bar" id="ahLBar_v3"
																	style="height: 30%;">
																	<span class="value lose-f">30%</span> <span class="txt">Khách</span>
																</div>
															</div>
														</div>
													</li>
													<li class="group">
														<div class="tit">
															Tỷ lệ tài xỉu <span id="ouCount_v3">(10 Trận)</span>
														</div>
														<div class="bars">
															<div class="item">
																<div class="o-win bar" id="ouWBar_v3"
																	style="height: 60%;">
																	<span class="value win-f">60%</span> <span class="txt">Tài</span>
																</div>
															</div>
															<div class="item">
																<div class="o-draw bar" id="ouDBar_v3"
																	style="height: 0%;">
																	<span class="value draw-f">0%</span> <span class="txt">Hòa</span>

																</div>
															</div>
															<div class="item">
																<div class="o-lose bar" id="ouLBar_v3"
																	style="height: 40%;">
																	<span class="value lose-f">40%</span> <span class="txt">Xỉu</span>
																</div>
															</div>
														</div>
													</li>
												</ul>
											</td>
										</tr>

										<tr align="center" name="vsHeadTr">
											<th width="70" rowspan="2">Giải đấu</th>
											<th width="60" rowspan="2">Ngày</th>
											<th width="120" rowspan="2">Chủ</th>
											<th width="55" rowspan="2" id="FScore_3">Tỷ số</th>
											<th width="120" rowspan="2">Khách</th>
											<th width="55" rowspan="2" id="FCorner_3">Phạt góc</th>
											<th width="144px" colspan="4" class="ll no-b-l"><select
												onchange="showOdds_s(3,1);" id="sSelect_3">
													<option value="474">Sbobet</option>
													<option value="281">Bet365</option>
													<option value="18">12Bet</option>
													<option value="545">Crown</option>
													<option value="0">1x2</option>
													<option value="90">Easybet</option>
													<option value="115">William Hill</option>
													<option value="80">Macauslot</option>
													<option value="82">Ladbrokes</option>
											</select> &nbsp; <select onchange="showOdds_s(3,2);" id="sType_3">
													<option value="0">Ban đầu</option>
													<option value="1">Cuối cùng</option>
											</select></th>
											<th width="144px" colspan="4" class="ll no-b-l"><select
												onchange="showOdds_h(3,1);" id="hSelect_3">
													<option value="31">Sbobet</option>
													<option value="8">Bet365</option>
													<option value="24">12bet</option>
													<option value="3">Crown</option>
													<option value="12">Easybets</option>
											</select> &nbsp; <select onchange="showOdds_h(3,2);" id="hType_3">
													<option value="0">Ban đầu</option>
													<option value="1">Cuối cùng</option>
											</select></th>
											<th width="35" class="rl ll" rowspan="2">T/X</th>
										</tr>
										<tr align="center" name="vsHeadTr" ahpanlu="" oupanlu="">
											<th width="35" class="ll">Chủ</th>
											<th width="35">Hòa</th>
											<th width="35">Khách</th>
											<th width="35">T/B</th>
											<th width="35" class="ll">Chủ</th>
											<th width="35">HDP</th>
											<th width="35">Khách</th>
											<th width="35">HDP</th>
										</tr>





										<tr name="nodataTr" style="display: none;">
											<td colspan="16"
												style="line-height: 70px; font-weight: bold;">Không có
												dữ liệu!</td>
										</tr>
									</tbody>
								</table>
								<table id="myTableaway" width="100%" border="0" align="center"
									cellpadding="0" cellspacing="0" class="team-table-other">
									<tbody>
										<tr align="center" class="other-title">
											<td colspan="16"><a
												onclick="javascript:openFbTeam(4411)"
												style="cursor: pointer">Zorya</a> &nbsp; <input
												onclick="initMatchListShow(3,1)" type="checkbox"
												id="cb_sos3"><label style="cursor: pointer"
												for="cb_sos3">Chủ</label>&nbsp;&nbsp; <input
												onclick="initMatchListShow(3,2)" type="checkbox"
												id="checkboxleague3" value="119" name="checkboxleague3">
												<label style="cursor: pointer" for="checkboxleague3">Giải
													đấu tương đồng</label> &nbsp;&nbsp; <input
												onclick="showOdds_all(3,3)" type="checkbox" id="ftType_3"><label
												style="cursor: pointer" for="ftType_3">HT</label>&nbsp;&nbsp;
												<select id="selectMatchCount3" class="countSelect"
												onchange="initMatchListShow(3,3)">
													<option value="1">1 trận gần</option>
													<option value="2">2 trận gần</option>
													<option value="3">3 trận gần</option>
													<option value="4">4 trận gần</option>
													<option value="5">5 trận gần</option>
													<option value="6">6 trận gần</option>
													<option value="7">7 trận gần</option>
													<option value="8">8 trận gần</option>
													<option value="9">9 trận gần</option>
													<option value="10" selected="'selected'">10 trận
														gần</option>
													<option value="11">11 trận gần</option>
													<option value="12">12 trận gần</option>
													<option value="13">13 trận gần</option>
													<option value="14">14 trận gần</option>
													<option value="15">15 trận gần</option>
													<option value="16">16 trận gần</option>
													<option value="17">17 trận gần</option>
													<option value="18">18 trận gần</option>
													<option value="19">19 trận gần</option>
													<option value="20">20 trận gần</option>
											</select></td>
										</tr>

										<tr name="vsBarTr">
											<td colspan="16">
												<div class="x-bar" style="">
													<div class="tit">
														<span class="home left"> Chủ <span id="hW_v3">2
																(20%)</span>
														</span> <span class="draw"> Hòa <span id="d_v3">3
																(30%)</span>
														</span> <span class="away right"> Khách <span id="gW_v3">5
																(50%)</span>
														</span>
													</div>
													<div class="bar">
														<span style="width: 20%;" class="home left" id="hWBar_v3"></span>
														<span class="draw" id="dBar_v3"></span> <span
															style="width: 50%;" class="away right" id="gWBar_v3"></span>
													</div>
												</div>
												<div class="x-bar" style="">
													<div class="tit">
														<span class="home left"> <span id="hsAvg_v3">1.1Bàn</span>
														</span> <span class="explain"> Ghi điểm/trận </span> <span
															class="away right"> <span id="gsAvg_v3">2Bàn</span>
														</span>
													</div>
													<div class="bar">
														<span class="home left" id="hsAvgRate_v3"
															style="width: 35%;"></span> <span class="away right"
															id="gsAvgRate_v3" style="width: 65%;"></span>
													</div>
												</div>

												<ul class="y-bar" style="">
													<li class="group">
														<div class="tit">
															Tỷ lệ Châu Á <span id="ahCount_v3">(10 Trận)</span>
														</div>
														<div class="bars">
															<div class="item">
																<div class="o-win bar" id="ahWBar_v3"
																	style="height: 70%;">
																	<span class="value win-f">70%</span> <span class="txt">Chủ</span>
																</div>
															</div>
															<div class="item">
																<div class="o-draw bar" id="ahDBar_v3"
																	style="height: 0%;">
																	<span class="value draw-f">0%</span> <span class="txt">Hòa</span>

																</div>
															</div>
															<div class="item">
																<div class="o-lose bar" id="ahLBar_v3"
																	style="height: 30%;">
																	<span class="value lose-f">30%</span> <span class="txt">Khách</span>
																</div>
															</div>
														</div>
													</li>
													<li class="group">
														<div class="tit">
															Tỷ lệ tài xỉu <span id="ouCount_v3">(10 Trận)</span>
														</div>
														<div class="bars">
															<div class="item">
																<div class="o-win bar" id="ouWBar_v3"
																	style="height: 60%;">
																	<span class="value win-f">60%</span> <span class="txt">Tài</span>
																</div>
															</div>
															<div class="item">
																<div class="o-draw bar" id="ouDBar_v3"
																	style="height: 0%;">
																	<span class="value draw-f">0%</span> <span class="txt">Hòa</span>

																</div>
															</div>
															<div class="item">
																<div class="o-lose bar" id="ouLBar_v3"
																	style="height: 40%;">
																	<span class="value lose-f">40%</span> <span class="txt">Xỉu</span>
																</div>
															</div>
														</div>
													</li>
												</ul>
											</td>
										</tr>

										<tr align="center" name="vsHeadTr">
											<th width="70" rowspan="2">Giải đấu</th>
											<th width="60" rowspan="2">Ngày</th>
											<th width="120" rowspan="2">Chủ</th>
											<th width="55" rowspan="2" id="FScore_3">Tỷ số</th>
											<th width="120" rowspan="2">Khách</th>
											<th width="55" rowspan="2" id="FCorner_3">Phạt góc</th>
											<th width="144px" colspan="4" class="ll no-b-l"><select
												onchange="showOdds_s(3,1);" id="sSelect_3">
													<option value="474">Sbobet</option>
													<option value="281">Bet365</option>
													<option value="18">12Bet</option>
													<option value="545">Crown</option>
													<option value="0">1x2</option>
													<option value="90">Easybet</option>
													<option value="115">William Hill</option>
													<option value="80">Macauslot</option>
													<option value="82">Ladbrokes</option>
											</select> &nbsp; <select onchange="showOdds_s(3,2);" id="sType_3">
													<option value="0">Ban đầu</option>
													<option value="1">Cuối cùng</option>
											</select></th>
											<th width="144px" colspan="4" class="ll no-b-l"><select
												onchange="showOdds_h(3,1);" id="hSelect_3">
													<option value="31">Sbobet</option>
													<option value="8">Bet365</option>
													<option value="24">12bet</option>
													<option value="3">Crown</option>
													<option value="12">Easybets</option>
											</select> &nbsp; <select onchange="showOdds_h(3,2);" id="hType_3">
													<option value="0">Ban đầu</option>
													<option value="1">Cuối cùng</option>
											</select></th>
											<th width="35" class="rl ll" rowspan="2">T/X</th>
										</tr>
										<tr align="center" name="vsHeadTr" ahpanlu="" oupanlu="">
											<th width="35" class="ll">Chủ</th>
											<th width="35">Hòa</th>
											<th width="35">Khách</th>
											<th width="35">T/B</th>
											<th width="35" class="ll">Chủ</th>
											<th width="35">HDP</th>
											<th width="35">Khách</th>
											<th width="35">HDP</th>
										</tr>





										<tr name="nodataTr" style="display: none;">
											<td colspan="16"
												style="line-height: 70px; font-weight: bold;">Không có
												dữ liệu!</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>





					</div>

				</div>
			</div>
		</div>

	</div>
	</div>

	<style>
div.row1 {
	text-align: center;
}

div.home {
	width: 35%;
	float: left;
	display: flex;
	justify-content: flex-end;
	align-items: center;
}

div.vs {
	width: 30%;
	float: left;
	text-align: center;
}

div.guest {
	width: 30%;
	float: left;
	display: flex;
	/* justify-content: flex-end; */
	align-items: center;
}

div.score {
	width: 25%;
	font-size: 40px;
	line-height: 40px;
	font-weight: bold;
	font-family: "Sofascore Sans Condensed", sans-serif;
	float: left;
}

div.row.state {
	font-size: 14px;
	line-height: 20px;
	word-break: break-all;
	font-weight: bold;
}

ul.mintopnav.v2 {
	text-align: center;
}

ul.mintopnav.v2 li {
	display: inline-block;
}

.mintopnav a {
	display: inline-block;
	padding: 0 30px;
	border-radius: 2px 2px 0 0;
	background-color: #e5e5e5;
	text-align: center;
	float: none;
	line-height: 30px;
	position: relative;
}
</style>

	<script>
				$(document)
						.ready(
								function() {
									 var getUrlParameter = function getUrlParameter(sParam) {
					                	    var sPageURL = window.location.search.substring(1),
					                	        sURLVariables = sPageURL.split('&'),
					                	        sParameterName,
					                	        i;

					                	    for (i = 0; i < sURLVariables.length; i++) {
					                	        sParameterName = sURLVariables[i].split('=');

					                	        if (sParameterName[0] === sParam) {
					                	            return sParameterName[1] === undefined ? true : decodeURIComponent(sParameterName[1]);
					                	        }
					                	    }
					                	    return false;
					                	};
					                	var id = getUrlParameter('id');
					                	var limitBanThang = getUrlParameter('limitBanThang');
					                	var date = getUrlParameter('date');					                
					                	var limitTranDauGhiBan = getUrlParameter('limitTranDauGhiBan');
					                	var limitBanDoiDau = getUrlParameter('limitBanDoiDau');
					                	var limitSoPhatGoc = getUrlParameter('limitSoPhatGoc');
					              
					                	
					                	
									$.ajax({
												url : "${APIurl}",
												data : {
													id : id,
													limitBanThang : limitBanThang.valueOf(),
													date : date.toString(),
													limitTranDauGhiBan : limitTranDauGhiBan.valueOf(),
													limitBanDoiDau : limitBanDoiDau.valueOf(),
													limitSoPhatGoc : limitSoPhatGoc.valueOf()

												},
												dataType : 'json',
												cache : false,

												success : function(data) {
													$("#sclassName").html(data.teamDtos[0].name);
													$("#sclassName1").html(data.teamDtos[1].name);
													$("#score").html(data.goalsDtos[0].goal_time);
													$("#score2").html(data.goalsDtos[1].goal_time);
													$("#imghome").attr("src",data.teamDtos[0].logo);
													$("#imgaway").attr("src",data.teamDtos[1].logo);
													
													
													$("#test2").html(
															"Hello world!");

													$("#progress-bar-banthung")
															.html(
																	data.hashMapPhanTramBanThung[data.teamDtos[0].id]
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapPhanTramBanThung[data.teamDtos[0].id]
																			+ "%");
													$("#pull-banthung")
															.html(
																	data.hashMapBanThung[data.teamDtos[0].id]
																			+ "<b></b>");
													$("#progress-bar-banghi")
															.html(
																	data.hashMapPhanTramGhiBan[data.teamDtos[0].id]
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapPhanTramGhiBan[data.teamDtos[0].id]
																			+ "%");
													$("#pull-banghi")
															.html(
																	data.hashMapBanGhi[data.teamDtos[0].id]
																			+ "<b></b>");
													$("#progress-bar-ghigoc")
															.html(
																	data.hashMapPhanTramGhiGoc[data.teamDtos[0].id]
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapPhanTramGhiGoc[data.teamDtos[0].id]
																			+ "%");
													$("#pull-ghigoc")
															.html(
																	data.hashMapGhiPhatGoc[data.teamDtos[0].id]
																			+ "<b></b>");
													$("#progress-bar-bighigoc")
															.html(
																	data.hashMapPhanTramBiPhatGoc[data.teamDtos[0].id]
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapBiPhatGoc[data.teamDtos[0].id]
																			+ "%");
													$("#pull-bighigoc")
															.html(
																	data.hashMapBiPhatGoc[data.teamDtos[0].id]
																			+ "<b></b>");
													$("#progress-bar-thevang")
															.html(
																	data.hashMapPhanTramTheVang[data.teamDtos[0].id]
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapPhanTramTheVang[data.teamDtos[0].id]
																			+ "%");
													$("#pull-thevang")
															.html(
																	data.hashMapTheVang[data.teamDtos[0].id]
																			+ "<b></b>");

													$("#progress-bar-banthung2")
															.html(
																	data.hashMapPhanTramBanThung[data.teamDtos[1].id]
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapPhanTramBanThung[data.teamDtos[1].id]
																			+ "%");
													$("#pull-banthung2")
															.html(
																	data.hashMapBanThung[data.teamDtos[1].id]
																			+ "<b></b>");
													$("#progress-bar-banghi2")
															.html(
																	data.hashMapPhanTramGhiBan[data.teamDtos[1].id]
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapPhanTramGhiBan[data.teamDtos[1].id]
																			+ "%");
													$("#pull-banghi2")
															.html(
																	data.hashMapBanGhi[data.teamDtos[1].id]
																			+ "<b></b>");
													$("#progress-bar-ghigoc2")
															.html(
																	data.hashMapPhanTramGhiGoc[data.teamDtos[1].id]
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapPhanTramGhiGoc[data.teamDtos[1].id]
																			+ "%");
													$("#pull-ghigoc2")
															.html(
																	data.hashMapGhiPhatGoc[data.teamDtos[1].id]
																			+ "<b></b>");
													$("#progress-bar-bighigoc2")
															.html(
																	data.hashMapPhanTramBiPhatGoc[data.teamDtos[1].id]
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapBiPhatGoc[data.teamDtos[1].id]
																			+ "%");
													$("#pull-bighigoc2")
															.html(
																	data.hashMapBiPhatGoc[data.teamDtos[1].id]
																			+ "<b></b>");
													$("#progress-bar-thevang2")
															.html(
																	data.hashMapPhanTramTheVang[data.teamDtos[1].id]
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapPhanTramTheVang[data.teamDtos[1].id]
																			+ "%");
													$("#pull-thevang2")
															.html(
																	data.hashMapTheVang[data.teamDtos[1].id]
																			+ "<b></b>");

													$(
															"#progress-bar-tranghiban")
															.html(
																	data.phanTramGhiBanDoiDau
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapPhanTramTheVang[data.teamDtos[1].id]
																			+ "%");
													$("#pull-tranghiban")
															.html(
																	data.soTranGhiBan
																			+ "<b>/</b>"
																			+ data.tongSoTranDoiDau);

													$(
															"#progress-bar-tranghigoc")
															.html(
																	data.phanTramGocDoiDau
																			+ "<b>%</b>")
															.css(
																	'width',
																	data.hashMapPhanTramTheVang[data.teamDtos[1].id]
																			+ "%");
													$("#pull-tranghigoc")
															.html(
																	data.soTranGhiGoc
																			+ "<b>/</b>"
																			+ data.tongSoTranDoiDau);

													
													

												},
												error : function(e) {
													alert("loi roi");
												}
											});
									
				                 
								
	                               
					                
					                 

					                 $.ajax({

											url : "${APIfixturedoidau}",
											data : {
												home : 2,
												away : 4,
												date : "2020-10-30",
												limit : 4

											},
											dataType : 'json',
											cache : false,

											success : function(data) {
	                                     
	                                      //   alert(data);
	        				                 
	        				                 for (var i = 0; i < data.length; i++) {
	                                             // alert(data[i].hashMapPhanTramGhiBan[data[i].teamDtos[0].id])
	                                             let
	                                             bodytable = "<tr id=\"tr3_1\" align=\"center\" style=\"\" vs=\"1\" name=\"119\"\r\n"
	                                               	+ "											index=\"2271601\" info=\"0,3,4411,0,1\" ahpanlu=\"0\" oupanlu=\"2\">\r\n"
	                                               	+ "											<td height=\"25\" title=\"VĐQG Ukraine\" id = \"giaidau\">UKR D1</td>\r\n"
	                                               	+ "											\r\n"
	                                               	+ "											<td><span name=\"timeData\" data-t=\"2023-05-24 14:00:00\"\r\n"
	                                               	+ "												data-tf=\"3\"> 24/05/2023\r\n"
	                                               	+ "											</span></td>\r\n"
	                                               	+ "											<td><a onclick=\"soccerDbPage.team(4411)\"><span\r\n"
	                                               	+ "													class=\"team-home-f\">" +data[i].fixtureDto.teamDtos[0].name + "</span></a></td>\r\n"
	                                               	+ "											<td style=\"cursor: pointer;\"\r\n"
	                                               	+ "												onclick=\"soccerInPage.detail(2271601, 'Zorya', 'FC Shakhtar Donetsk', 'VĐQG Ukraine')\"><span\r\n"
	                                               	+ "												class=\"fscore_3 red2\"> " + data[i].thongKeHome[0][1] + "  - "+ data[i].thongKeAway[0][1] +"</span><span class=\"hscore_3\">(0-1)</span></td>\r\n"
	                                               	+ "											<td><a onclick=\"soccerDbPage.team(716)\"><span\r\n"
	                                               	+ "													class=\"\">" +data[i].fixtureDto.teamDtos[1].name + "</span></a></td>\r\n"
	                                               	+ "											<td><span class=\"fcorner_3\">" +data[i].thongKeHome[0][2] + "  - "+ data[i].thongKeAway[0][2] +"</span><span\r\n"
	                                               	+ "												class=\"hcorner_3\">(4-2)</span></td>\r\n"
	                                               	+ "											<td class=\"hbg-td1\" name=\"oddsData\" data-o=\"3.25\" data-e=\"1\">3.25</td>\r\n"
	                                               	+ "											<td class=\"hbg-td1\" name=\"oddsData\" data-o=\"3.40\" data-e=\"1\">3.40</td>\r\n"
	                                               	+ "											<td class=\"hbg-td1\" name=\"oddsData\" data-o=\"1.93\" data-e=\"1\">1.93</td>\r\n"
	                                               	+ "											<td class=\"hbg-td1\"><span class=\"o-lose\">B</span></td>\r\n"
	                                               	+ "											<td data-o=\"0.94\">0.94</td>\r\n"
	                                               	+ "											<td data-o=\"-0.5\">-0.5</td>\r\n"
	                                               	+ "											<td data-o=\"0.94\">0.94</td>\r\n"
	                                               	+ "											<td><span class=\"o-lose\">B</span></td>\r\n"
	                                               	+ "											<td><span class=\"o-win\">T</span></td>\r\n"
	                                               	+ "										</tr>";
	                                           bodytable = bodytable + "</tr>";
	                                             //alert(data[i].teamDtos[0].name)
	                                             $('#myTable').append(bodytable);

	                                         }
												
												
												
											},
											error : function(e) {
												alert("loi roi api 2");
											}
										});
	                               
					                 
					            	 $.ajax({

											url : "${APIurlPhongDo}",
											data : {
												teamId : 14,
												date : "2024-04-18",
												limit : 4

											},
											dataType : 'json',
											cache : false,

											success : function(data) {
												
	                                           
	                                            for (var i = 0; i <  data.length; i++) {
	                                                
	                                                let
	                                                    bodytable = "<tr id=\"tr3_1\" align=\"center\" style=\"\" vs=\"1\" name=\"119\"\r\n"
	                                                    	+ "											index=\"2271601\" info=\"0,3,4411,0,1\" ahpanlu=\"0\" oupanlu=\"2\">\r\n"
	                                                    	+ "											<td height=\"25\" title=\"VĐQG Ukraine\" id = \"giaidau\">UKR D1</td>\r\n"
	                                                    	+ "											\r\n"
	                                                    	+ "											<td><span name=\"timeData\" data-t=\"2023-05-24 14:00:00\"\r\n"
	                                                    	+ "												data-tf=\"3\"> 24/05/2023\r\n"
	                                                    	+ "											</span></td>\r\n"
	                                                    	+ "											<td><a onclick=\"soccerDbPage.team(4411)\"><span\r\n"
	                                                    	+ "													class=\"team-home-f\">" +data[i].fixtureDto.teamDtos[0].name + "</span></a></td>\r\n"
	                                                    	+ "											<td style=\"cursor: pointer;\"\r\n"
	                                                    	+ "												onclick=\"soccerInPage.detail(2271601, 'Zorya', 'FC Shakhtar Donetsk', 'VĐQG Ukraine')\"><span\r\n"
	                                                    	+ "												class=\"fscore_3 red2\"> " + data[i].thongKeHome[0][1] + "  - "+ data[i].thongKeAway[0][1] +"</span><span class=\"hscore_3\">(0-1)</span></td>\r\n"
	                                                    	+ "											<td><a onclick=\"soccerDbPage.team(716)\"><span\r\n"
	                                                    	+ "													class=\"\">" +data[i].fixtureDto.teamDtos[1].name + "</span></a></td>\r\n"
	                                                    	+ "											<td><span class=\"fcorner_3\">" +data[i].thongKeHome[0][2] + "  - "+ data[i].thongKeAway[0][2] +"</span><span\r\n"
	                                                    	+ "												class=\"hcorner_3\">(4-2)</span></td>\r\n"
	                                                    	+ "											<td class=\"hbg-td1\" name=\"oddsData\" data-o=\"3.25\" data-e=\"1\">3.25</td>\r\n"
	                                                    	+ "											<td class=\"hbg-td1\" name=\"oddsData\" data-o=\"3.40\" data-e=\"1\">3.40</td>\r\n"
	                                                    	+ "											<td class=\"hbg-td1\" name=\"oddsData\" data-o=\"1.93\" data-e=\"1\">1.93</td>\r\n"
	                                                    	+ "											<td class=\"hbg-td1\"><span class=\"o-lose\">B</span></td>\r\n"
	                                                    	+ "											<td data-o=\"0.94\">0.94</td>\r\n"
	                                                    	+ "											<td data-o=\"-0.5\">-0.5</td>\r\n"
	                                                    	+ "											<td data-o=\"0.94\">0.94</td>\r\n"
	                                                    	+ "											<td><span class=\"o-lose\">B</span></td>\r\n"
	                                                    	+ "											<td><span class=\"o-win\">T</span></td>\r\n"
	                                                    	+ "										</tr>";
	                                                bodytable = bodytable + "</tr>";
	                                                //alert(data[i].teamDtos[0].name)
	                                                $('#myTableaway').append(bodytable);

	                                            }
	                                            
	                                        
												
												
												
												
											},
											error : function(e) {
												alert("loi roi api 2");
											}
										}); 
					                 
					                 
					            	 $.ajax({

											url : "${APIurlPhongDo}",
											data : {
												teamId : 16,
												date : "2024-04-18",
												limit : 4

											},
											dataType : 'json',
											cache : false,

											success : function(data) {
												
	                                           
	                                            for (var i = 0; i <  data.length; i++) {
	                                                
	                                                let
	                                                    bodytable = "<tr id=\"tr3_1\" align=\"center\" style=\"\" vs=\"1\" name=\"119\"\r\n"
	                                                    	+ "											index=\"2271601\" info=\"0,3,4411,0,1\" ahpanlu=\"0\" oupanlu=\"2\">\r\n"
	                                                    	+ "											<td height=\"25\" title=\"VĐQG Ukraine\" id = \"giaidau\">UKR D1</td>\r\n"
	                                                    	+ "											\r\n"
	                                                    	+ "											<td><span name=\"timeData\" data-t=\"2023-05-24 14:00:00\"\r\n"
	                                                    	+ "												data-tf=\"3\"> 24/05/2023\r\n"
	                                                    	+ "											</span></td>\r\n"
	                                                    	+ "											<td><a onclick=\"soccerDbPage.team(4411)\"><span\r\n"
	                                                    	+ "													class=\"team-home-f\">" +data[i].fixtureDto.teamDtos[0].name + "</span></a></td>\r\n"
	                                                    	+ "											<td style=\"cursor: pointer;\"\r\n"
	                                                    	+ "												onclick=\"soccerInPage.detail(2271601, 'Zorya', 'FC Shakhtar Donetsk', 'VĐQG Ukraine')\"><span\r\n"
	                                                    	+ "												class=\"fscore_3 red2\"> " + data[i].thongKeHome[0][1] + "  - "+ data[i].thongKeAway[0][1] +"</span><span class=\"hscore_3\">(0-1)</span></td>\r\n"
	                                                    	+ "											<td><a onclick=\"soccerDbPage.team(716)\"><span\r\n"
	                                                    	+ "													class=\"\">" +data[i].fixtureDto.teamDtos[1].name + "</span></a></td>\r\n"
	                                                    	+ "											<td><span class=\"fcorner_3\">" +data[i].thongKeHome[0][2] + "  - "+ data[i].thongKeAway[0][2] +"</span><span\r\n"
	                                                    	+ "												class=\"hcorner_3\">(4-2)</span></td>\r\n"
	                                                    	+ "											<td class=\"hbg-td1\" name=\"oddsData\" data-o=\"3.25\" data-e=\"1\">3.25</td>\r\n"
	                                                    	+ "											<td class=\"hbg-td1\" name=\"oddsData\" data-o=\"3.40\" data-e=\"1\">3.40</td>\r\n"
	                                                    	+ "											<td class=\"hbg-td1\" name=\"oddsData\" data-o=\"1.93\" data-e=\"1\">1.93</td>\r\n"
	                                                    	+ "											<td class=\"hbg-td1\"><span class=\"o-lose\">B</span></td>\r\n"
	                                                    	+ "											<td data-o=\"0.94\">0.94</td>\r\n"
	                                                    	+ "											<td data-o=\"-0.5\">-0.5</td>\r\n"
	                                                    	+ "											<td data-o=\"0.94\">0.94</td>\r\n"
	                                                    	+ "											<td><span class=\"o-lose\">B</span></td>\r\n"
	                                                    	+ "											<td><span class=\"o-win\">T</span></td>\r\n"
	                                                    	+ "										</tr>";
	                                                bodytable = bodytable + "</tr>";
	                                                //alert(data[i].teamDtos[0].name)
	                                                $('#myTablehome').append(bodytable);

	                                            }
	                                            
	                                        
												
												
												
												
											},
											error : function(e) {
												alert("loi roi api 2");
											}
										}); 
					                 
					               
	                            
									
					                
									
								});
				
				
				
				
				
			</script>



</body>

</html>