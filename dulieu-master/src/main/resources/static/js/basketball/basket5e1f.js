
var KEY_FILTER_TYPE = "NBA_FILTER_TYPE";
var FavMatchKey = "MyNBA_MatchID";
var myGamesID = "_";
var hidden_LeagueId = "_";
var SelMenuCacheKey = "SelectMenu" + (isResult ? "R" : "");
var selectMenu = sessionStorage.getItem(SelMenuCacheKey);
var leaguesMap = new HashMap()

function showDateData(time) {
    window.location.href = "?date=" + time;
}
function shownbarank(kind) {
    for (var i = 1; i < 3; i++) {
        document.getElementById("nba_" + i).style.display = "none";
        document.getElementById("li_nba" + i).className = "";
    }
    document.getElementById("nba_" + kind).style.display = "block";
    document.getElementById("li_nba" + kind).className = "nks";
}

function showStanding() {
    var oxmlStandings = zXmlHttp.createRequest();
    oxmlStandings.open("get", "/ajax.aspx?type=12&" + Date.parse(new Date()), false);
    oxmlStandings.send(null);
    var strReturn = oxmlStandings.responseText;
    if (strReturn == null || strReturn == "" || typeof (strReturn) == undefined) return;
    var streast = strReturn.split('#')[0];
    var east = streast.split('|');
    var strweat = strReturn.split('#')[1];
    var wast = strweat.split('|');
    var sthmtl = new Array();

    sthmtl.push("<table id=\"nba_1\" class=\"listtab\" border=\"0\" cellspacing=\"0\" width=\"100%\" >");
    sthmtl.push("<tbody>");
    sthmtl.push("<tr class=\"stsw\">");
    sthmtl.push("<td width=\"20\" >&nbsp;</td>");
    sthmtl.push("<td style=\"TEXT-aliGN:left\"  width=\"85\">" + _locModel.T.T_Teams+"</td>");
    sthmtl.push("<td width=\"20\">" + _locModel.T.T_S_W + "</td>");
    sthmtl.push("<td width=\"20\">" + _locModel.T.T_S_L + "</td>");
    //    sthmtl.push ("<td bgcolor=\"#D9E2EE\" width=\"20\">GB</td>");
    sthmtl.push("</tr>");
    for (var i = 0; i < east.length - 1; i++) {
        var east_sub = east[i].split(',');
        sthmtl.push("<tr style=\"HEIGHT: 20px\"  " + ((i + 1) % 2 == 0 ? "class=\"litab2\"" : "") + " >");
        sthmtl.push("<td valign=\"top\" style=\"TEXT-aliGN: center\">" + (i + 1) + "</td>");
        sthmtl.push("<td style=\"TEXT-aliGN: left\" valign=\"center\"><a href=\"" + _basketballWebDomain + "Team/Summary/" + east_sub[0] + "\" target=\"_blank\">" + east_sub[1] + "</a></td>");
        sthmtl.push("<td>" + east_sub[2] + "</td>");
        sthmtl.push("<td>" + east_sub[3] + "</td>");
        //       sthmtl.push ("<td>"+east_sub[4]+"</td>");
        sthmtl.push("</tr>");
    }
    sthmtl.push("</tbody>");
    sthmtl.push("</table>");

    sthmtl.push("<table id=\"nba_2\" class=\"listtab\" border=\"0\" cellspacing=\"0\" width=\"100%\" style=\"display:none;\">");
    sthmtl.push("<tbody>");
    sthmtl.push("<tr class=\"stsw\">");
    sthmtl.push("<td width=\"20\" >&nbsp;</td>");
    sthmtl.push("<td style=\"TEXT-aliGN: left\" width=\"85\">" + _locModel.T.T_Teams +"</td>");
    sthmtl.push("<td width=\"20\">" + _locModel.T.T_S_W +"</td>");
    sthmtl.push("<td width=\"20\">" + _locModel.T.T_S_L +"</td>");
    //    sthmtl.push ("<td bgcolor=\"#D9E2EE\" width=\"20\">GB</td>");
    sthmtl.push("</tr>");
    for (var i = 0; i < wast.length - 1; i++) {
        var east_sub = wast[i].split(',');
        sthmtl.push("<tr style=\"HEIGHT: 20px\"  " + ((i + 1) % 2 == 0 ? "class=\"litab2\"" : "") + " >");
        sthmtl.push("<td valign=\"top\" style=\"TEXT-aliGN: center\">" + (i + 1) + "</td>");
        sthmtl.push("<td style=\"TEXT-aliGN: left\" valign=\"center\"><a href=\"" + _basketballWebDomain + "Team/Summary/" + east_sub[0] + "\" target=\"_blank\">" + east_sub[1] + "</a></td>");
        sthmtl.push("<td>" + east_sub[2] + "</td>");
        sthmtl.push("<td>" + east_sub[3] + "</td>");
        //       sthmtl.push ("<td>"+east_sub[4]+"</td>");
        sthmtl.push("</tr>");
    }
    sthmtl.push("</tbody>");
    sthmtl.push("</table>");
    if (document.getElementById("div_standings"))document.getElementById("div_standings").innerHTML = sthmtl.join("");
}

showStanding();

var _remainMatches = new Array();

function GetRemainMatches() {
    var rms = getCookie("nba_remain");
    if (rms) {
        _remainMatches = unescape(rms).split("_");
    }
}
GetRemainMatches();



var oXmlHttp = zXmlHttp.createRequest();
var oddsHttp = zXmlHttp.createRequest();

var i, j, xml1_xml, odds_xml, ch_odds_xml, sclass, _leaguesIds;
var kk, matchcount, matchdata, sclasscount;
var output, m_language;
var soundCheck = false;

var flash_Goal = "<object clsid:D27CDB6E-AE6D-11cf-96B8-444553540000' codebase='http://download.macromedia.com/pub/shockwave/cabs/flash/swflash.cab#version=6,0,0,0' width='1' height='1' id='image1'><param name='movie' value='/nba/sound.swf'><param name='quality' value='high'><param name='wmode' value='transparent'><param name='menu' value='false'></object>"
var html;
var companyid = getCookie("nowgoal_SelBaskCompany");
if (companyid == null || companyid == "" || (typeof (isResult) != "undefined" && isResult)) companyid = 31;

//var state = new Array(56);
//state[0] = "Postp.";
//state[1] = "Cancel";
//state[2] = "<font color=blue>Pause</font>";
//state[3] = "<font color=blue>Undecided</font>";
//state[4] = "<strong><font color=#FF0000>Finished</font></strong>";
//state[5] = "";
//state[6] = "1st Qtr";
//state[7] = "2nd Qtr";
//state[8] = "3rd Qtr";
//state[9] = "4th Qtr";
//state[10] = "1OT";
//state[11] = "2OT";
//state[12] = "3OT";
//state[15] = "1st Qtr";
//state[16] = "2nd Qtr";
//state[17] = "2nd Qtr";
//state[55] = "Half Time";

var _showRank = true;
//if (getCookie("nbaRank") == "1")
//{
//    _showRank = true;
//    document.getElementById("rankCheck").checked = true;
//}

