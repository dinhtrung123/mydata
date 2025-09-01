var showLiveTv = true;
var tvLinkHttp = zXmlHttp.createRequest();
function OpenTvLink(id) {
    getTvLinkChange();
    var html = new Array();
    var j = 0;
    var oLeft = 200, obj = document.getElementById('tvLink');
    var vsNum = 0;
    var homeTeamName, guestTeamName, matchTime, timeFormat;
    for (var i = 0; i < matchdata.length; i++) {
        if (matchdata[i][0] == id) {
            homeTeamName = matchdata[i][8];
            guestTeamName = matchdata[i][10];
            matchTime = toLocalTime(matchdata[i][4]);
            //timeFormat = formatTime3(matchTime.getDate()) + "/" + formatTime3((matchTime.getMonth() + 1)) + "/" + matchTime.getFullYear() + " " + formatTime2(matchTime)
            timeFormat = timeToText(matchTime, 18);
            break;
        }
    }
    var rank = homeTeamName.match(/\[[\s\S]*\]/);
    if (rank != null) {
        homeTeamName = homeTeamName.replace(rank, "");
    }
    rank = guestTeamName.match(/\[[\s\S]*\]/);
    if (rank != null) {
        guestTeamName = guestTeamName.replace(rank, "");
    }
    //html.push("<div class='tvTitle'>" + _locModel.T.T_VideoTil +"<img src='/images/tvClose.png' onclick=CloseTvLink() /></div>");
    //html.push("<div class='team'><div class='home'>" + homeTeamName + "</div><div class='vs'>&nbsp;VS&nbsp;</div><div class='guest'>" + guestTeamName + "</div><span>" + timeFormat.substr(0, 16) + "</span></div>");
    //html.push("<ul>");

    html.push("<div class='sotit'>" + _locModel.T.T_VideoTil + "<span class='cc'><a style='cursor: pointer;' onclick='CloseTvLink()'></a></span></div>");
    html.push("<div class='team'><div class='home'>" + homeTeamName + "</div><div class='vs'>&nbsp;VS&nbsp;</div><div class='guest'>" + guestTeamName + "</div><span name='timeData' data-t='" + matchTime + "' data-tf='18'>" + timeFormat + "</span></div>");
    html.push("<ul>");
    var count = 0;
    for (var i = 0; i < tvLinkList.length; i++) {
        if (id == tvLinkList[i].scheduleId) {
            for (var j = 0; j < tvLinkList[i].linkList.length; j++) {
                html.push("<li><a href='" + tvLinkList[i].linkList[j] + "' target='_blank'>" + _locModel.T.T_VideoLink + " " + (j + 1) + "</a></li>");
                count++;
            }
            break;
        }
    }
    if (count == 0)
        html.push("<span class='noData green'>" + _locModel.T.T_VideoTips2 +"</span>");
    html.push("</ul>");
    html.push("<span class='green' style='line-height: 30px;text-align: center;'>" + _locModel.T.T_VideoTips +"</span></div>");

    var exHeight = 49 + j * 23;

    //obj.style.left = oLeft + "px";
    var scrollLeft = Math.max(document.body.scrollLeft, document.documentElement.scrollLeft);

    if (document.body.clientWidth > 978) {
        obj.style.left = (document.body.clientWidth - 978) / 2 + oLeft + "px";
    }
    else
        obj.style.left = oLeft + "px";

    var scrollTop = Math.max(document.body.scrollTop, document.documentElement.scrollTop);
    count = count == 0 ? 1 : count;
    var contHeight = 235 - 40 * (3 - count);

    var scrollTop = Math.max(document.body.scrollTop, document.documentElement.scrollTop);
    var pos = getElementPos("main");
    var postPk = getElementPos("table_" + id);
    var oddsY = postPk.y - scrollTop;
    var papeHeight = getPageHeight();
    var tdHeight = 30;
    if (scrollTop == 0) {
        if (papeHeight - oddsY - tdHeight > contHeight)
            obj.style.top = (oddsY + tdHeight) + "px";
        else
            obj.style.top = (oddsY - contHeight) + "px";
    }
    else {
        if (papeHeight - oddsY - tdHeight > contHeight)
            obj.style.top = (scrollTop + oddsY + tdHeight) + "px";
        else
            obj.style.top = (scrollTop + oddsY - contHeight - tdHeight) + "px";
    }

    document.getElementById("tvLink").innerHTML = html.join("");
    document.getElementById("tvLink").style.display = "";
}
function CloseTvLink() {
    document.getElementById("tvLink").style.display = "none";
}

window.onresize = function () {
    if (document.getElementById("tvLink").style.display == "") {
        var actualLeft = document.getElementById("main").offsetLeft;
        document.getElementById("tvLink").style.left = (actualLeft + 210) + "px";
    }
}
function TvLinkObj(data) {
    var arr = data.split('^');
    this.scheduleId = arr[0];
    this.linkList = new Array();
    for (var i = 1; i <= arr.length; i++) {
        if (arr[i] != "" && arr[i] != undefined) {
            this.linkList.push(arr[i]);
        }
    }
}

function InitTvLink() {
    tvLinkList = new Array();
    tvLinkHttp.open("get", "/gf/tvlive/tvlive_vn_bs.txt?" + Date.parse(new Date()), false);
    tvLinkHttp.send(null);
    var data = tvLinkHttp.responseText;
    if (data == "") return;
    var dataArr = data.split("$");
    tvLinkChangeTime = dataArr[0];
    if (dataArr[1] == "") return;
    var linkArr = dataArr[1].split("!");
    for (var i = 0; i < linkArr.length; i++) {
        var link = new TvLinkObj(linkArr[i]);
        tvLinkList.push(link);
    }
}
function haveTvLink(id) {
    for (var i = 0; i < tvLinkList.length; i++) {
        if (id == tvLinkList[i].scheduleId) {
            return true;
        }
    }
    return false;
}
function getTvLinkChange() {
    tvLinkHttp.open("get", "/gf/tvlive/time_vn_bs.txt?" + Date.parse(new Date()), false);
    tvLinkHttp.send(null);
    if (tvLinkHttp.responseText != undefined && tvLinkChangeTime != tvLinkHttp.responseText) {
        InitTvLink();
    }
}