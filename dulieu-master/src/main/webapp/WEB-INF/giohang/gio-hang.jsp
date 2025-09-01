<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<link
	href="//maxcdn.bootstrapcdn.com/bootstrap/3.3.0/css/bootstrap.min.css"
	rel="stylesheet" id="bootstrap-css" />
<script
	src="//maxcdn.bootstrapcdn.com/bo
otstrap/3.3.0/js/bootstrap.min.js"></script>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<script src="//code.jquery.com/jquery-1.11.1.min.js"></script>
<c:url var="APIurl" value="/api/conceded" />
Include the above in your HEAD tag ---------->


<button id="gettime">Get Time</button>
<table id="" width="100%" align="center" cellspacing="0" border="0"
	cellpadding="0" style="width: -webkit-fill-available; height: 30px;">

	<tbody id="table_live">



	</tbody>







</table>


<script>
            $(document).ready(function() {
          
                    $.ajax({
                        url: "${APIurl}",
                        data: {
                            banThungLuoi: 4
                        },
                        dataType: 'json',
                        cache: false,

                        success: function(data) {
                        	
                        	$('#table_live').empty();
                        	for (var i = 0; i < data.length; i++) {		
                				let 
                				bodytable = " <tr>";
                				bodytable = bodytable + "<td class=\"black-down\" bgcolor=\"#FF3333\" style=\"color: rgb(255, 255, 255);width: 68px;text-align: center;\" title=\"Ngoại Hạng Anh\">\r\n"
                		   		+ "                    <a href=\"//football.bongdalu4.com/leagueinfo/36\" target=\"_blank\" style=\"color: rgb(255, 255, 255);width: 68px;\" \">ENG PR</a></td>\r\n"
                		   		+ "            <td name=\" timeData \" data-t=\" 2023-10-28 14:00:00 \" data-tf=\" 4 \" class=\" time handpoint \" id=\" mt_2399147 \" width=\" 50 \" style=\" display:none; \" onclick=\" soccerInPage.detail(2399147,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English\r\n"
                		   		+ "                        Premier League&quot;) \">21:00\r\n"
                		   		+ "          </td>\r\n"
                		   		+ "            <td class=\" status handpoint \" id=\" time_2399147 \" width=\" 50 \" onclick=\" soccerInPage.detail(2399147,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \" title=\" Hiệp 2 \"><span id=\" got_2399147\r\n"
                		   		+ "                        \">90+1<img src=\" /images/in.gif \" border=\" 0 \"></span><br>AT+\r\n"
                		   		+ "                <font class=\"red\">10</font>\r\n"
                		   		+ "            </td>\r\n"
                		   		+ "            <td id=\" tvLink_2399147 \" class=\" tvLinkBtn \" width=\" 30 \"><img style=\" cursor:Pointer; \" src=\" /images/Vn/tv.png \" onclick=\" OpenTvLink(2399147) \"></td>\r\n"
                		   		+ "            <td id=\" ht_2399147 \" style=\" text-align:right;position: relative;width: 260px; \" onclick=\" soccerInPage.detail(2399147,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \"\r\n"
                		   		+ "                '=\" \" class=\" \"><span id=\" horder_2399147 \"><span class=\" team-hg \">[3]</span></span><a id=\" yellow1_2399147 \"></a><a id=\" redcard1_2399147 \"></a> <a id=\"team1\"> " + data[i].teamDtos[0].name + "</a></td>\r\n"
                		   		+ "                <td onclick=\" soccerInPage.detail(2399147,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \" class=\" blue handpoint \" onmouseover=\" showdetail(67,event,this) \" onmouseout=\" MM_showHideLayers(\r\n"
                		   		+ "                        'winScore ' , ' ' , 'hide ' ) \" style=\" text-align: center; \"><b>4 - 0</b></td>\r\n"
                		   		+ "                    <td id=\" gt_2399147 \" style=\" text-align:left; position: relative; width: 260px; \" onclick=\" soccerInPage.detail(2399147,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \" '=\" \"><a id=\"team2\">" +data[i].teamDtos[1].name+ "</a>\r\n"
                		   		+ "                <a id=\" redcard2_2399147 \"></a><a id=\" yellow2_2399147 \"><span class=\" yellowcard \">3</span></a><span id=\" gorder_2399147 \"><span class=\" team-hg \">[20]</span></span>\r\n"
                		   		+ "            </td>\r\n"
                		   		+ "            <td><span id=\" cr_2399147 \" onclick=\" showSBCorner(67,event) \" class=\" conner_span \">5-0</span></td>\r\n"
                		   		+ "            <td><span id=\" hht_2399147 \" style=\" display:block; \">1-0</span></td>\r\n"
                		   		+ "            <td class=\" toolimg \"><span id=\" detail_icon_2399147 \" class=\" Detail-icon l0 \" onclick=\" soccerInPage.detail(2399147,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \"><i class=\" icon iconfont icon-font-lineup\r\n"
                		   		+ "                        \"></i></span><span id=\" flashSpan_2399147 \"\r\n"
                		   		+ "                    onclick=\" openFlash(2399147) \" class=\" matchdata-icon l0 \"><i class=\" icon iconfont icon-matchdata \"></i></span>\r\n"
                		   		+ "                  </td>\r\n"
                		   		+ "            <td class=\" oddstd \" onclick=\" oddsTdClickHandle(2399147,&quot;31&quot;,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \" onmouseenter=\" showOddsChange(67,event) \" onmouseleave=\" hideOddsDetail(); \">\r\n"
                		   		+ "                <p class=\" odds1 \">-0.68</p>\r\n"
                		   		+ "                <p class=\" odds3 \">-0.41</p>\r\n"
                		   		+ "            </td>\r\n"
                		   		+ "            <td class=\" oddstd \" onclick=\" oddsTdClickHandle(2399147,&quot;31&quot;,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \" onmouseenter=\" showOddsChange(67,event) \" onmouseleave=\" hideOddsDetail(); \">\r\n"
                		   		+ "                <p class=\" odds1 \">0/0.5</p>\r\n"
                		   		+ "                <p class=\" odds3 \">4.5</p>\r\n"
                		   		+ "            </td>\r\n"
                		   		+ "            <td class=\" oddstd \" onclick=\" oddsTdClickHandle(2399147,&quot;31&quot;,&quot;Arsenal&quot;,&quot;Sheffield United&quot;,&quot;English Premier League&quot;) \" onmouseenter=\" showOddsChange(67,event) \" onmouseleave=\" hideOddsDetail(); \">\r\n"
                		   		+ "                <p class=\" odds1 \">0.60</p>\r\n"
                		   		+ "                <p class=\" odds3 \">0.33</p>\r\n"
                		   		+ "            </td>";
                				bodytable = bodytable + "</tr>";
                				alert(data[i].teamDtos[0].name)
                				 $('#table_live').append(bodytable);
                        	
                			}
                        	
                        	
                        	//$('#team1').html(data[0].teamDtos[0].name);
                        	//$('#team2').html(data[0].teamDtos[1].name);
                        	
                        	 document.getElementById('team1').html("hoang van an") ;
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
        </script>