/*
'0 ID 
'1 name_en
'2 sclassType
'3 color
'4 matchtime
'5 matchstate
'6 remaintime 
'7 hometeamID
'8 hometeam  , hometeam_F  , +hometeam_E
'9 guestteamID
'10 guestteam , guestteam_F  , +guestteam_E
'11 homescore
'12 guestscore
'13 homeone
'14 guestone
'15 hometwo
'16 guesttwo
'17 homethree
'18 guestthree
'19 homefour
'20 guestfour
'21 addtime
'22 HomeAddtime1
'23 GuestAddTime1
'24 HomeAddtime2
'25 GuestAddTime2
'26 HomeAddtime3
'27 GuestAddTime3
'28 addTechnic
'29 explain
*/
var searchArray = new Array();
var _rmCheckCount = 0;
function makeTable(i, leaindex) {
    matchstate = parseInt(matchdata[i][5]);
    var txtstate = 0;
    html.push("<table width=100% border=0 align=center cellpadding=0 cellspacing=0 id='table_" + matchdata[i][0] + "' index=" + i + "  leaIndex='" + leaindex + "' class='bftab'>");

    if (orderKind == 1) {
        var t2 = toLocalTime(matchdata[i][4]);
        var leagueDate = formatNbaDate(t2);
        var sclassLink = "javascript:void(0);"
        var sclassStyle = " style='cursor: default;text-decoration: none;' ";
        if (matchdata[i][31] != "") {
            sclassLink = "OpenBkSclass(" + matchdata[i][31] + ")";
            sclassStyle = "";
        }
        html.push("<tr class='Leaguestitle'><td colspan='" + (15 + parseInt(matchdata[i][21])) + "'><span class='l10'><b><a href='javascript:void(0);' onclick='" + sclassLink + "' " + sclassStyle + ">" + matchdata[i][33] + "</a></b> </span>");
        html.push("</td></tr>");
    }
    var ot = convertTime(matchdata[i][4]);
    html.push("<tr class='scoretitle'><td colspan=2  style='text-align:left;padding-left:7px'><span name='timeData' data-t='" + ot +"' data-tf='6'>" + showDate(matchdata[i][4]) + "</span>   ");
    if (matchdata[i][2] == "2" && (matchstate == 1 || matchstate == 3)) //only section 2
    {
        html.push("<span id=zt_" + matchdata[i][0] + " class='blue'>" + GetBasketState(matchstate, 2) + "</span>");
        txtstate = matchstate + 14;
    }
    else {
        html.push("<span id=zt_" + matchdata[i][0] + " class='blue'>" + GetBasketState(matchstate) + "</span>");
        txtstate = matchstate + 5;
    }

    html.push("  <span id=jy_" + matchdata[i][0] + " class='blue'>" + matchdata[i][6] + "</span>");
    if (typeof (showLiveTv) != "undefined" && showLiveTv && haveTvLink(matchdata[i][0]) && matchstate > -1)
        html.push("&nbsp;<span id='tvLink_" + matchdata[i][0] + "' style='float: right;padding-top: 4px;' onclick=OpenTvLink(" + matchdata[i][0] + ")><img style='cursor:Pointer;' src='/images/tv.png' /></span>");
    html.push("</td>");

    var hScore = matchdata[i][11];
    var gScore = matchdata[i][12];
    var winFlag = null;
    if (matchstate == -1) {
        score_class = "red";
        winFlag = parseInt(hScore) > parseInt(gScore) ? 1 : 2;
    }
    else {
        score_class = "blue";
    }
    if (matchdata[i][21] == "") matchdata[i][21] = 0;
    else matchdata[i][21] = parseInt(matchdata[i][21]);
    if (matchdata[i][2] == "4")
        html.push("<td width='" + (22 / (matchdata[i][21] + 4)).toFixed(1) + "%'>1</td><td width='" + (22 / (matchdata[i][21] + 4)).toFixed(1) + "%'>2</td><td width='" + (22 / (matchdata[i][21] + 4)).toFixed(1) + "%'>3</td><td width='" + (22 / (matchdata[i][21] + 4)).toFixed(1) + "%'>4</td>");
    else
        html.push("<td width='" + (22 / (matchdata[i][21] + 2)).toFixed(1) + "%'>Part 1</td><td width='" + (22 / (matchdata[i][21] + 2)).toFixed(1) + "%'>Part 2</td>");
    for (j = 1; j <= matchdata[i][21]; j++)
        html.push("<td width='" + (22 / (matchdata[i][21] + 4)).toFixed(1) + "%'>OT</td>");
    html.push("<td width='6%' class='r-line'>" + _locModel.T.T_S_T + "</td><td width='5%' class='r-line'>" + _locModel.T.T_HT + "</td><td width='5%' title='Average of 1x2 odds' >" + _locModel.T.T_1x2 + "</td><td width='12%'>" + _locModel.T.T_S_OU + "</td><td width='9%' class='r-line'>" + _locModel.T.T_S_HDP + "</td><td width='8%'>" + _locModel.T.T_Data + "</td></tr>");

    html.push("<tr class=b1 ID=tr2_" + matchdata[i][0] + ">");

    //var isRmChecked = (_remainMatches.indexOf(matchdata[i][0]) != -1);
    //if (isRmChecked) _rmCheckCount++;
    //html.push("<td rowspan=2 width='2%'><input onclick='rmCheck(this.checked)' " + (isRmChecked?"checked":"") + " type=\"checkbox\" name=\"cblist_" + matchdata[i][0] + "\" id=\"cblist_" + matchdata[i][0] + "\" value=\"" + matchdata[i][0] + "\" style='cursor:pointer;' /><img src='/images/lclose.gif' width='7' height='7' onclick='hidematch(" + i + ");' style='cursor:pointer;display:none;' /></td>");

    html.push("<td rowspan='2' width='3%'><div class='add-div'><span class='add-info'><img id='mygame_" + matchdata[i][0] + "' src='/images/star_off.png' onclick='MyMatch(" + i + ");' style='cursor:pointer;'/></span><span class='add-info2 l0'><img id='delgame_" + matchdata[i][0] + "'  src='/images/star_on.png' onclick='MyremoveMatch(" + i + ");' style='cursor:pointer;display:none;'/></span></div></td>");

    var rankStyle = _showRank ? "" : " style='display:none;' ";

    var rank = matchdata[i][8].match(/\[[\s\S]*\]/);
    var tName = matchdata[i][8];
    if (rank != null) {
        tName = matchdata[i][8].replace(rank, "");
    }
    else rank = "";

    html.push("<td style='text-align:left;padding-left:5px' ><a href='javascript:' onclick='Team(" + matchdata[i][7] + ")'><span " + (winFlag == 1 ? "style='font-weight:bold'" : "") + " >" + tName + "</span><span id='r_" + matchdata[i][0] + "' " + rankStyle + " >" + rank + "</span></a></td>");

    html.push("<td id=hs1_" + matchdata[i][0] + ">" + matchdata[i][13] + "</td>");
    if (matchdata[i][2] == "4") html.push("<td id=hs2_" + matchdata[i][0] + ">" + matchdata[i][15] + "</td>");
    html.push("<td id=hs3_" + matchdata[i][0] + ">" + matchdata[i][17] + "</td>");
    if (matchdata[i][2] == "4") html.push("<td id=hs4_" + matchdata[i][0] + ">" + matchdata[i][19] + "</td>");
    for (j = 1; j <= matchdata[i][21]; j++)
        html.push("<td id=hadd" + j + "_" + matchdata[i][0] + ">" + matchdata[i][20 + j * 2] + "</td>");

    //hf
    if (matchstate != 0) {
        if (matchdata[i][15] != "") homehalfscore = parseInt(matchdata[i][13]) + parseInt(matchdata[i][15]); else homehalfscore = parseInt(matchdata[i][13]);
        if (matchdata[i][16] != "") guesthalfscore = parseInt(matchdata[i][14]) + parseInt(matchdata[i][16]); else guesthalfscore = parseInt(matchdata[i][14]);
    }
    homehalfscore2 = 0;
    guesthalfscore2 = 0;
    if (matchstate >= 3 && matchstate < 10 || matchstate == -1) {
        if (matchdata[i][19] != "") homehalfscore2 = parseInt(matchdata[i][17]) + parseInt(matchdata[i][19]); else homehalfscore2 = parseInt(matchdata[i][17]);
        if (matchdata[i][20] != "") guesthalfscore2 = parseInt(matchdata[i][18]) + parseInt(matchdata[i][20]); else guesthalfscore2 = parseInt(matchdata[i][18]);
    }

    if (matchstate != 0 && matchstate != -5 && matchstate != -4)
        html.push("<td class='r-line bf " + score_class + "' id=hzf_" + matchdata[i][0] + " >" + matchdata[i][11] + "</td>");
    else
        html.push("<td class='r-line bf " + score_class + "' id=hzf_" + matchdata[i][0] + " > </td>");

    if (matchstate > 2 || matchstate == -1) {
        html.push("<td class='r-line'><font id=hbc_" + matchdata[i][0] + ">" + homehalfscore.toString().replace("NaN", "") + "</font></td>");
    }
    else
        html.push("<td class='r-line'><font id=hbc_" + matchdata[i][0] + "></font></td>");

    //if (matchstate >= 3 && matchstate < 10 || matchstate == -1) {
    //    html.push("<font id=hbc2_" + matchdata[i][0] + ">" + homehalfscore2.toString().replace("NaN", "") + "</font></td>");
    //}
    //else
    //    html.push("<font id=hbc2_" + matchdata[i][0] + "></font></td>");

    //if (matchstate != 0 && homehalfscore + guesthalfscore > 0) {
    //    html.push("<td id=bfc_" + matchdata[i][0] + ">H:" + (homehalfscore - guesthalfscore) + "</td><td id=bzf_" + matchdata[i][0] + " class='r-line'>H:" + (homehalfscore + guesthalfscore) + "</td>");
    //}
    //else {
    //    html.push("<td id=bfc_" + matchdata[i][0] + "></td><td id=bzf_" + matchdata[i][0] + " class='r-line'></td>");
    //}

    var hw = matchdata[i][35] ? matchdata[i][35].toString().split(',')[0] : "";
    var ohw = hw;
    if (hw) hw = oTool.changePL(_oddsType, hw, true);
    html.push("<td id='hw_" + matchdata[i][0] + "' class='odds2 otOdds'><span name='oddsData' data-o='" + ohw + "' data-e='1'>" + hw + "</span></td>");
    html.push("<td aLoc='" + i + "' onmouseover='showOddsDetail(this,event)' onmouseout='hiddenSbDetail()' id='ht_" + matchdata[i][0] + "'  class='ouOdds'>" + (matchdata[i][43] != "" ? "T " : "") + "<span class=odds1>" + Goal2CnOU(matchdata[i][43]) + "</span> <span class=odds2>" + matchdata[i][44] + "</span></td>");
    html.push("<td aLoc='" + i + "' onmouseover='showOddsDetail(this,event)' onmouseout='hiddenSbDetail()' id='hl_" + matchdata[i][0] + "'  class='handOdds r-line'>" + (parseFloat(matchdata[i][40]) >= 0 ? ("<span class=odds2>" + matchdata[i][40] + " </span>") : "") + "<span class=odds1>" + matchdata[i][41] + " </span></td>");
    html.push("<td rowspan=2 >");
    html.push("<div style=''><a href='"+_dataWebDomain +"nbaanalysis/" + matchdata[i][0] + ".html' target=_blank class='analyze-icon r0'></a>");
    html.push("<a href='" + _dataWebDomain+"oddscompbasket/" + matchdata[i][0] + ".html' target=_blank class='odds-icon1x2 r0'></a>");
    html.push("<a id='statisBtn_" + matchdata[i][0] + "' " + (matchdata[i][29] == "" ? "style='display:none;' " : "") + "  href='" + _basketballWebDomain + "Statistics/" + matchdata[i][0] + "' target=_blank class='Detail-basketball-icon r0'></a>");
    html.push("</div></td></tr>");

    //---------------------------------------------

    html.push("<tr align=center class=b1 ID=tr1_" + matchdata[i][0] + ">");

    rank = matchdata[i][10].match(/\[[\s\S]*\]/);
    tName = matchdata[i][10];
    if (rank != null) {
        tName = matchdata[i][10].replace(rank, "");
    }
    else rank = "";

    html.push("<td style='text-align:left;padding-left:5px'><a href='javascript:' onclick='Team(" + matchdata[i][9] + ")'><span " + (winFlag == 2 ? "style='font-weight:bold'" : "") + " >" + tName + "</span><span id='r2_" + matchdata[i][0] + "' " + rankStyle + ">" + rank + "</span></a></td>");

    html.push("<td id=gs1_" + matchdata[i][0] + ">" + matchdata[i][14] + "</td>");
    if (matchdata[i][2] == "4") html.push("<td id=gs2_" + matchdata[i][0] + ">" + matchdata[i][16] + "</td>");
    html.push("<td id=gs3_" + matchdata[i][0] + ">" + matchdata[i][18] + "</td>");
    if (matchdata[i][2] == "4") html.push("<td id=gs4_" + matchdata[i][0] + ">" + matchdata[i][20] + "</td>");
    for (j = 1; j <= matchdata[i][21]; j++)
        html.push("<td id=gadd" + j + "_" + matchdata[i][0] + ">" + matchdata[i][21 + j * 2] + "</td>");

    //ft			
    if (matchstate != 0 && matchstate != -5 && matchstate != -4) {
        html.push("<td class='r-line bf " + score_class + "'  id=gzf_" + matchdata[i][0] + ">" + matchdata[i][12] + "</td>");
    }
    else
        html.push("<td class='r-line bf " + score_class + "'  id=gzf_" + matchdata[i][0] + "> </td>");

    //ht
    if (matchstate > 2 || matchstate == -1) {
        html.push("<td class='r-line'><font id=gbc_" + matchdata[i][0] + ">" + guesthalfscore.toString().replace("NaN", "") + "</font></td>");
    }
    else
        html.push("<td class='r-line'><font id=gbc_" + matchdata[i][0] + "></font></td>");

    //if ((matchstate >= 3 && matchstate < 10) || matchstate == -1) {
    //    html.push("<font id=gbc2_" + matchdata[i][0] + ">" + guesthalfscore2.toString().replace("NaN", "") + "</font></td>");
    //}
    //else
    //    html.push("<font id=gbc2_" + matchdata[i][0] + "></font></td>");


    //if ((matchstate == -1 || matchstate > 2 && matchstate != 50) && (parseInt(matchdata[i][11]) + parseInt(matchdata[i][12])) > 0) {
    //    html.push("<td id=qfc_" + matchdata[i][0] + ">F:" + (parseInt(matchdata[i][11]) - parseInt(matchdata[i][12])) + "</td><td id=qzf_" + matchdata[i][0] + " class='r-line'>F:" + (parseInt(matchdata[i][11]) + parseInt(matchdata[i][12])) + "</td>");
    //}
    //else
    //    html.push("<td id=qfc_" + matchdata[i][0] + "></td><td id=qzf_" + matchdata[i][0] + " class='r-line'></td>");

    var gw = matchdata[i][35] ? matchdata[i][35].toString().split(',')[1] : "";
    var ogw = gw;
    if (gw) gw = oTool.changePL(_oddsType, gw, true);
    html.push("<td id='gw_" + matchdata[i][0] + "' class='odds2 otOdds'><span name='oddsData' data-o='" + ogw + "' data-e='1'>" + gw + "</span></td>");
    html.push("<td aLoc='" + i + "' onmouseover='showOddsDetail(this,event)' onmouseout='hiddenSbDetail()' id='gt_" + matchdata[i][0] + "'  class='ouOdds'>" + (matchdata[i][43] != "" ? "X " : "") + "<span class=odds1>" + Goal2CnOU(matchdata[i][43]) + "</span> <span class=odds2>" + matchdata[i][45] + "</span></td>");
    html.push("<td aLoc='" + i + "' onmouseover='showOddsDetail(this,event)' onmouseout='hiddenSbDetail()' id='gl_" + matchdata[i][0] + "'  class='handOdds r-line'>" + (parseFloat(matchdata[i][40]) < 0 ? ("<span class=odds1>" + Math.abs(parseFloat(matchdata[i][40])) + " </span>") : "") + "<span class=odds2>" + matchdata[i][42] + " </span></td>");

    html.push("</tr>");

    //explain
    if (matchdata[i][29] != "" && document.getElementById("statisBtn_" + matchdata[i][0])) document.getElementById("statisBtn_" + matchdata[i][0]).style.display = "";
    //html.push("<tr height=20 " + (matchdata[i][29] == "" ? " style='display:none;'" : "") + "><td colspan='" + (15 + parseInt(matchdata[i][21])) + "' class=b1><table BORDER=0 CELLPADDING=0 CELLSPACING=0 width='99%'><tr><td style='text-align:left;color:#000088;padding-left:10px;' width=60% id=sm_" + matchdata[i][0] + ">" + (matchdata[i][29] == "" ? "" : ("<a href='"+_basketballWebDomain+"Statistics/" + matchdata[i][0] + "/#showTxt' target='_blank' style='color:blue;'>" + (txtstate == 4 ? "Play-By-Play" : matchdata[i][29]) + "</a>")) + "</td>");
    //html.push("<td width=34% id=sm2_" + matchdata[i][0] + ">" + (matchdata[i][34] == "" ? "" : " " + matchdata[i][34]) + "</td>");
    //if (matchdata[i][28] == "True")
    //    html.push("<td width=6% id=js_" + matchdata[i][0] + "><a href='"+_basketballWebDomain+"Statistics/" + matchdata[i][0] + "' target=_blank>[Boxscore]</a></td></tr></table></td></tr>");
    //else
    //    html.push("<td width=6% id=js_" + matchdata[i][0] + "></td></tr></table></td></tr>");

    html.push("</table>");

    searchArray[i] = "<a href='" + _dataWebDomain + "oddscompbasket/" + matchdata[i][0] + ".html' target='_blank' ><font class='blue'>" + GetBasketState(txtstate) + "</font>  " + matchdata[i][8] + "  <font class='blue'>" + matchdata[i][11] + " - " + matchdata[i][12] + "</font>  " + matchdata[i][10] + "</a>";
}

function rmCheck(checked) {
    //if (checked)
    //    _rmCheckCount++;
    //else 
    //    _rmCheckCount--;
    //document.getElementById("remainCount").innerHTML = _rmCheckCount;

    remainMatch(true);
}

function getXmlData(scoreFile) {
    try {
        if (scoreFile.indexOf("?") > 0)
            oXmlHttp.open("get", scoreFile + "&t=" + Date.parse(new Date()), false);
        else
            oXmlHttp.open("get", scoreFile + "?t=" + Date.parse(new Date()), false);
        oXmlHttp.send(null);
        return oXmlHttp.responseXML.documentElement.childNodes[0];
    }
    catch (e) { }
}
function getCompanyOdds(id) {
    writeCookie("nowgoal_SelBaskCompany", id);
    companyid = id;
    getoddsxml();
    // loadScore();
}

var isdone = 0;
function orderbyDD(kind) {
    isdone = 1;
    orderKind = kind;
    onOrderKindChanged();
    writeCookie("nbaOrder", orderKind);

    loadScore();
    getoddsxml();

    //如果已经处在NBA过滤或者收藏过滤，读数排序后再重新过滤一次
    if ($('#li_FilterHot').hasClass("on")) FilterNBA();
    else if ($('#li_MyGame').hasClass("on")) OpenMyGame();
}

function onOrderKindChanged() {
    if (orderKind == 0) {
        document.getElementById("li_time").style.display = "";
        document.getElementById("li_league").style.display = "none";
    } else {
        document.getElementById("li_time").style.display = "none";
        document.getElementById("li_league").style.display = "";
    }
    //var elemLea = document.getElementById("li_league");
    //var elemTime = document.getElementById("li_time");
    //if (orderKind == 0) {
    //    if (elemLea) elemLea.style.display = "none";
    //    if (elemTime) elemTime.style.display = "";
    //} else {
    //    if (elemLea) elemLea.style.display = "";
    //    if (elemTime) elemTime.style.display = "none";
    //}

    //elem = document.getElementById("orderby_" + orderKind);
    //if(elem)elem.style.color = "red";
    if (document.getElementById("hiddencount") != null)
        document.getElementById("hiddencount").innerHTML = "0";
}

