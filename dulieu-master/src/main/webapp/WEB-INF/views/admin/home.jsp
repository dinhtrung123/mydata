<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <script src="//code.jquery.com/jquery-1.11.1.min.js"></script>
       <c:url var="phantich" value="/admin/phantichtrandau"/>
    <c:url var="APIurl" value="/api/allfixture"/>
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
                            <li>
                                <i class="ace-icon fa fa-home home-icon"></i>
                                <a href="#">Trang chủ</a>
                            </li>
                        </ul>
                        <!-- /.breadcrumb -->

                    </div>
                    <div class="page-content">
                        <div class="row">
                            <div class="col-xs-12">

						<div class="container">
							<h2>Column Sizing</h2>
							<p>The form below shows input elements with different widths
								using different .col-xs-* classes:</p>
							<form id="myForm" method="get" >
								<div class="form-group row">
								
									<div class="col-xs-1">
										<label for="limitBanThang">Giới hạn bàn thắng</label> <select
											name="cars" id="limitBanThang">
											<option value="10">10</option>
											<option value="11">11</option>
											<option value="12" selected>12</option>
											<option value="13">13</option>
											<option value="14">14</option>
											<option value="15">15</option>
											<option value="16" >16</option>
											<option value="17">17</option>
											<option value="18">18</option>
											<option value="19">19</option>
										</select>
									</div>
									<div class="col-xs-1">
										<label for="date">Ngày thi đấu</label> <select
											name="cars" id="date">
											<input id="date"  maxlength="10" placeholder="mm-dd-yyyy" type="text" />
											
										</select>
									</div>
									
									<div class="col-xs-1">
										<label for="limitTranDauGhiBan">Giới hạn trận đấu</label> <select
											name="cars" id="limitTranDauGhiBan">
											<option value="4" selected>4</option>
											<option value="5">5</option>
											<option value="6">6</option>
											<option value="7">7</option>
											<option value="8">8</option>
											<option value="9">9</option>
											<option value="10">10</option>
											<option value="11">11</option>
											<option value="12">12</option>
											<option value="13">13</option>
										</select>
									</div>
									<div class="col-xs-1">
										<label for="limitBanDoiDau">Giới hạn bàn đối đầu</label> <select
											name="cars" id="limitBanDoiDau">
											<option value="1" selected>1</option>
											<option value="2">2</option>
											<option value="3">3</option>
											<option value="4" >4</option>
											<option value="5">5</option>
											<option value="6">6</option>
											<option value="7">7</option>
											<option value="8">8</option>
											<option value="9">9</option>
											<option value="10">10</option>
											<option value="11">11</option>
											<option value="12">12</option>
											<option value="13">13</option>
										</select>
									</div>
									<div class="col-xs-1">
										<label for="limitSoPhatGoc">Giới hạn số phạt góc</label> <select
											name="cars" id="limitSoPhatGoc">
											<option value="6" selected >6</option>
											 <option value="7">7</option>
											<option value="8">8</option>
											<option value="9">9</option>
											<option value="10">10</option>
											<option value="11">11</option>
											<option value="12" >12</option>
											<option value="13">13</option>
											<option value="14">14</option>
											<option value="15">15</option>
											<option value="16" >16</option>
											<option value="17">17</option>
											<option value="18">18</option>
											<option value="19">19</option>
										</select>
									</div>
									
									<div class="col-xs-1">
										<label for="ex">col-xs-3</label> <button id="submit" type="submit" class="btn btn-default">Submit</button>
											
									</div>
								</div>
								 
							</form>
							
						</div>
			
						<table id="" width="100%" align="center" cellspacing="0" border="0" cellpadding="0" style="
                                    width: -webkit-fill-available;  height: 30px; ">
                                    <tr id="tr_0" class="scoretitle">

                                        <td id="leagueTh" width="3%" style="">Giải</td>
                                        <td width="auto" align="left">Giờ</td>
                                        <td width="10%" align="center">Chủ</td>
                                        <td id="ScoreTh" width="10%" align="center">Tỷ số</td>
                                        <td width="10%" align="left">Khách</td>
                                        <td width="5%%" align="left">%Ghi bàn</td>
                                        <td width="5%%" align="left">%Thủng bàn</td>
                                        <td width="5%%" align="left">%Ghi Goc</td>
                                        <td width="5%%" align="left">%Bi Phat Goc</td>
                                        <td width="5%"><i class="icon iconfont icon-font-report3"></i></td>
                                        <td width="5%" id="HtTh">H-T</td>
                                        <td class="data_td" width="6%">Số liệu</td>
                                        <td id="oddsHead" width="15%" colspan="3" class="oddsHead"><select id="CompanySel">
												<option value="31">Sbobet</option>
												<option value="8">BET365</option>
												<option value="23">188BET</option>
												<option value="17">M88</option>
												<option value="24">12BET</option>
												<option value="3">Crown</option>
												<option value="22">10BET</option>
											</select></td>
                                    </tr>
                                    <tbody id="table_live">

                                    </tbody>

                                </table>
                               <div class="col-xs-12">

	<style>
	
	div.container {
	width: auto;
	}
	
	</style>					





                                <script>
                                
                               
                       
                                $(document).ready(function() {
									const input = document.querySelector('input');
									input.addEventListener("input", function() {
									 input.value = input.value.replace(/\D/g, "");
									 var s = input.value.replaceAll("/", "").match(/.{1,2}/g);
																												 
										 if (s != null) {
										 var len = s.length;
									  input.value = s.join("/");
										 if (len > 3) {
										  var l = input.value.lastIndexOf('/');
										  input.value = input.value.substring(0, l) + input.value.substring(l + 1);
																												       
											 }
																												     
												 }
																												 
											})
											
																							

										var date = input.value ;
                                	$('#myForm').submit(function (e) {
										
                                		 event.preventDefault();
										 alert( input.value) ;
                                		 var limitBanThang = $('#limitBanThang').val();
                                		
                                		 var date = String(input.value) ;
										 
                                		 var limitTranDauGhiBan = $('#limitTranDauGhiBan').val();
                                		 var limitBanDoiDau = $('#limitBanDoiDau').val();
                                		 var limitSoPhatGoc = $('#limitSoPhatGoc').val();
                                		
                                			$.ajax({
                                                url: "${APIurl}",
                                                type: "GET",
                                                data: {
                                                	
                                                    limitBanThang:limitBanThang ,
                                                    date: date,
                                                    limitTranDauGhiBan: limitTranDauGhiBan,
                                                    limitBanDoiDau :limitBanDoiDau ,
                                                    limitSoPhatGoc :limitSoPhatGoc
     
                                                },
                                                dataType: 'json',
                                                contentType: 'application/json',
                                                cache: false,

                                                success: function(data) {
                                                
                                             
                                                    $('#table_live').empty();
                                                  
                                                    for (var i = 0; i < data.length; i++) {
                                                      // alert(data[i].hashMapPhanTramGhiBan[data[i].teamDtos[0].id])
                                                     // alert(data[i]);
                                                       var dulieu1 = data[i].valueDtos[2] === undefined || data[i].valueDtos.length == 0 ? "Beer" : data[i].valueDtos[2].value;
                                                       var dulieu2 = data[i].valueDtos[0] === undefined || data[i].valueDtos.length == 0 ? "Beer" : data[i].valueDtos[0].odd ;
                                                       var dulieu3 = data[i].valueDtos[2] === undefined || data[i].valueDtos.length == 0 ? "Beer" : data[i].valueDtos[2].odd;
                                                       var dulieu4 = data[i].valueDtos[2] === undefined || data[i].valueDtos.length == 0 ? "Beer" : data[i].valueDtos[2].value;
                                                       var dulieu5 = data[i].valueDtos[3] === undefined || data[i].valueDtos.length == 0 ? "Beer" : data[i].valueDtos[3].value;
                                                      
                                                   
                                                        let
                                                            bodytable = " <tr id=list>";
                                                        bodytable = bodytable + "<td class=\"black-down\" bgcolor=\"#FF3333\" style=\"color: rgb(255, 255, 255);width: 68px;text-align: center;\" title=\"Ngoại Hạng Anh\">\r\n" +
                                                            "                    <a href=\"//football.bongdalu4.com/leagueinfo/36\" target=\"_blank\" style=\"color: rgb(255, 255, 255);width: 68px;\" \">ENG PR</a></td>\r\n" +
                                                            "            <td name=\" timeData \" data-t=\" 2023-10-28 14:00:00 \" data-tf=\" 4 \" class=\" time handpoint \" id=\" mt_2399147 \" width=\" 50 \" style=\" display:none; \" onclick=\" soccerInPage.detail(2399147,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English\r\n" +
                                                            "                        Premier League&quot;) \">21:00\r\n" +
                                                            "          </td>\r\n" +
                                                            "            <td class=\" id=\" \" width=\"3%\" onclick=\" \" title=\" Hiệp 2 \"><span id=\" got_2399147\r\n" +
                                                            "                        \">90+1<img src=\" /images/in.gif \" border=\" 0 \"></span><br>AT+\r\n" +
                                                            "                <font class=\"red\">10</font>\r\n" +
                                                            "            </td>\r\n" +

                                                            "            <td id=\" \" style=\" text-align:right;position: relative;width: 260px; \" onclick=\" soccerInPage.detail(2399147,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \"\r\n" +
                                                            "                '=\" \" class=\" \"><span id=\" horder_2399147 \"><span class=\" team-hg \">[3]</span></span><a id=\" yellow1_2399147 \"></a><a id=\" redcard1_2399147 \"></a> <a id=\"team1\"> " + data[i].teamDtos[0].name + "</a></td>\r\n" +
                                                            "                <td id=\""+data[i].id+"\" style=\" text-align: center; \"> <b>   -   </b></td>\r\n" +
                                                            "                    <td id=\" gt_2399147 \" style=\" text-align:left; position: relative; width: 260px; \" onclick=\" soccerInPage.detail(2399147,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \" '=\" \"><a id=\"team2\">" + data[i].teamDtos[1].name + "</a>\r\n" +
                                                            "                <a id=\" redcard2_2399147 \"></a><a id=\" yellow2_2399147 \"><span class=\" yellowcard \">3</span></a><span id=\" gorder_2399147 \"><span class=\" team-hg \">[20]</span></span>\r\n" +
                                                            "            </td>\r\n" +
                                                            "            <td><span id=\" cr_2399147 \" onclick=\" showSBCorner(67,event) \" class=\" conner_span \">" + data[i].hashMapPhanTramGhiBan[data[i].teamDtos[0].id] + "-" + data[i].hashMapPhanTramGhiBan[data[i].teamDtos[1].id] + "</span></td>\r\n" +
                                                            "            <td><span id=\" cr_2399147 \" onclick=\" showSBCorner(67,event) \" class=\" conner_span \">" + data[i].hashMapPhanTramBanThung[data[i].teamDtos[0].id] + "-" + data[i].hashMapPhanTramBanThung[data[i].teamDtos[1].id] + "</span></td>\r\n" +
                                                            "            <td><span id=\" cr_2399147 \" onclick=\" showSBCorner(67,event) \" class=\" conner_span \">" + data[i].hashMapPhanTramGhiGoc[data[i].teamDtos[0].id] + "-" + data[i].hashMapPhanTramGhiGoc[data[i].teamDtos[1].id] + "</span></td>\r\n" +

                                                            "            <td><span id=\" cr_2399147 \" onclick=\" showSBCorner(67,event) \" class=\" conner_span \">" + data[i].hashMapPhanTramBiPhatGoc[data[i].teamDtos[0].id] + "-" + data[i].hashMapPhanTramBiPhatGoc[data[i].teamDtos[1].id] + "</span></td>\r\n" +
                                                            //  "            <td><span id=\" cr_2399147 \" onclick=\" showSBCorner(67,event) \" class=\" conner_span \">5-0</span></td>\r\n" +
                                                            //  "            <td><span id=\" hht_2399147 \" style=\" display:block; \">1-0</span></td>\r\n" +
                                                            "            <td class=\" toolimg \"><span id=\" detail_icon_2399147 \" class=\" Detail-icon l0 \" onclick=\" soccerInPage.detail(2399147,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \"><i class=\" icon iconfont icon-font-lineup\r\n" +
                                                            "                        \"></i></span><span id=\" flashSpan_2399147 \"\r\n" +
                                                            "                    onclick=\" openFlash(2399147) \" class=\" matchdata-icon l0 \"><i class=\" icon iconfont icon-matchdata \"></i></span>\r\n" +
                                                            "                  </td>\r\n" +
                                                            "            <td class=\" oddstd \" onclick=\" oddsTdClickHandle(2399147,&quot;31&quot;,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \" onmouseenter=\" showOddsChange(67,event) \" onmouseleave=\" hideOddsDetail(); \">\r\n" +
                                                            "                <p class=\" odds1 \">"+dulieu1 + "</p>\r\n" +
                                                            "                <p class=\" odds3 \">" + dulieu1 +"</p>\r\n" +
                                                            "            </td>\r\n" +
                                                            "            <td class=\" oddstd \" onclick=\" oddsTdClickHandle(2399147,&quot;31&quot;,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \" onmouseenter=\" showOddsChange(67,event) \" onmouseleave=\" hideOddsDetail(); \">\r\n" +
                                                            "                <p class=\" odds1 \">"+ dulieu2 +"</p>\r\n" +
                                                            "                <p class=\" odds3 \"> " + dulieu3 +"</p>\r\n" +
                                                            "            </td>\r\n" +
                                                            "            <td class=\" oddstd \" onclick=\" oddsTdClickHandle(2399147,&quot;31&quot;,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \" onmouseenter=\" showOddsChange(67,event) \" onmouseleave=\" hideOddsDetail(); \">\r\n" +
                                                            "                <p class=\" odds1 \">" + dulieu4 +"</p>\r\n" +
                                                            "                <p class=\" odds3 \">"+ dulieu5  +"</p>\r\n" +
                                                            "            </td>";

                                                           
                                                           
                                                        bodytable = bodytable + "</tr>" ;
                                                        //alert(data[i].teamDtos[0].name)
                                                        $('#table_live').append(bodytable);
                                                  
                                                       
                                                    }
                                                    $('#list').on('click', 'td', function(){
                                                    	 var id = this.id ;
                                                    	 var id1 = new RegExp("[&\\?]" + "id" + "=");
                                                    	 
                                                    	
                                                    	 var href = "${phantich}" ;
                                                    	  var regex = new RegExp("[&\\?]" + "id" + "=");
                                                    	  if(regex.test(href))
                                                    	  {
                                                    	    regex = new RegExp("([&\\?])" + "id" + "=\\d+");
                                                    	    window.location.href = href.replace(regex, "$1"  + "id" + "=" + 123456);
                                                    	    alert(href)
                                                    	  }
                                                    	  else
                                                    	  {
                                                    	    if(href.indexOf("?") > -1)
                                                    	      window.location.href = href + "&" + "id" + "=" + id1 +"&limitBanThang" + "=" + 12 +"&date" + "=" + "2024-04-18" +"&limitTranDauGhiBan" + "=" + 12+"&limitBanDoiDau" + "=" + 3+"&limitSoPhatGoc" + "=" + 12;
                                                    	    else
                                                    	      window.location.href = href + "?" + "id" + "=" + id +"&limitBanThang" + "=" + 12 +"&date" + "=" +"2024-04-18"+"&limitTranDauGhiBan" + "=" + 12+"&limitBanDoiDau" + "=" + 3+"&limitSoPhatGoc" + "=" + 12;
                                                    	  }
                                                   
                                                    });
                                                    
                               
                                                    //$('#team1').html(data[0].teamDtos[0].name);
                                                    //$('#team2').html(data[0].teamDtos[1].name);

                                                    document.getElementById('team1').html("hoang van an");
                                                    //document.getElementById("title").innerText
                                                    //alert (JSON.stringify(data[0].teamDtos[0].name))
                                                    //  $('#team1').html("di nhfafasf");
                                                    //	document.getElementById('p1').value("abccbvbvb");
                                                    
                                                   
                                                },
                                                error: function(e) {
                                                    alert("lo roi");
                                                }
                                            });
                                	   });
                                	
                                        

                                        
                                    });
                                
                                
                               
                                </script>





                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <!-- /.main-content -->
        </body>

        </html>