function loadScore() {
    if (typeof (showLiveTv) != "undefined" && showLiveTv)
    //获取直接链接
    try {
        InitTvLink();
    } catch (e) { }
    var homehalfscore, guesthalfscore, homehalfscore2, guesthalfscore2, leagueIndex = 0, curLeagueIndex = 0, league = "";
    var line = 0, ad = 1;
    xml1_xml = "";
    html = new Array();
    if ($("#selectCompany")) {
        $("#selectCompany").val(companyid);
    }
    if (ScoreFile.indexOf("?") > 0)
        oXmlHttp.open("get", ScoreFile + "&kind=" + orderKind + "&t=" + Date.parse(new Date()), false);
    else {
        if (isResult) {
            if (orderKind == 1) {
                ScoreFile = "/gf/NBA/finish/bf_us.xml"
            }
            else {
                ScoreFile = "/gf/NBA/finish/bf_us2.xml"
            }
        } else {
            if (orderKind == 1) {
                ScoreFile = "/gf/NBA/us2.xml"
            }
            else {
                ScoreFile = "/gf/NBA/us.xml"
            }
        }

        oXmlHttp.open("get", ScoreFile + "?t=" + Date.parse(new Date()), false);

    }

    oXmlHttp.send(null);
    var root = oXmlHttp.responseXML.documentElement.childNodes[0];
    matchcount = root.childNodes.length;
    matchdata = new Array(matchcount);

    var root2;
    var goalCount = 0;
    _rmCheckCount = 0;

    var leaguesList = new Array();
    var leaguesSimple = "";
    var leaguesIds = ",";
    var leaguesName = new Array();
    leaguesMap.clear();
    var hasNba = false;
    for (i = 0; i < matchcount; i++) {
        if (document.all && getIENumber() < 10)
            matchdata[i] = root.childNodes[i].childNodes[0].text.split("^");
        else
            matchdata[i] = root.childNodes[i].childNodes[0].textContent.split("^");

        for (j = 0; j < goalCount; j++) {
            var goalData;
            if (document.all && parseInt(ieNum) < 10)
                goalData = root2.childNodes[j].childNodes[0].text.split(",");
            else
                goalData = root2.childNodes[j].childNodes[0].textContent.split(",");

            if (matchdata[i][0] == goalData[0]) {
                matchdata[i][40] = goalData[1]; //39
                matchdata[i][41] = goalData[2];
                matchdata[i][42] = goalData[3];
                matchdata[i][43] = goalData[4];
                matchdata[i][44] = goalData[5];
                matchdata[i][45] = goalData[6];
                matchdata[i][46] = goalData[7];
            }
        }

        if (typeof (matchdata[i][40]) == "undefined") {
            matchdata[i][40] = "";
            matchdata[i][41] = "";
            matchdata[i][42] = "";
            matchdata[i][43] = "";
            matchdata[i][44] = "";
            matchdata[i][45] = "";
            matchdata[i][46] = "";
        }

        if (!hasNba && matchdata[i][31] == '1') hasNba = true;

        var tmpId = getLeagueId(matchdata[i][1], matchdata[i][33], matchdata[i][3]);
        if (leaguesIds.indexOf("," + tmpId + ",") == -1) {
            leaguesName.push(matchdata[i][33]);
            leaguesSimple = getLeagueName(matchdata[i][1], matchdata[i][33]);
            leaguesList.push(leaguesSimple);
            leaguesIds += tmpId + ",";
            leaguesMap.put(tmpId, matchdata[i][33]);
        }

        if (orderKind != 1 && league != matchdata[i][33]) {
            league = matchdata[i][33];
            var t2 = toLocalTime(matchdata[i][4]);
            var leagueDate = formatNbaDate(t2);
            var sclassLink = "javascript:void(0);"
            var sclassStyle = " style='cursor: default;text-decoration: none;' ";
            if (matchdata[i][31] != "") {
                sclassLink = "OpenBkSclass(" + matchdata[i][31] + ")";
                sclassStyle = "";
            }
            html.push("<table  id='table_" + leagueIndex + "'  width=100% border=0 cellpadding=0 cellspacing=0   leaIndex='" + leagueIndex + "' class='leagueTable'><tr sclassID='" + matchdata[i][31] + "' class='Leaguestitle'><td><span class='l10'><a href='javascript:void(0);' onclick='" + sclassLink + "' " + sclassStyle + "><b>" + league + "</b></a></span>");
            html.push("<div class='l5' " + (orderKind == 0 ? "" : "style='display:none;'") + ">")
            html.push("<span class='l5'><span class='hidden-info r0'><a href=\"javascript:HiddenLeague(" + leagueIndex + ",false,'" + tmpId + "')\" id='collapse" + leagueIndex + "' class='collapse'></a></span><span class='display-info r0'><a href=\"javascript:HiddenLeague(" + leagueIndex + ",true,'" + tmpId + "')\" id='expand" + leagueIndex + "' style='display:none;' class='expand'></a></span></span>")
            html.push("<span id='tips_" + leagueIndex + "' class='l5 tipsNum'>" + _locModel.T.T_DisplayMatch +"(<span id='tips_num_" + leagueIndex + "'></span>)</span>");
            //html.push("<a href=\"javascript:HiddenLeague(" + leagueIndex + ",true,'" + tmpId + "')\" id='expand" + leagueIndex + "' style='display:none;' class='expand'></a><span class='close-info r0'><a href=\"javascript:CloseLeague(" + leagueIndex + ",'" + tmpId + "')\" class='closes'></a></span>");
            html.push("</div></td></tr></table>");
            curLeagueIndex = leagueIndex;
            leagueIndex++;
        }

        makeTable(i, curLeagueIndex);
        ad++;
        //文字广告
        if (typeof (adinfo1) != "undefined") {
            //if (ad % 2 == 0) {
            if (line < adinfo1.length) {
                html.push("<table id=tr_ad" + line + " class='txtad_div'><tr><td height='20'><a rel='nofollow' class='adtext" + (line % 2 == 0 ? 1 : 2) + "' href='" + adinfo1[line] + "' target=_blank ><b>" + unescape(adinfo2[line]) + "</b></a></td></tr></table>");
            }
            line++;
            //}
        }
    }
    if (typeof (adinfo1) != "undefined" && adinfo1.length > matchcount) {
        for (var varad = line; varad < adinfo1.length; varad++)
            html.push("<table id=tr_ad" + varad + " class='txtad_div'><tr><td height='20'><a rel='nofollow' class='adtext" + (varad % 2 == 0 ? 1 : 2) + "' href='" + adinfo1[varad] + "' target=_blank ><b>" + unescape(adinfo2[varad]) + "</b></a></td></tr></table>");
    }
    if (matchcount == 0)
        document.getElementById("live").innerHTML = NoDataHtml(2);
    else
        document.getElementById("live").innerHTML = html.join("");

    leaguesIds = leaguesIds.substring(1, leaguesIds.length - 1);
    sclass = leaguesList;
    sclasscount = sclass.length;
    _leaguesIds = leaguesIds.split(",");

    //var leaguehtml = "<ul>";
    //for (i = 0; i < sclass.length ; i++) {
    //    leaguehtml += "<li id='leaguesContent_" + i + "'><input onclick=\"CheckLeague(" + i + ",'" + _leaguesIds[i] + "')\" checked type=checkbox id='checkboxleague_" + i + "'  value='" + _leaguesIds[i] + "' name='filterLea'><label style='cursor:pointer' for='myleague_" + i + "'>" + sclass[i] + "</label></li>";
    //}
    //leaguehtml += "</ul>";
    //document.getElementById("myleague2").innerHTML = leaguehtml;

    //没有NBA赛事则隐藏NBA筛选按键
    if (!hasNba) $('#li_FilterHot').hide();
    MakeSclass(leaguesMap);

    onOrderKindChanged();

    //document.getElementById("remainCount").innerHTML = _rmCheckCount;
    if (_rmCheckCount != 0) {
        remainMatch();
    }
    ShowMyGameCookie();
    InitToTop();

    if ((selectMenu == "2" || $('#li_MyGame').hasClass("on")) && $('#myGamesCount').html() != "0") {
        //之前选了我的收藏，刷新后重新回到收藏tab
        OpenMyGame();
        //SelectMenu('li_MyGame');
    }
    InitFilter();
}

function toLocalTime(strDate) {
    var t2 = convertTime(strDate);
    t2 = ToLocalTime(t2);
    return t2;
}

function formatNbaDate(t2) {
    return timeToText(t2, 12);
}

//联赛简称相同的，取全称中的备注国家名
var sqReg = /([\(][\s\w\W]*[\)])/;
function getLeagueName(str1, str2) {
    if (sqReg.test(str2)) {
        return str1 + str2.split(sqReg)[1];
    }
    return str1;
}

//生成联赛标识码
function getLeagueId(str1, str2, str3) {
    return getLeagueName(str1, str2).replace(/\s/g, "").replace("'", "") + str3;
}

function remainMatch(forMark) {
    //forMark - 只记录
    var rNum = 0, hNum = 0;
    var visibleLeagues = new Array();
    _remainMatches = new Array();
    _rmCheckCount = 0;
    for (var i = 0; i < matchcount; i++) {
        var elem = document.getElementById("table_" + matchdata[i][0]);
        var cElem = document.getElementById("cblist_" + matchdata[i][0]);
        if (!elem || !cElem) continue;

        if (cElem.checked) {

            //if (orderKind == 0) {
            var sIndex = sclass.indexOf(getLeagueName(matchdata[i][1], matchdata[i][33]));
            if (sIndex != -1 && !visibleLeagues.contains(sIndex)) visibleLeagues.push(sIndex);
            {
                _remainMatches.push(matchdata[i][0]);
            }
            //}

            if (!forMark)
                elem.style.display = "";
            rNum++;
        }
        else {
            if (!forMark)
                elem.style.display = "none";
            hNum++;
        }
    }

    if (!forMark && orderKind == 0) {
        var showSclass = true;
        for (var i = 0; i < sclasscount; i++) {
            showSclass = visibleLeagues.contains(i);
            var elem = document.getElementById("table_" + i);
            if (elem) elem.style.display = (showSclass ? "" : "none");
        }
    }

    writeCookie("nba_remain", _remainMatches.join("_"), new Date((new Date()).getTime() + 24 * 3600000));//1d cache
    _rmCheckCount = rNum;
    //document.getElementById("remainCount").innerHTML = rNum;
    document.getElementById("hiddencount").innerHTML = hNum;
}

function showAllData() {
    try {
        for (var i = 0; i < sclasscount; i++) {
            document.getElementById("checkboxleague_" + i).checked = true;
            if (document.getElementById("table_" + i))
                document.getElementById("table_" + i).style.display = "";
        }
        for (var i = 0; i < matchcount; i++)
            document.getElementById("table_" + matchdata[i][0]).style.display = "";
        //document.getElementById("remainCount").innerHTML = 0;
        document.getElementById("hiddencount").innerHTML = 0;
        $(".scoretitle tr").show();
        ClearAllFilter();
        InitTipsNum();
        reorderAd();
    }
    catch (e) { }
}

var timeOut1 = "";
var timeOut2 = "";
var ch_enabled = false;
function getoddsxml() {
    if (isResult) {
        oddsHttp.open("get", "/gf/NBA/finish/goal8.xml?" + Date.parse(new Date()), true);
    } else {
        if (_isToday) {
            oddsHttp.open("get", "/gf/NBA/odds/en/nbaGoal" + companyid + ".xml?" + Date.parse(new Date()), true);
        }
        else
            oddsHttp.open("get", "/ajax.aspx?type=11&date=" + selDate + "&companyid=" + companyid + "&" + Date.parse(new Date()), true);
    }


    oddsHttp.onreadystatechange = oddsRefresh;
    oddsHttp.send(null);
    if (!ch_enabled) {
        if (_isToday && !isResult)
            timeOut1 = window.setTimeout("getOddsChangeXml()", 2000);
        else
            timeOut1 = window.setTimeout("getoddsxml()", 60000);
        ch_enabled = true;
    }
}

function getOddsChangeXml() {
    oddsHttp.open("get", "/gf/NBA/odds/en/ch_nbaGoal" + companyid + ".xml?" + Date.parse(new Date()), true);
    oddsHttp.onreadystatechange = oddsRefreshChange;
    oddsHttp.send(null);

    timeOut2 = window.setTimeout("getOddsChangeXml()", 2000);

}

function oddsRefreshChange() {
    if (oddsHttp.readyState != 4 || (oddsHttp.status != 200 && oddsHttp.status != 0)) return;
    var tmp = oddsHttp.responseText;
    if (tmp == "") return;
    if (isdone == 0 && ch_odds_xml == tmp) return;
    ch_odds_xml = tmp;

    var root = oddsHttp.responseXML.documentElement.childNodes[0];
    var C, matchid;
    for (i = 0; i < root.childNodes.length; i++) {
        if (document.all && getIENumber() < 10)
            C = root.childNodes[i].text.split(",");
        else
            C = root.childNodes[i].textContent.split(",");
        matchid = C[0];

        var tr = document.getElementById("table_" + matchid);
        if (tr == null) continue;

        var oddsAttr = tr.getAttribute("odds");
        if (!oddsAttr) oddsAttr = ",,,,,,,,,,,,";
        var oldC = oddsAttr.split(',');
        //if (typeof (tr.getAttribute("odds")) == "undefined") continue;

        if (C[1] != "" && (C[1] != oldC[1] || C[2] != oldC[2] || C[3] != oldC[3])) {
            if (parseFloat(C[1]) > 0) {
                document.getElementById("hl_" + matchid).innerHTML = "<span id='hdp1_" + C[0] + "' class='odds1 " + getUpDown(oldC[1], C[1]) + "'>" + C[1] + "</span>  <span id='hdp2_" + C[0] + "' class='odds2" + getUpDown(oldC[2], C[2]) + "' name='oddsData' data-o='" + C[2] + "'>" + oTool.changePL(_oddsType, C[2]) + "</span> ";
                document.getElementById("gl_" + matchid).innerHTML = "<span id='hdp3_" + C[0] + "' class='odds2" + getUpDown(oldC[3], C[3]) + "' name='oddsData' data-o='" + C[3] + "'>" + oTool.changePL(_oddsType, C[3]) + "</span> ";
            }
            else {
                document.getElementById("hl_" + matchid).innerHTML = "<span id='hdp2_" + C[0] + "' class='odds2 " + getUpDown(oldC[2], C[2]) + "' name='oddsData' data-o='" + C[2] + "'>" + oTool.changePL(_oddsType, C[2]) + "</span> ";
                document.getElementById("gl_" + matchid).innerHTML = "<span id='hdp1_" + C[0] + "' class='odds1 " + getUpDown(C[1], oldC[1]) + "'>" + (-C[1]) + "</span>  <span id='hdp3_" + C[0] + "' class='odds2 " + getUpDown(oldC[3], C[3]) + "' name='oddsData' data-o='" + C[3] + "'>" + oTool.changePL(_oddsType, C[3]) + "</span> ";
            }
            setTimeout("recolorOdds('hdp1_" + C[0] + "','odds1');recolorOdds('hdp2_" + C[0] + "','odds2');recolorOdds('hdp3_" + C[0] + "','odds2');", 5000);
        }
        if (C[4] != "" && (C[4] != oldC[4] || C[5] != oldC[5] || C[6] != oldC[6])) {
            document.getElementById("ht_" + matchid).innerHTML = "T <span id='hou1_" + C[0] + "' class='odds1 " + getUpDown(oldC[4], C[4]) + "'>" + Goal2CnOU(C[4]) + "</span> <span id='hou2_" + C[0] + "' class='odds2 " + getUpDown(oldC[5], C[5]) + "' name='oddsData' data-o='" + C[5] + "'>" + oTool.changePL(_oddsType, C[5]) + "</span> ";
            document.getElementById("gt_" + matchid).innerHTML = "X <span id='gou1_" + C[0] + "' class='odds1 " + getUpDown(oldC[4], C[4]) + "'>" + Goal2CnOU(C[4]) + "</span> <span id='gou2_" + C[0] + "' class='odds2 " + getUpDown(oldC[6], C[6]) + "' name='oddsData' data-o='" + C[6] + "'>" + oTool.changePL(_oddsType, C[6]) + "</span> ";
            setTimeout("recolorOdds('hou1_" + C[0] + "','odds1');recolorOdds('hou2_" + C[0] + "','odds2');recolorOdds('gou1_" + C[0] + "','odds1');recolorOdds('gou2_" + C[0] + "','odds2');", 5000);
        }
        if (C[8] != "" && (C[8] != oldC[8] || C[9] != oldC[9])) {
            document.getElementById("hw_" + matchid).innerHTML = "<span id='h1x2_" + C[0] + "'  name='oddsData' data-o='" + C[8] + "' class='" + getUpDown(oldC[8], C[8]) +"' data-e='1'>" + oTool.changePL(_oddsType, C[8], true) + "</span>";
            document.getElementById("gw_" + matchid).innerHTML = "<span id='g1x2_" + C[0] + "'  name='oddsData' data-o='" + C[9] + "' class='" + getUpDown(oldC[9], C[9]) +"' data-e='1'>" + oTool.changePL(_oddsType, C[9], true) + "</span>";
            setTimeout("recolorOdds('h1x2_" + C[0] + "','');recolorOdds('g1x2_" + C[0] + "','');", 5000);
        }
    }
}

function recolorOdds(id, nclass) {
    if (_$(id)) _$(id).setAttribute("class", nclass);
}

function getUpDown(a, b) {
    return parseFloat(a) > parseFloat(b) ? "down" : (parseFloat(a) < parseFloat(b) ? "up" : "");
}

function oddsRefresh() {
    if (oddsHttp.readyState != 4 || (oddsHttp.status != 200 && oddsHttp.status != 0)) return;
    var tmp = oddsHttp.responseText;
    if (tmp == "") return;
    if (isdone == 0 && odds_xml == tmp) return;
    odds_xml = tmp;
    if (isdone == 1)
        isdone = 0;

    var root = oddsHttp.responseXML.documentElement.childNodes[0];
    var C, matchid;
    $('.handOdds').html('');
    $('.ouOdds').html('');
    $('.otOdds').html('');
    for (i = 0; i < root.childNodes.length; i++) {
        if (document.all && getIENumber() < 10)
            C = root.childNodes[i].text.split(",");
        else
            C = root.childNodes[i].textContent.split(",");
        matchid = C[0];

        var tr = document.getElementById("table_" + matchid);
        if (tr == null) continue;

        tr.setAttribute("odds", C.join(","));

        if (C[1] != "") {
            if (parseFloat(C[1]) > 0) {
                document.getElementById("hl_" + matchid).innerHTML = "<span class=odds1>" + C[1] + "</span>  <span class=odds2 name='oddsData' data-o='" + C[2] + "'>" + oTool.changePL(_oddsType, C[2]) + "</span> ";
                document.getElementById("gl_" + matchid).innerHTML = "<span class=odds2 name='oddsData' data-o='" + C[3] + "'>" + oTool.changePL(_oddsType, C[3]) + "</span> ";
            }
            else {
                document.getElementById("hl_" + matchid).innerHTML = "<span class=odds2 name='oddsData' data-o='" + C[2] + "'>" + oTool.changePL(_oddsType, C[2]) + "</span> ";
                document.getElementById("gl_" + matchid).innerHTML = "<span class=odds1>" + (-C[1]) + "</span>  <span class=odds2 name='oddsData' data-o='" + C[3] + "'>" + oTool.changePL(_oddsType, C[3]) + "</span> ";
            }
        }
        if (C[4] != "") {
            document.getElementById("ht_" + matchid).innerHTML = "T <span class=odds1>" + Goal2CnOU(C[4]) + "</span> <span class=odds2 name='oddsData' data-o='" + C[5] + "'>" + oTool.changePL(_oddsType, C[5]) + "</span> ";
            document.getElementById("gt_" + matchid).innerHTML = "X <span class=odds1>" + Goal2CnOU(C[4]) + "</span> <span class=odds2 name='oddsData' data-o='" + C[6] + "'>" + oTool.changePL(_oddsType, C[6]) + "</span> ";
        }
        //赛程赛果页面更新1x2赔率
        if (typeof (scheduleMark) != "undefined" && scheduleMark == 1 && parseFloat(C[7]) > 0) {
            document.getElementById("hw_" + matchid).innerHTML = "<span name='oddsData' data-o='" + C[7] + "' data-e='1'>" + oTool.changePL(_oddsType, C[7], true) + "</span>";
            document.getElementById("gw_" + matchid).innerHTML = "<span name='oddsData' data-o='" + C[8] + "' data-e='1'>" + oTool.changePL(_oddsType, C[8], true) + "</span>";
        } else if(typeof (scheduleMark) == "undefined" && parseFloat(C[8]) > 0) {
            document.getElementById("hw_" + matchid).innerHTML = "<span id='h1x2_" + C[0] + "' name='oddsData' data-o='" + C[8] + "' data-e='1'>" + oTool.changePL(_oddsType, C[8], true) + "</span>";
            document.getElementById("gw_" + matchid).innerHTML = "<span id='g1x2_" + C[0] + "' name='oddsData' data-o='" + C[9] + "' data-e='1'>" + oTool.changePL(_oddsType, C[9], true) + "</span>";
        }
    }
}


function getxml() {
    oXmlHttp.open("get", "/gf/nba/change_en.xml?" + Date.parse(new Date()), true);
    oXmlHttp.onreadystatechange = refresh;
    oXmlHttp.send(null);
    window.setTimeout("getxml()", 3000);
}

function refresh() {
    if (oXmlHttp.readyState != 4 || (oXmlHttp.status != 200 && oXmlHttp.status != 0)) return;
    var winStr = "";
    var matchNum = 0;
    var tmp = oXmlHttp.responseText;
    if (tmp == xml1_xml || tmp == "") return;
    if (xml1_xml == "") {
        xml1_xml = tmp;
        return;
    }
    else
        xml1_xml = tmp;

    var root = oXmlHttp.responseXML.documentElement;
    if (root.attributes[0].value != "0") {
        loadScore();
        return;
    }
    var C, matchid, sclassType;
    for (i = 0; i < root.childNodes.length; i++) {
        var scoreChange = false;
        var score = "";
        if (document.all && getIENumber() < 10)
            C = root.childNodes[i].text.split("^");
        else
            C = root.childNodes[i].textContent.split("^");
        matchid = C[0];
        sclassType = C[15];
        C[1] = parseInt(C[1]);
        C[2] = C[2];

        var tr = document.getElementById("table_" + matchid);
        if (tr == null) continue;
        match_index = tr.attributes["index"].value;
        matchstate = matchdata[match_index][5];
        var txtstate = 0;
        //state
        if (matchstate != C[1]) {
            matchdata[match_index][5] = C[1];
            if (sclassType == 2 && (C[1] == 1 || C[1] == 3))  //only 2 part
            {
                document.getElementById("zt_" + matchid).innerHTML = GetBasketState(C[1], 2);
                txtstate = C[1] + 14;
            }
            else {
                document.getElementById("zt_" + matchid).innerHTML = GetBasketState(C[1]);
                txtstate = C[1] + 5;
            }

            if (C[1] == -1) {
                document.getElementById("hzf_" + matchid).className = "red";
                document.getElementById("gzf_" + matchid).className = "red";
                //2019-03-16 新加逻辑：按时间排序前提下，完场时沉底
                if (orderKind == 1) {
                    window.setTimeout("MoveToBottom(" + matchid + ")", 25000);
                }
            }
        }

        //if (C[1] > 0 && C[1] < 3) {
        //    document.getElementById("hbc2_" + matchid).innerHTML = "-";
        //    document.getElementById("gbc2_" + matchid).innerHTML = "-";
        //}

        if (C[1] >= 3 || C[1] == -1) {
            if (C[7] != "")
                document.getElementById("hbc_" + matchid).innerHTML = parseInt(C[5]) + parseInt(C[7]);
            else
                document.getElementById("hbc_" + matchid).innerHTML = parseInt(C[5]);

            if (C[8] != "")
                document.getElementById("gbc_" + matchid).innerHTML = parseInt(C[6]) + parseInt(C[8]);
            else
                document.getElementById("gbc_" + matchid).innerHTML = parseInt(C[6]);
        }

        //if (C[1] >= 3 && C[1] < 10 || C[1] == -1) {
        //    if (C[11] != "")
        //        document.getElementById("hbc2_" + matchid).innerHTML = parseInt(C[9]) + parseInt(C[11]);
        //    else
        //        document.getElementById("hbc2_" + matchid).innerHTML = parseInt(C[9]);

        //    if (C[12] != "")
        //        document.getElementById("gbc2_" + matchid).innerHTML = parseInt(C[10]) + parseInt(C[12]);
        //    else
        //        document.getElementById("gbc2_" + matchid).innerHTML = parseInt(C[10]);
        //}
        //score
        if (matchdata[match_index][11] != C[3]) {
            document.getElementById("hzf_" + matchid).style.backgroundColor = "yellow";
            document.getElementById("hzf_" + matchid).innerHTML = C[3];
            score = "<font color=red>" + C[3] + "</font>";
            scoreChange = true;
        }
        else score = C[3];
        if (matchdata[match_index][12] != C[4]) {
            document.getElementById("gzf_" + matchid).style.backgroundColor = "yellow";
            document.getElementById("gzf_" + matchid).innerHTML = C[4];
            score += "-<font color=red>" + C[4] + "</font>";
            scoreChange = true;
        }
        else score += "-" + C[4];

        if (matchdata[match_index][11] != C[3] || matchdata[match_index][12] != C[4]) {

            //if (soundCheck && tr.style.display == "") document.getElementById("audio_goal").play();
            window.setTimeout("timecolors(" + matchid + ")", 15000);
            matchdata[match_index][11] = C[3];
            matchdata[match_index][12] = C[4];
            //if ((matchdata[match_index][5] >= 3 && matchdata[match_index][5] != 50) || matchdata[match_index][5] == -1) { //下半场或完场

            //    if ((parseInt(matchdata[match_index][11]) + parseInt(matchdata[match_index][12])) > 0) {
            //        document.getElementById("qfc_" + matchid).innerHTML = "F:" + (matchdata[match_index][11] - matchdata[match_index][12]);
            //        document.getElementById("qzf_" + matchid).innerHTML = "F:" + (parseInt(matchdata[match_index][11]) + parseInt(matchdata[match_index][12]));
            //    }

            //}
            //else {
            //    if ((parseInt(matchdata[match_index][11]) + parseInt(matchdata[match_index][12])) > 0) {
            //        document.getElementById("bfc_" + matchid).innerHTML = "H:" + (matchdata[match_index][11] - matchdata[match_index][12]);
            //        document.getElementById("bzf_" + matchid).innerHTML = "H:" + (parseInt(matchdata[match_index][11]) + parseInt(matchdata[match_index][12]));
            //    }
            //}
        }

        //
        if (C[2] == "0:0" || C[2] == "0.0" || C[2] == "0") {
            if (C[1] == -1 || C[1] == 50)  //ft ht
                document.getElementById("jy_" + matchid).innerHTML = "";
            else
                document.getElementById("jy_" + matchid).innerHTML = "Over";
        }
        else
            document.getElementById("jy_" + matchid).innerHTML = C[2];

        //score 1 2 3 4
        if (matchdata[match_index][13] != C[5]) {
            document.getElementById("hs1_" + matchid).innerHTML = "<span style='color:red'>" + C[5] + "</span>";
            matchdata[match_index][13] = C[5];
            window.setTimeout("scorecolors('hs1_" + matchid + "')", 15000);
        }
        if (matchdata[match_index][14] != C[6]) {
            document.getElementById("gs1_" + matchid).innerHTML = "<span style='color:red'>" + C[6] + "</span>";
            matchdata[match_index][14] = C[6];
            window.setTimeout("scorecolors('gs1_" + matchid + "')", 15000);
        }

        if (matchdata[match_index][2] == "4" && matchdata[match_index][15] != C[7]) {
            document.getElementById("hs2_" + matchid).innerHTML = "<span style='color:red'>" + C[7] + "</span>";
            matchdata[match_index][15] = C[7];
            window.setTimeout("scorecolors('hs2_" + matchid + "')", 15000);
        }
        if (matchdata[match_index][2] == "4" && matchdata[match_index][16] != C[8]) {
            document.getElementById("gs2_" + matchid).innerHTML = "<span style='color:red'>" + C[8] + "</span>";
            matchdata[match_index][16] = C[8];
            window.setTimeout("scorecolors('gs2_" + matchid + "')", 15000);
        }

        if (matchdata[match_index][17] != C[9]) {
            document.getElementById("hs3_" + matchid).innerHTML = "<span style='color:red'>" + C[9] + "</span>";
            matchdata[match_index][17] = C[9];
            window.setTimeout("scorecolors('hs3_" + matchid + "')", 15000);
        }
        if (matchdata[match_index][18] != C[10]) {
            document.getElementById("gs3_" + matchid).innerHTML = "<span style='color:red'>" + C[10] + "</span>";
            matchdata[match_index][18] = C[10];
            window.setTimeout("scorecolors('gs3_" + matchid + "')", 15000);
        }

        if (matchdata[match_index][2] == "4" && matchdata[match_index][19] != C[11]) {
            document.getElementById("hs4_" + matchid).innerHTML = "<span style='color:red'>" + C[11] + "</span>";
            matchdata[match_index][19] = C[11];
            window.setTimeout("scorecolors('hs4_" + matchid + "')", 15000);
        }
        if (matchdata[match_index][2] == "4" && matchdata[match_index][20] != C[12]) {
            document.getElementById("gs4_" + matchid).innerHTML = "<span style='color:red'>" + C[12] + "</span>";
            matchdata[match_index][20] = C[12];
            window.setTimeout("scorecolors('gs4_" + matchid + "')", 15000);
        }

        if (matchdata[match_index][21] != C[13]) {
            matchdata[match_index][21] = C[13]
            matchdata[match_index][22] = C[16];
            matchdata[match_index][23] = C[17];
            matchdata[match_index][24] = C[18];
            matchdata[match_index][25] = C[19];
            matchdata[match_index][26] = C[20];
            matchdata[match_index][27] = C[21];
            matchdata[match_index][30] = C[14];
            matchdata[match_index][31] = C[22];
            html = new Array();
            makeTable(match_index);
            tr.outerHTML = html.join("");
            continue;
        }
        if (C[13] >= 1) { //1ot
            if (matchdata[match_index][22] != C[16]) document.getElementById("hadd1_" + matchid).innerHTML = C[16];
            if (matchdata[match_index][23] != C[17]) document.getElementById("gadd1_" + matchid).innerHTML = C[17];
            matchdata[match_index][22] = C[16];
            matchdata[match_index][23] = C[17];
        }
        if (C[13] >= 2) { //2ot
            if (matchdata[match_index][24] != C[18]) document.getElementById("hadd2_" + matchid).innerHTML = C[18];
            if (matchdata[match_index][25] != C[19]) document.getElementById("gadd2_" + matchid).innerHTML = C[19];
            matchdata[match_index][24] = C[18];
            matchdata[match_index][25] = C[19];
        }
        if (C[13] >= 3) { //3ot
            if (matchdata[match_index][26] != C[20]) document.getElementById("hadd3_" + matchid).innerHTML = C[20];
            if (matchdata[match_index][27] != C[21]) document.getElementById("gadd3_" + matchid).innerHTML = C[21];
            matchdata[match_index][26] = C[20];
            matchdata[match_index][27] = C[21];
        }
        //explain
        //if (matchdata[match_index][29] != C[14]) {
        //    document.getElementById("sm_" + matchid).innerHTML = " <a href='" + _basketballWebDomain + "Statistics/" + matchid + "/#showTxt' target='_blank' style='color:blue;' >" + (txtstate == 4 ? "Play-By-Play" : C[14]) + "</a>";

        //    matchdata[match_index][29] = C[14];
        //}
        //if (matchdata[match_index][34] != C[23]) {
        //    document.getElementById("sm2_" + matchid).innerHTML = " " + C[23];
        //    matchdata[match_index][34] = C[23];
        //}

        //if (C[22] == "True")
        //    document.getElementById("js_" + matchid).innerHTML = "<a href='"+_basketballWebDomain+"Statistics/" + matchid + "' target=_blank>[Boxscore]</a>";

        if (matchdata[match_index][32] == "1" && scoreChange) {
            if (matchNum++ % 2 == 0)
                winStr += "<tr bgcolor=#ffffff align=center class=line><td><font color=#1705B1>" + document.getElementById("zt_" + matchid).innerHTML + " " + C[2] + "</font></td><td><b>" + matchdata[match_index][8].split("[")[0] + "</b></td><td style='font-size: 16px;font-family:Verdana;font-weight:bold;'>" + score + "</td><td><b>" + matchdata[match_index][10].split("[")[0] + "</b></td></tr>";
            else
                winStr += "<tr bgcolor=#FDF1E7 align=center class=line><td><font color=#1705B1>" + document.getElementById("zt_" + matchid).innerHTML + " " + C[2] + "</font></td><td><b>" + matchdata[match_index][8].split("[")[0] + "</b></td><td style='font-size: 16px;font-family:Verdana;font-weight:bold;'>" + score + "</td><td><b>" + matchdata[match_index][10].split("[")[0] + "</b></td></tr>";
        }
    }
    if (matchNum > 0) ShowCHWindow(winStr, matchNum);
}

function MoveToBottom(matchid) {
    try {
        document.getElementById("table_" + matchid).parentElement.insertAdjacentElement("beforeEnd", document.getElementById("table_" + matchid));
        reorderAd();
    } catch (e) { }
}

function timecolors(matchid) {
    try {
        document.getElementById("hzf_" + matchid).style.backgroundColor = "";
        document.getElementById("gzf_" + matchid).style.backgroundColor = "";
    }
    catch (e) { }
}
function scorecolors(id) {
    if (document.all && getIENumber() < 10)
        document.getElementById(id).innerHTML = document.getElementById(id).innerText;
    else
        document.getElementById(id).innerHTML = document.getElementById(id).textContent;
}

function hidematch(i) {
    document.getElementById("table_" + matchdata[i][0]).style.display = "none";
    document.getElementById("hiddencount").innerHTML = parseInt(document.getElementById("hiddencount").innerHTML) + 1;
}

function winCheck(i) {
    if (matchdata[i][32] == "1") //选中变不选中
    {
        matchdata[i][32] = "0"
        document.getElementById("win_" + matchdata[i][0]).src = "/images/win_off.gif";
    }
    else {
        matchdata[i][32] = "1"
        document.getElementById("win_" + matchdata[i][0]).src = "/images/win_on.gif";
    }
}

function CheckLeague(i, name) {
    try {
        name = unescape(name);
        var hh = parseInt(document.getElementById("hiddencount").innerHTML);
        if (document.getElementById("checkboxleague_" + i).checked) {
            var elem = document.getElementById("table_" + i);
            if (elem) elem.style.display = "";

            for (var j = 0; j < matchcount; j++) {
                var mName = getLeagueId(matchdata[j][1], matchdata[j][33], matchdata[j][3]);
                if (unescape(mName) == name) {
                    var matchElement = document.getElementById("table_" + matchdata[j][0]);
                    if (matchElement.style.display != "") {
                        matchElement.style.display = "";
                        hh = hh - 1;
                    }
                }
            }
        }
        else {
            var elem = document.getElementById("table_" + i);
            if (elem) elem.style.display = "none";
            for (var j = 0; j < matchcount; j++) {
                var mName = getLeagueId(matchdata[j][1], matchdata[j][33], matchdata[j][3]);
                if (unescape(mName) == name) {
                    var matchElement = document.getElementById("table_" + matchdata[j][0]);
                    if (matchElement.style.display != "none") {
                        matchElement.style.display = "none";
                        hh = hh + 1;
                    }
                }
            }
        }
        document.getElementById("hiddencount").innerHTML = hh;
    }
    catch (e) { }
}
function CloseLeague(i, name) {
    document.getElementById("checkboxleague_" + i).checked = false;
    CheckLeague(i, name);
}

function HiddenLeague(i, b, name) {
    //document.getElementById("checkboxleague_" + i).checked = b;
    if (b) {
        document.getElementById("expand" + i).style.display = "none";
        document.getElementById("collapse" + i).style.display = "";
    }
    else {
        document.getElementById("expand" + i).style.display = "";
        document.getElementById("collapse" + i).style.display = "none";
    }
    //document.getElementById("table_" + i).style.display = "none";
    //CheckLeague(i, name);
    //document.getElementById("table_" + i).style.display = "";
    HiddenSub(i, name, b);
    reorderAd();
}

function HiddenSub(i, name, b) {
    try {
        name = unescape(name);
        var hh = 0;
        if (b) {
            //var elem = document.getElementById("table_" + i);
            //if (elem) elem.style.display = "";
            for (var j = 0; j < matchcount; j++) {
                var mName = getLeagueId(matchdata[j][1], matchdata[j][33], matchdata[j][3]);
                if (unescape(mName) == name) {
                    var matchElement = document.getElementById("table_" + matchdata[j][0]);
                    if (matchElement.style.display != "") {
                        matchElement.style.display = "";
                    }
                }
            }
            document.getElementById("tips_" + i).style.display = "none";
        }
        else {
            //var elem = document.getElementById("table_" + i);
            //if (elem) elem.style.display = "none";
            for (var j = 0; j < matchcount; j++) {
                var mName = getLeagueId(matchdata[j][1], matchdata[j][33], matchdata[j][3]);
                if (unescape(mName) == name) {
                    var matchElement = document.getElementById("table_" + matchdata[j][0]);
                    if (matchElement.style.display != "none") {
                        matchElement.style.display = "none";
                        hh++;
                    }
                }
            }
            document.getElementById("tips_num_" + i).innerHTML = hh;
            document.getElementById("tips_" + i).style.display = "block";
        }
    }
    catch (e) { }
}

function InitTipsNum() {
    $('.tipsNum').hide();
    $('.expand').hide();
    $('.collapse').show();
}

function ShowAllMatch() {
    try {
        if (document.getElementById("Radio1"))document.getElementById("Radio1").checked = true;
        for (var i = 0; i < sclasscount; i++) {
            document.getElementById("checkboxleague_" + i).checked = true;
            if (document.getElementById("table_" + i))
                document.getElementById("table_" + i).style.display = "";
        }
        for (var i = 0; i < matchcount; i++)
            document.getElementById("table_" + matchdata[i][0]).style.display = "";

        if (document.getElementById("hiddencount") != null) document.getElementById("hiddencount").innerHTML = 0;
    }
    catch (e) { }
}

//by state
function ShowMatchByMatchState(n) {
    try {
        var hh = 0;
        if (n == 0)
            ShowAllMatch();
        else {
            for (var i = 0; i < sclasscount; i++) {
                var show = false;
                for (var j = 0; j < matchcount; j++) {
                    if (getLeagueId(matchdata[j][1], matchdata[j][33], matchdata[j][3]) == _leaguesIds[i]) {
                        var mElem = document.getElementById("table_" + matchdata[j][0]);
                        if (n == 1 && parseInt(matchdata[j][5]) > 0 || n == 2 && parseInt(matchdata[j][5]) == -1 || n == 3 && parseInt(matchdata[j][5]) == 0) {
                            if (mElem) mElem.style.display = "";
                            show = true;
                        }
                        else {
                            if (mElem) mElem.style.display = "none";
                            hh = hh + 1;
                        }
                    }
                }
                var elem = document.getElementById("table_" + i);
                if (show) {
                    document.getElementById("checkboxleague_" + i).checked = true;
                    if (elem) elem.style.display = "";
                }
                else {
                    document.getElementById("checkboxleague_" + i).checked = false;
                    if (elem) elem.style.display = "none";
                    hh = hh + 1;
                }
            }
        }
        if (document.getElementById("hiddencount").innerHTML != null) document.getElementById("hiddencount").innerHTML = hh;
    }
    catch (e) {
        var n = 1;
    }
}
function showDate(t1) {
    var t = convertTime(t1);
    t = ToLocalTime(t);
    return timeToText(t,6)
    //var y = t.getFullYear();
    //var M = t.getMonth() + 1;
    //var d = t.getDate();
    //var h = t.getHours();
    //var m = t.getMinutes();
    //if (M < 10) M = "0" + M;
    //if (d < 10) d = "0" + d;
    //if (h < 10) h = "0" + h;
    //if (m < 10) m = "0" + m;
    //return ( d+ "-" + M + " " + h + ":" + m);
}
function ReplaceStyle(css) {
    document.getElementById("cssLink").href = "style/" + css + ".css";
    writeCookie("css", css);
}
function changeFontSize(obj, size) {
    document.getElementById(obj).style.fontSize = size + "px";
}
function Team(id) {
    window.open(_basketballWebDomain + "Team/Summary/" + id);
}
loadScore();
window.setTimeout("getoddsxml()", 1000);
if (!isResult) {
    window.setTimeout("getxml()", 4000);
}
window.setTimeout("LoadSbDetailFile()", 1000)

function getSection(state) {
    var strSection = "";
    switch (state) {
        case 1:
            strSection = _locModel.T.T_ST_Qtr1;
            break;
        case 2:
            strSection = _locModel.T.T_ST_Qtr2;
            break;
        case 3:
            strSection = _locModel.T.T_ST_Qtr3;
            break;
        case 4:
            strSection = _locModel.T.T_ST_Qtr4;
            break;
    }
    return strSection;
}
function LoadSbDetailFile() {
    var detail = document.getElementById("span_sbDetail");
    var s = document.createElement("script");
    s.type = "text/javascript";
    s.charset = "utf-8";
    s.src = "/gf/NBA/odds/en/sbOddsDataBsk.js?" + Date.parse(new Date());
    detail.removeChild(detail.firstChild);
    detail.appendChild(s, "script");
    loadSbDetailTime = new Date();
}
function hiddenSbDetail() {
    document.getElementById("ifShow").value = 0;
    old = "";
    oldHalf = "";
    showCont = 0;
    MM_showHideLayers('sbOddsDetail', '', 'hidden');
}
function showSbDetail() {
    document.getElementById("ifShow").value = 1;
    MM_showHideLayers('sbOddsDetail', '', 'show');
}
function changeData(odds) {
    if (typeof (odds) == "undefined" || odds == "")
        return "";
    var tmp = odds;
    var arrd = odds.toString().split(".");
    if (arrd.length > 1) {
        if (arrd[1].length == 1)
            tmp = tmp + "0";
    }
    else
        tmp = tmp + ".00";
    return tmp;
}
function restoreSbOddsColor() {
    var obj = document.getElementById("ifShow"); //判断是否有显示SB详情赔率浮动窗口
    if (obj.value == "0") return;
    obj = document.getElementById("ffOddsDetail");
    var tr1 = obj.rows[4];
    for (var j = 1; j < 10; j++) {
        tr1.cells[j].innerHTML = tr1.cells[j].innerHTML.toLowerCase().replace(/<div class=up_red>/g, "").replace(/<div class=down_green>/g, "").replace(/<\/div>/g, "");
    }
    obj = document.getElementById("fhOddsDetail");
    var tr2 = obj.rows[2];
    for (var i = 1; i < obj.rows.length - 1; i++) {
        for (var j = 1; j < 10; j++) {
            tr2.cells[j].innerHTML = tr2.cells[j].innerHTML.toLowerCase().replace(/<div class=up_red>/g, "").replace(/<div class=down_green>/g, "").replace(/<\/div>/g, "");
        }
    }
}
function getStrDiv(odds1, odds2) {
    if (typeof (odds1) == "undefined" || odds1 + "" == "")
        return "";
    var retVal;
    var tmp = oTool.changePL(_oddsType,changeData(odds1));
    if (parseFloat(odds1) > parseFloat(odds2))
        retVal = '<div class="up_red">' + tmp + '</div>';
    else if (parseFloat(odds1) < parseFloat(odds2))
        retVal = '<div class="down_green">' + tmp + '</div>';
    else
        retVal = tmp;
    return retVal;
}
function getStrDiv2(goal1, goal2) {
    if (typeof (goal1) == "undefined" || goal1 + "" == "")
        return "";
    var retVal;
    if (parseFloat(goal1) != parseFloat(goal2))
        retVal = '<b>' + goal1 + '</b>';
    else
        retVal = '<b>' + goal1 + '</b>';;
    return retVal;
}
function getChangeStrDiv(odds1, odds2) {
    var retVal;
    if (typeof (odds1) == "undefined" || odds1 == "")
        return "";
    if (parseFloat(odds1) > parseFloat(odds2))
        // retVal = '<div class="up_red"><span class=up>' + odds1 + '</span></div>';
        retVal = '<div class="up_red">' + odds1 + '</div>';
    else if (parseFloat(odds1) < parseFloat(odds2))
        retVal = '<div class="down_green">' + odds1 + '</div>';
    else
        retVal = odds1;
    return retVal;
}
var ua = navigator.userAgent.toLowerCase();
var ieNum = 0;
if (document.all)
    ieNum = ua.match(/msie ([\d.]+)/)[1];
var loadSbDetailTime = new Date();
var sbOddsDetailHttp = zXmlHttp.createRequest();
var sbOddsChangeHttp = zXmlHttp.createRequest();
var showCont = 0;
var sData = new Object();
var old = "", oldHalf = "";
function showOddsDetail(obj, event) {
    if (companyid != 3) return;
    if (sData == undefined) return;

    var i = obj.attributes["aLoc"].value;
    if (showCont > 0) return;

    var scheduleId = matchdata[i][0];
    var homeTeam = matchdata[i][8];
    var guestTeam = matchdata[i][10];
    var sclassName = matchdata[i][1];
    var hOrder = "";
    var gOrder = "";
    var strScore = "VS";
    var matchState = parseInt(matchdata[i][5]);
    if (matchState > 0 || matchState == -1) {
        if (matchState == -1)
            strScore = "<b><font class='red'>" + matchdata[i][11] + " - " + matchdata[i][12] + "</font></b>";
        else
            strScore = "<b><font class='blue'>" + matchdata[i][11] + " - " + matchdata[i][12] + "</font></b>";
    }
    var html = new Array();
    var strGoals;
    var hasData = [1, 0, 0];
    if (Math.floor((new Date() - loadSbDetailTime) / 600) > 60) LoadSbDetailFile();
    if (typeof (sData[scheduleId]) == "undefined")
        return;

    var arrOdds = sData[scheduleId];
    //    html.push('<div style="width:' + width + 'px" class="livetab">');
    strGoals = scheduleId + "," + matchState + ",";

    if (matchState == 0) {
        strGoals += (typeof (arrOdds[0][3]) == "undefined" ? '' : arrOdds[0][3]) + "," + (typeof (arrOdds[0][4]) == "undefined" ? '' : arrOdds[0][4]) + "," + (typeof (arrOdds[0][5]) == "undefined" ? '' : arrOdds[0][5]) + "," + (typeof (arrOdds[2][3]) == "undefined" ? '' : arrOdds[2][3]) + "," + (typeof (arrOdds[2][4]) == "undefined" ? '' : arrOdds[2][4]) + "," + (typeof (arrOdds[2][5]) == "undefined" ? '' : arrOdds[2][5]) + "," + (typeof (arrOdds[4][3]) == "undefined" ? '' : arrOdds[4][3]) + "," + (typeof (arrOdds[4][4]) == "undefined" ? '' : arrOdds[4][4]) + "," + (typeof (arrOdds[4][5]) == "undefined" ? '' : arrOdds[4][5]) + "," + (typeof (arrOdds[4][9]) == "undefined" ? '' : arrOdds[4][9]);
    }
    else if (matchState > 0) {
        strGoals += (typeof (arrOdds[0][6]) == "undefined" ? '' : arrOdds[0][6]) + "," + (typeof (arrOdds[0][7]) == "undefined" ? '' : arrOdds[0][7]) + "," + (typeof (arrOdds[0][8]) == "undefined" ? '' : arrOdds[0][8]) + "," + (typeof (arrOdds[2][6]) == "undefined" ? '' : arrOdds[2][6]) + "," + (typeof (arrOdds[2][7]) == "undefined" ? '' : arrOdds[2][7]) + "," + (typeof (arrOdds[2][8]) == "undefined" ? '' : arrOdds[2][8]) + "," + (typeof (arrOdds[4][6]) == "undefined" ? '' : arrOdds[4][6]) + "," + (typeof (arrOdds[4][7]) == "undefined" ? '' : arrOdds[4][7]) + "," + (typeof (arrOdds[4][8]) == "undefined" ? '' : arrOdds[4][8]) + "," + (typeof (arrOdds[4][9]) == "undefined" ? '' : arrOdds[4][9]);
    }
    else
        strGoals += "";

    var strSection = getSection(arrOdds[4][9]);
    hasData[1] = typeof (arrOdds[2][1]) == "undefined" ? 0 : 1;
    hasData[2] = typeof (arrOdds[4][1]) == "undefined" ? 0 : 1;
    html.push('<table width="100%" border="0" cellpadding="0" cellspacing="1" id="ffOddsDetail" class="oddschanges m5" odds="' + strGoals + '">');
    html.push('<tr>');
    html.push('<td colspan="2" class="white-bg2">' + sclassName + '</td>');
    html.push('<td height="30" colspan="9" class="white-bg2 odd-teamname"><strong>' + homeTeam + '</strong>   <span id="ffScoreDetail" sid=' + scheduleId + '>' + strScore + '</span>   <strong>' + guestTeam + ' </strong></td>');
    html.push('</tr>');
    html.push('<tr>');
    html.push('<td  colspan="2" class="odd-bg1">&nbsp;</td>');
    var trendIdx = 6;
    var trendTag = " <a href='" + _dataWebDomain + "nba/2in1odds.htm?id=" + scheduleId + "&t=" + trendIdx + "' target=_blank><span class='red'>[" + _locModel.T.T_Trend +"]</span></a>"
    if (!hasData[0]) trendTag = "";
    html.push('<td colspan="3" class="oddschanges-bg1">' + _locModel.T.T_FT +' ' + trendTag + '</td>');
    trendIdx = 3;
    trendTag = " <a href='" + _dataWebDomain + "nba/2in1odds.htm?id=" + scheduleId + "&t=" + trendIdx + "' target=_blank><span  class='red'>[" + _locModel.T.T_Trend +"]</span></a>"

    if (!hasData[1]) trendTag = "";
    html.push('<td colspan="3" class="oddschanges-bg2">' + _locModel.T.T_HT +' ' + trendTag + '</td>');

    trendIdx = 1;
    if ([1, 2, 3, 4].indexOf(arrOdds[4][9]) != -1) trendIdx = arrOdds[4][9];
    trendTag = " <a href='" + _dataWebDomain + "nba/2in1odds.htm?id=" + scheduleId + "&t=" + trendIdx + "' target=_blank><span class='red'>[" + _locModel.T.T_Trend +"]</span></a>"
    if (!hasData[2]) trendTag = "";
    html.push('<td colspan="3" class="oddschanges-bg1" id="td_sec">' + strSection + trendTag + '</td>');
    html.push('</tr>');
    html.push('<tr>');
    html.push('<td style="min-width:55px;" rowspan="' + (matchState > 0 || matchState == -1 ? "3" : "2") + '" class="odd-bg1"><b>' + _locModel.T.T_O_Handicap +'</b></td>');
    html.push('<td width="9%" class="odd-bg1">' + _locModel.T.T_Early +'</td>');
    html.push('<td width="9%" class="oddschanges-bg1">' + oTool.changePL(_oddsType, arrOdds[0][0]) + '</td>');
    html.push('<td width="10%" class="oddschanges-bg1">' + Goal2GoalCn(arrOdds[0][1]) + '</td>');
    html.push('<td width="10%" class="oddschanges-bg1">' + oTool.changePL(_oddsType, arrOdds[0][2]) + '</td>');
    html.push('<td width="9%" class="oddschanges-bg2">' + (typeof (arrOdds[2][0]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[2][0])) + '</td>');
    html.push('<td width="10%" class="oddschanges-bg2">' + (typeof (arrOdds[2][1]) == "undefined" ? ' ' : Goal2GoalCn(arrOdds[2][1])) + '</td>');
    html.push('<td width="9%" class="oddschanges-bg2">' + (typeof (arrOdds[2][2]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[2][2])) + '</td>');
    html.push('<td width="10%" class="oddschanges-bg1">' + (typeof (arrOdds[4][0]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[4][0])) + '</td>');
    html.push('<td width="10%" class="oddschanges-bg1">' + (typeof (arrOdds[4][1]) == "undefined" ? ' ' : Goal2GoalCn(arrOdds[4][1])) + '</td>');
    html.push('<td width="9%" class="oddschanges-bg1">' + (typeof (arrOdds[4][2]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[4][2])) + '</td>');
    html.push('</tr>');
    html.push('<tr>');

    html.push('<td class="odd-bg1">' + (matchState == 0 ? _locModel.T.T_Live : _locModel.T.T_Final) + '</td>');
    html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[0][3]) == "undefined" ? ' ' : getStrDiv(arrOdds[0][3], arrOdds[0][0])) + '</td>');
    html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[0][4]) == "undefined" ? ' ' : getStrDiv2(arrOdds[0][4], arrOdds[0][1])) + '</td>');
    html.push(' <td class="oddschanges-bg1">' + (typeof (arrOdds[0][5]) == "undefined" ? ' ' : getStrDiv(arrOdds[0][5], arrOdds[0][2])) + '</td>');
    html.push('<td class="oddschanges-bg2">' + (typeof (arrOdds[2][3]) == "undefined" ? ' ' : getStrDiv(arrOdds[2][3], arrOdds[2][0])) + '</td>');
    html.push('<td class="oddschanges-bg2">' + (typeof (arrOdds[2][4]) == "undefined" ? ' ' : getStrDiv2(arrOdds[2][4], arrOdds[2][1])) + '</td>');
    html.push(' <td class="oddschanges-bg2">' + (typeof (arrOdds[2][5]) == "undefined" ? ' ' : getStrDiv(arrOdds[2][5], arrOdds[2][2])) + '</td>');
    html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[4][3]) == "undefined" ? ' ' : getStrDiv(arrOdds[4][3], arrOdds[4][0])) + '</td>');
    html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[4][4]) == "undefined" ? ' ' : getStrDiv2(arrOdds[4][4], arrOdds[4][1])) + '</td>');
    html.push(' <td class="oddschanges-bg1">' + (typeof (arrOdds[4][5]) == "undefined" ? ' ' : getStrDiv(arrOdds[4][5], arrOdds[4][2])) + '</td>');
    html.push('</tr>');
    if (matchState > 0 || matchState == -1) {
        html.push('<tr>');
        html.push('<td class="odd-bg1 red" >' + _locModel.T.T_Run +'</td>');
        html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[0][6]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[0][6])) + '</td>');
        html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[0][7]) == "undefined" ? ' ' : "<b>" + Goal2GoalCn(arrOdds[0][7]) + "</b>") + '</td>');
        html.push(' <td class="oddschanges-bg1">' + (typeof (arrOdds[0][8]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[0][8])) + '</td>');
        html.push('<td class="oddschanges-bg2">' + (typeof (arrOdds[2][6]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[2][6])) + '</td>');
        html.push('<td class="oddschanges-bg2">' + (typeof (arrOdds[2][7]) == "undefined" ? ' ' : "<b>" + Goal2GoalCn(arrOdds[2][7]) + "</b>") + '</td>');
        html.push(' <td class="oddschanges-bg2">' + (typeof (arrOdds[2][8]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[2][8])) + '</td>');
        html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[4][6]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[4][6])) + '</td>');
        html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[4][7]) == "undefined" ? ' ' : "<b>" + Goal2GoalCn(arrOdds[4][7]) + "</b>") + '</td>');
        html.push(' <td class="oddschanges-bg1">' + (typeof (arrOdds[4][8]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[4][8])) + '</td>');
        html.push('</tr>');
    }

    html.push('</table>');
    strGoals = scheduleId + "," + matchState + ",";
    if (matchState == 0) {
        strGoals += (typeof (arrOdds[1][3]) == "undefined" ? '' : arrOdds[1][3]) + "," + (typeof (arrOdds[1][4]) == "undefined" ? '' : arrOdds[1][4]) + "," + (typeof (arrOdds[1][5]) == "undefined" ? '' : arrOdds[1][5]) + "," + (typeof (arrOdds[3][3]) == "undefined" ? '' : arrOdds[3][3]) + "," + (typeof (arrOdds[3][4]) == "undefined" ? '' : arrOdds[3][4]) + "," + (typeof (arrOdds[3][5]) == "undefined" ? '' : arrOdds[3][5]) + "," + (typeof (arrOdds[5][3]) == "undefined" ? '' : arrOdds[5][3]) + "," + (typeof (arrOdds[5][4]) == "undefined" ? '' : arrOdds[5][4]) + "," + (typeof (arrOdds[5][5]) == "undefined" ? '' : arrOdds[5][5]);
    }
    else if (matchState > 0) {
        strGoals += (typeof (arrOdds[1][6]) == "undefined" ? '' : arrOdds[1][6]) + "," + (typeof (arrOdds[1][7]) == "undefined" ? '' : arrOdds[1][7]) + "," + (typeof (arrOdds[1][8]) == "undefined" ? '' : arrOdds[1][8]) + "," + (typeof (arrOdds[3][6]) == "undefined" ? '' : arrOdds[3][6]) + "," + (typeof (arrOdds[3][7]) == "undefined" ? '' : arrOdds[3][7]) + "," + (typeof (arrOdds[3][8]) == "undefined" ? '' : arrOdds[3][8]) + "," + (typeof (arrOdds[5][6]) == "undefined" ? '' : arrOdds[5][6]) + "," + (typeof (arrOdds[5][7]) == "undefined" ? '' : arrOdds[5][7]) + "," + (typeof (arrOdds[5][8]) == "undefined" ? '' : arrOdds[5][8]);
    }
    else
        strGoals += "";
    html.push('<table id="fhOddsDetail" width="100%" border="0" cellspacing="1" cellpadding="0" class="oddschanges" odds="' + strGoals + '">');
    html.push(' <tr>');
    html.push('<td style="min-width:55px;" rowspan="3" class="odd-bg1" width=100> <b>' + _locModel.T.T_OU + '</b></td>');
    html.push('<td width="9%" class="odd-bg1">' + _locModel.T.T_Early+'</td>');
    html.push('<td width="9%" class="oddschanges-bg1">' + (typeof (arrOdds[1][0]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[1][0])) + '</td>');
    html.push('<td width="10%" class="oddschanges-bg1">' + (typeof (arrOdds[1][1]) == "undefined" ? ' ' : Goal2CnOU(arrOdds[1][1])) + '</td>');
    html.push('<td width="10%" class="oddschanges-bg1">' + (typeof (arrOdds[1][2]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[1][2])) + '</td>');
    html.push('<td width="9%" class="oddschanges-bg2">' + (typeof (arrOdds[3][0]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[3][0])) + '</td>');
    html.push('<td width="10%" class="oddschanges-bg2">' + (typeof (arrOdds[3][1]) == "undefined" ? ' ' : Goal2CnOU(arrOdds[3][1])) + '</td>');
    html.push('<td width="9%" class="oddschanges-bg2">' + (typeof (arrOdds[3][2]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[3][2])) + '</td>');
    html.push('<td width="10%" class="oddschanges-bg1">' + (typeof (arrOdds[5][0]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[5][0])) + '</td>');
    html.push('<td width="10%" class="oddschanges-bg1">' + (typeof (arrOdds[5][1]) == "undefined" ? ' ' : Goal2CnOU(arrOdds[5][1])) + '</td>');
    html.push('<td width="9%" class="oddschanges-bg1">' + (typeof (arrOdds[5][2]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[5][2])) + '</td>');
    html.push('</tr>');
    html.push('<tr>');
    html.push('<td class="odd-bg1"">' + (matchState == 0 ? _locModel.T.T_Live : _locModel.T.T_Final) + '</td>');
    html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[1][3]) == "undefined" ? ' ' : getStrDiv(arrOdds[1][3], arrOdds[1][0])) + '</td>');
    html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[1][4]) == "undefined" ? ' ' : getStrDiv2(arrOdds[1][4], arrOdds[1][1])) + '</td>');
    html.push(' <td class="oddschanges-bg1">' + (typeof (arrOdds[1][5]) == "undefined" ? ' ' : getStrDiv(arrOdds[1][5], arrOdds[1][2])) + '</td>');
    html.push('<td class="oddschanges-bg2">' + (typeof (arrOdds[3][3]) == "undefined" ? ' ' : getStrDiv(arrOdds[3][3], arrOdds[3][0])) + '</td>');
    html.push('<td class="oddschanges-bg2">' + (typeof (arrOdds[3][4]) == "undefined" ? ' ' : getStrDiv2(arrOdds[3][4], arrOdds[3][1])) + '</td>');
    html.push(' <td class="oddschanges-bg2">' + (typeof (arrOdds[3][5]) == "undefined" ? ' ' : getStrDiv(arrOdds[3][5], arrOdds[3][2])) + '</td>');
    html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[5][3]) == "undefined" ? ' ' : getStrDiv(arrOdds[5][3], arrOdds[5][0])) + '</td>');
    html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[5][4]) == "undefined" ? ' ' : getStrDiv2(arrOdds[5][4], arrOdds[5][1])) + '</td>');
    html.push(' <td class="oddschanges-bg1">' + (typeof (arrOdds[5][5]) == "undefined" ? ' ' : getStrDiv(arrOdds[5][5], arrOdds[5][2])) + '</td>');
    html.push('</tr>');
    if (matchState > 0 || matchState == -1) {
        html.push('<tr>');
        html.push('<td class="odd-bg1 red">' + _locModel.T.T_Run+'</td>');
        html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[1][6]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[1][6])) + '</td>');
        html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[1][7]) == "undefined" ? ' ' : "<b>" + Goal2CnOU(arrOdds[1][7]) + "</b>") + '</td>');
        html.push(' <td class="oddschanges-bg1">' + (typeof (arrOdds[1][8]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[1][8])) + '</td>');
        html.push('<td class="oddschanges-bg2">' + (typeof (arrOdds[3][6]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[3][6])) + '</td>');
        html.push('<td class="oddschanges-bg2">' + (typeof (arrOdds[3][7]) == "undefined" ? ' ' : "<b>" + Goal2CnOU(arrOdds[3][7]) + "</b>") + '</td>');
        html.push(' <td class="oddschanges-bg2">' + (typeof (arrOdds[3][8]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[3][8])) + '</td>');
        html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[5][6]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[5][6])) + '</td>');
        html.push('<td class="oddschanges-bg1">' + (typeof (arrOdds[5][7]) == "undefined" ? ' ' : "<b>" + Goal2CnOU(arrOdds[5][7]) + "</b>") + '</td>');
        html.push(' <td class="oddschanges-bg1">' + (typeof (arrOdds[5][8]) == "undefined" ? ' ' : oTool.changePL(_oddsType, arrOdds[5][8])) + '</td>');
        html.push('</tr>');
    }
    html.push('</table>');
    //    html.push("</div>");
    var obj = document.getElementById('sbOddsDetail');

    //var pos = getElementPos("soundCheck");
    //    if (hasRunning)
    //        obj.style.left = (document.body.clientWidth / 2 - 350) + "px";
    //    else
    if (event.clientX > 980)
        obj.style.left = (document.body.clientWidth / 2 - 240) + "px";
    else
        obj.style.left = (document.body.clientWidth / 2 - 310) + "px";
    //    }
    var scrollTop = Math.max(document.body.scrollTop, document.documentElement.scrollTop);
    //if (scrollTop == 0) {
    //    if (event.clientY - pos.y < 247)
    //        obj.style.top = (scrollTop + event.clientY) + "px";
    //    else
    //        obj.style.top = (event.clientY - 160) + "px";
    //}
    //else {
    //    if (event.clientY < obj.clientHeight)
    //        obj.style.top = (scrollTop + event.clientY) + "px";
    //    else
    //        obj.style.top = (scrollTop + event.clientY - 160) + "px";
    //}

    if (event.clientY < obj.clientHeight)
        obj.style.top = (scrollTop + event.clientY) + "px";
    else
        obj.style.top = (scrollTop + event.clientY - 160) + "px";
    //-230
    obj.innerHTML = html.join("");

    document.getElementById("ifShow").value = 1;
    MM_showHideLayers('sbOddsDetail', '', 'show');
    showCont++;
}
function getElementPos(elementId) {
    var ua = navigator.userAgent.toLowerCase();
    var isOpera = (ua.indexOf('opera') != -1);
    var isIE = (ua.indexOf('msie') != -1 && !isOpera); // not opera spoof
    var el = document.getElementById(elementId);
    if (el.parentNode === null || el.style.display == 'none') {
        return false;
    }
    var parent = null;
    var pos = [];
    var box;
    if (el.getBoundingClientRect)    //IE
    {
        box = el.getBoundingClientRect();
        var scrollTop = Math.max(document.documentElement.scrollTop, document.body.scrollTop);
        var scrollLeft = Math.max(document.documentElement.scrollLeft, document.body.scrollLeft);
        return { x: box.left + scrollLeft, y: box.top + scrollTop };
    } else if (document.getBoxObjectFor)    // gecko    
    {
        box = document.getBoxObjectFor(el);
        var borderLeft = (el.style.borderLeftWidth) ? parseInt(el.style.borderLeftWidth) : 0;
        var borderTop = (el.style.borderTopWidth) ? parseInt(el.style.borderTopWidth) : 0;
        pos = [box.x - borderLeft, box.y - borderTop];
    } else    // safari & opera    
    {
        pos = [el.offsetLeft, el.offsetTop];
        parent = el.offsetParent;
        if (parent != el) {
            while (parent) {
                pos[0] += parent.offsetLeft;
                pos[1] += parent.offsetTop;
                parent = parent.offsetParent;
            }
        }
        if (ua.indexOf('opera') != -1 || (ua.indexOf('safari') != -1 && el.style.position == 'absolute')) {
            pos[0] -= document.body.offsetLeft;
            pos[1] -= document.body.offsetTop;
        }
    }
    if (el.parentNode) {
        parent = el.parentNode;
    } else {
        parent = null;
    }
    while (parent && parent.tagName != 'BODY' && parent.tagName != 'HTML') { // account for any scrolled ancestors
        pos[0] -= parent.scrollLeft;
        pos[1] -= parent.scrollTop;
        if (parent.parentNode) {
            parent = parent.parentNode;
        } else {
            parent = null;
        }
    }
    return { x: pos[0], y: pos[1] };
}

function getsbxml() {
    try {
        var obj = document.getElementById("ifShow"); //判断是否有显示SB详情赔率浮动窗口
        if (obj.value == "0") {
            window.setTimeout("getsbxml()", 5000);
            return;
        }
        sbOddsChangeHttp.open("get", "/gf/NBA/ch_sbOddsBsk.xml?" + Date.parse(new Date()), true);
        sbOddsChangeHttp.onreadystatechange = sboddsrefresh;
        sbOddsChangeHttp.send(null);
    } catch (e) { }
    window.setTimeout("getsbxml()", 5000);
}


var oldXML = "";
var sbHasChange = false;
function sboddsrefresh() {
    if (sbOddsChangeHttp.readyState != 4 || (sbOddsChangeHttp.status != 200 && sbOddsChangeHttp.status != 0)) return;
    if (oldXML == sbOddsChangeHttp.responseText) return
    oldXML = sbOddsChangeHttp.responseText;
    var arr, matchState = 0;
    var goal, home, away;
    sbHasChange = false;
    //亚赔
    if (sbOddsChangeHttp.responseText == null || sbOddsChangeHttp.responseText == "") return;
    var obj = document.getElementById("ifShow"); //判断是否有显示SB详情赔率浮动窗口
    if (obj.value == "0") return;
    obj = document.getElementById("ffOddsDetail"); //全场半场赔率表格
    if (old == "")
        old = obj.attributes["odds"].value.split(","); //matchid,state,home,goal,away,homeh,goalh,awayh,home1,goal1,away1,strstate
    matchState = parseInt(old[1]);
    var tr1 = obj.rows[3];//开场前即时盘要更新
    if (matchState > 0)//开场后滚球需要更新
        tr1 = obj.rows[4];
    obj = document.getElementById("fhOddsDetail"); //单节赔率表格
    if (oldHalf == "")
        oldHalf = obj.attributes["odds"].value.split(","); //matchid,state,highodds,totalscore,lowodds,highoddsh,totalscoreh,lowoddsh,highodds1,totalscore1,lowodds1
    var tr2 = obj.rows[1];
    if (matchState > 0)
        tr2 = obj.rows[2];
    var root = sbOddsChangeHttp.responseXML.documentElement.childNodes //让球
    for (i = 0; i < root.length; i++) {
        var sType = root[i].nodeName;
        arr = root[i].childNodes[0].nodeValue.split(","); //matchid,state,home,goal,away,homeh,goalh,awayh,home1,goal1,away1,strstate
        if (parseInt(old[0]) == parseInt(arr[0])) {
            if (matchState == 0 && parseInt(arr[2]) > 0) return;
            if (sType == "a") {
                if (old[11] != arr[11]) {
                    var num = parseInt(arr[11]);
                    var strSection = getSection(num);
                    num = (num > 2 ? num++ : num);
                    document.getElementById("td_sec").innerHTML = strSection + ' <span style="color:#C30">[' + _locModel.T.T_Trend +']</span>';
                }
                if ((old[2] != arr[2] || old[3] != arr[3] || old[4] != arr[4]) && typeof (arr[2]) != "undefined") {
                    sbHasChange = true;
                    home = arr[2];
                    goal = arr[3];
                    away = arr[4];
                    arr[2] = getChangeStrDiv(arr[2], old[2]);
                    arr[4] = getChangeStrDiv(arr[4], old[4]);
                    tr1.cells[1].innerHTML = arr[2];
                    tr1.cells[2].innerHTML = "<b>" + arr[3] + "</b>";
                    tr1.cells[3].innerHTML = arr[4];
                    old[2] = goal;
                    old[3] = home;
                    old[4] = away;
                    old[0] = arr[0];
                }
                if ((old[5] != arr[5] || old[6] != arr[6] || old[7] != arr[7]) && typeof (arr[5]) != "undefined") {
                    sbHasChange = true;
                    home = arr[5];
                    goal = arr[6];
                    away = arr[7];
                    arr[5] = getChangeStrDiv(arr[5], old[5]);
                    arr[7] = getChangeStrDiv(arr[7], old[7]);
                    tr1.cells[4].innerHTML = arr[5];
                    tr1.cells[5].innerHTML = "<b>" + arr[6] + "</b>";
                    tr1.cells[6].innerHTML = arr[7];
                    old[5] = home;
                    old[6] = goal;
                    old[7] = away;
                    old[0] = arr[0];
                }
                if ((old[8] != arr[8] || old[9] != arr[9] || old[10] != arr[10]) && typeof (arr[8]) != "undefined") {
                    sbHasChange = true;
                    home = arr[8];
                    goal = arr[9];
                    away = arr[10];
                    arr[8] = getChangeStrDiv(arr[8], old[8]);
                    arr[10] = getChangeStrDiv(arr[10], old[10]);
                    tr1.cells[7].innerHTML = arr[8];
                    tr1.cells[8].innerHTML = "<b>" + arr[9] + "</b>";
                    tr1.cells[9].innerHTML = arr[10];
                    old[8] = home;
                    old[9] = goal;
                    old[10] = away;
                    old[0] = arr[0];
                }

            }
            else if (sType == "t") {
                if ((oldHalf[2] != arr[2] || oldHalf[3] != arr[3] || oldHalf[4] != arr[4]) && typeof (arr[2]) != "undefined") {
                    sbHasChange = true;
                    home = arr[2];
                    goal = arr[3];
                    away = arr[4];
                    arr[2] = getChangeStrDiv(arr[2], oldHalf[2]);
                    arr[4] = getChangeStrDiv(arr[4], oldHalf[4]);
                    tr2.cells[1].innerHTML = arr[2];
                    tr2.cells[2].innerHTML = "<b>" + arr[3] + "</b>";
                    tr2.cells[3].innerHTML = arr[4];
                    oldHalf[2] = goal;
                    oldHalf[3] = home;
                    oldHalf[4] = away;
                    oldHalf[0] = arr[0];
                }
                if ((oldHalf[5] != arr[5] || oldHalf[6] != arr[6] || oldHalf[7] != arr[7]) && typeof (arr[5]) != "undefined") {
                    sbHasChange = true;
                    home = arr[5];
                    goal = arr[6];
                    away = arr[7];
                    arr[5] = getChangeStrDiv(arr[5], oldHalf[5]);
                    arr[7] = getChangeStrDiv(arr[7], oldHalf[7]);
                    tr2.cells[4].innerHTML = arr[5];
                    tr2.cells[5].innerHTML = "<b>" + arr[6] + "</b>";
                    tr2.cells[6].innerHTML = arr[7];
                    oldHalf[5] = home;
                    oldHalf[6] = goal;
                    oldHalf[7] = away;
                    oldHalf[0] = arr[0];
                }
                if ((oldHalf[8] != arr[8] || oldHalf[9] != arr[9] || oldHalf[10] != arr[10]) && typeof (arr[8]) != "undefined") {
                    sbHasChange = true;
                    home = arr[8];
                    goal = arr[9];
                    away = arr[10];
                    arr[8] = getChangeStrDiv(arr[8], oldHalf[8]);
                    arr[10] = getChangeStrDiv(arr[10], oldHalf[10]);
                    tr2.cells[7].innerHTML = arr[8];
                    tr2.cells[8].innerHTML = "<b>" + arr[9] + "</b>";
                    tr2.cells[9].innerHTML = arr[10];
                    oldHalf[8] = home;
                    oldHalf[9] = goal;
                    oldHalf[10] = away;
                    oldHalf[0] = arr[0];
                }
            }
        }
    }
    if (matchState > 0 && sbHasChange)
        window.setTimeout("restoreSbOddsColor()", 15000);
}

//function showRank(isCheck, isInit)
//{
//    _showRank = isCheck;
//    for (var i = 0; i < matchdata.length; i++) {
//        var elem = document.getElementById("r_" + matchdata[i][0]);
//        if(elem)
//        {
//            elem.style.display = _showRank ? "" : "none";
//        }
//        elem = document.getElementById("r2_" + matchdata[i][0]);
//        if (elem) {
//            elem.style.display = _showRank ? "" : "none";
//        }
//    }

//    if (!isInit)
//        writeCookie("nbaRank", _showRank ? 1 : 0);
//    else document.getElementById("rankCheck").checked = _showRank;
//}

function SelectMenu(menuId) {
    $('.filter_mue').removeClass('on');
    $('.filterLi').removeClass('on');
    $('#' + menuId).addClass('on');
    var selOption = 0;
    if (menuId == 'li_FilterHot') selOption = 1;
    else if (menuId == 'li_MyGame') selOption = 2;
    selectMenu = selOption;
    sessionStorage.setItem("NbaSelectMenu", selOption);
}

//收藏赛事
function MyMatch(i) {
    document.getElementById("mygame_" + matchdata[i][0]).style.display = "none";
    document.getElementById("delgame_" + matchdata[i][0]).style.display = "";

    if (myGamesID.indexOf("_" + matchdata[i][0] + "_") == -1) {
        myGamesID += matchdata[i][0] + "_";
        document.getElementById("myGamesCount").innerHTML = parseInt(document.getElementById("myGamesCount").innerHTML) + 1;
    }
    writeCookie(FavMatchKey, myGamesID, new Date((new Date()).getTime() + 7 * 24 * 3600000));
}

//取消收藏赛事
function MyremoveMatch(i) {
    document.getElementById("mygame_" + matchdata[i][0]).style.display = "";
    document.getElementById("delgame_" + matchdata[i][0]).style.display = "none";

    if (myGamesID.indexOf("_" + matchdata[i][0] + "_") != -1) {
        myGamesID = myGamesID.replace(matchdata[i][0] + "_", "");
        document.getElementById("myGamesCount").innerHTML = parseInt(document.getElementById("myGamesCount").innerHTML) - 1;
    }
    writeCookie(FavMatchKey, myGamesID, new Date((new Date()).getTime() + 7 * 24 * 3600000));
}

//初始化收藏数量
function ShowMyGameCookie() {
    if (getCookie(FavMatchKey) != null) {
        try {
            myGamesID = getCookie(FavMatchKey);
            var counter = 0;
            for (var i = 0; i < matchcount; i++) {
                if (myGamesID.indexOf(matchdata[i][0]) != -1)
                    counter++;
            }
            document.getElementById("myGamesCount").innerHTML = counter;

            if (counter == 0) {
                myGamesID = "_";
            }
        } catch (e) { }
    }
}

//初始化置顶
function InitToTop() {
    if (getCookie(FavMatchKey) != null) {
        try {
            myGamesID = getCookie(FavMatchKey);
            for (var i = 0; i < matchcount; i++) {
                if (myGamesID.indexOf(matchdata[i][0]) != -1) {
                    var mId = matchdata[i][0];
                    if (document.getElementById("mygame_" + mId)) {
                        if (!document.getElementById("mygame_" + mId)) return false;
                        document.getElementById("mygame_" + mId).style.display = "none";
                        document.getElementById("delgame_" + mId).style.display = "";
                    }
                }
            }
        } catch (e) { }
    }
}

//显示收藏
function ShowMyGames(forMark) {
    //forMark - 只记录
    var rNum = 0;
    var visibleLeagues = new Array();
    _rmCheckCount = 0;
    if (getCookie(FavMatchKey) != null) {
        myGamesID = getCookie(FavMatchKey);
        for (var i = 0; i < matchcount; i++) {
            var elem = document.getElementById("table_" + matchdata[i][0]);
            if (!elem) continue;

            if (myGamesID.indexOf(matchdata[i][0]) != -1) {

                //if (orderKind == 0) {
                var sIndex = sclass.indexOf(getLeagueName(matchdata[i][1], matchdata[i][33]));
                if (sIndex != -1 && !visibleLeagues.contains(sIndex)) visibleLeagues.push(sIndex);
                //}

                if (!forMark)
                    elem.style.display = "";
                rNum++;
            }
            else {
                if (!forMark)
                    elem.style.display = "none";
            }
        }
    }


    if (!forMark && orderKind == 0) {
        var showSclass = true;
        for (var i = 0; i < sclasscount; i++) {
            showSclass = visibleLeagues.contains(i);
            var elem = document.getElementById("table_" + i);
            if (elem) elem.style.display = (showSclass ? "" : "none");
        }
    }
    _rmCheckCount = rNum;
    document.getElementById("myGamesCount").innerHTML = rNum;
    document.getElementById("hiddencount").innerHTML = matchcount - rNum;
    reorderAd();
}

//筛选NBA
function FilterNBA() {
    var noNba = true;
    var hh = 0;
    for (var j = 0; j < matchcount; j++) {
        var matchElement = document.getElementById("table_" + matchdata[j][0]);
        if (matchElement) {
            if (matchdata[j][1] == 'NBA') {
                matchElement.style.display = "";
                noNba = false;
            } else {
                matchElement.style.display = "none";
                hh++;
            }
        }
    }
    document.getElementById("hiddencount").innerHTML = hh;
    if (orderKind != 1) {
        $(".leagueTable").hide();
        $(".leagueTable [sclassid=1]").show();
    }
    if (noNba) alert("No Matches Available.");
    reorderAd();
}

//打开我的收藏
function OpenMyGame() {
    if ($('#myGamesCount').html() == "0") {
        alert(_locModel.T.T_Tip_AddGame);
    } else {
        ShowMyGames();
        SelectMenu('li_MyGame');
        ClearAllFilter();
    }
}


//按当前赛事显隐去掉标题栏
function HandleTitle() {
    //只有按联赛排序才需要调整标题显隐
    if (orderKind != 0) {
        reorderAd();
        return;
    } 
    var titleList = $(".leagueTable");
    if (titleList == null && titleList.length == 0) return;
    var arrtName = "leaIndex";
    var arrtValue = "";
    for (var i = 0; i < titleList.length; i++) {
        arrtValue = titleList[i].getAttribute(arrtName);
        var trList = $('table[index][' + arrtName + '="' + arrtValue + '"]');
        var isShow = false;
        if (trList != null && trList.length > 0) {
            for (var j = 0; j < trList.length; j++) {
                if (trList[j].style.display != "none" && trList[j].getAttribute("istop") != 1) {
                    isShow = true;
                    break;
                }
            }
        }

        if (isShow) titleList[i].style.display = "";
        else titleList[i].style.display = "none";
    }
    reorderAd();
}

function InitFilter() {
    InitFilterByCookie();
    //var minTime = 0;
    //for (var i = 0; i < matchcount; i++) {
    //    var t2 = convertTime(matchdata[i][4]);
    //    t2 = new Date(Date.UTC(t2.getFullYear(), t2.getMonth(), t2.getDate(), t2.getHours(), t2.getMinutes(), t2.getSeconds()));

    //    //记录最小时间，用于判断是否读取过滤缓存
    //    if (minTime == 0) minTime = t2.getTime();
    //    else if (minTime > 0 && minTime > t2.getTime()) {
    //        minTime = t2.getTime();
    //    }
    //}

    //if (minTime > 0) minMatchTime = minTime;
    //var configTime = getCookie(FbMatchTimeKey);
    //if (!configTime || ((minTime - configTime) > (3600 * 10 * 1000))) {
    //    ClearAllFilter(1);
    //    writeCookie(FbMatchTimeKey, minTime);
    //} else {
    //    InitFilterByCookie();
    //}
}

function changeOddsType() {
    var odds = document.getElementsByName("oddsData");
    for (var i = 0; i < odds.length; i++) {
        var o = odds[i];
        var oData = o.getAttribute("data-o");
        if (oData == undefined || oData == null || oData == "") continue;
        o.innerText = oTool.changePL(_oddsType, oData);
    }
    
} 

function reorderAd() {
    var container = _$("live");
    var adLists = new Array();
    for (var i = 0; i < 20; i++) {
        var adElem = _$("tr_ad" + i);
        if (adElem) {
            adLists.push(adElem);
            adElem.parentNode.removeChild(adElem);
        }
    }
    var items = container.getElementsByTagName("table");
    if (items.length == 0) return;
    var adCounter = 0, idxCounter = 0;
    for (var i = 0; i < items.length; i++) {
        //var elmId = items[i].id;
        //if (elmId == null || elmId == "" || elmId.indexOf("table_") == -1) { continue; }
        //var posId = elmId.replace("table_", "pos_");
        //var isTop = items[i].getAttribute("isTop");
        //if (_$(elmId).style.display != "none") {
        //    idxCounter++;
        //    if ((idxCounter - 1) % 2 == 0) {
        //        if (adLists.length - 1 < adCounter) return;
        //        if (isTop) {
        //            //置顶的话，放table后面
        //            insertAfter(adLists[adCounter++], items[i]);
        //        } else {
        //            //没置顶，放pos后面
        //            insertAfter(adLists[adCounter++], _$(posId));
        //        }
        //    }
        //}
        if (!items[i].getAttribute("index")) { continue; }
        if (items[i].style.display != "none") {
            idxCounter++;
            //if ((idxCounter - 1) % 2 == 0) {
            if (adLists.length - 1 < adCounter) return;
            insertAfter(adLists[adCounter++], items[i]);
            //}
        }


    }
    for (var i = adCounter; i < adLists.length; i++) {
        container.appendChild(adLists[i]);
    }
}