var chXmlHttp = zXmlHttp.createRequest();
var ch_oddsHttp = zXmlHttp.createRequest();

var _remainMatches = new Array();

var company = new Array(32);
company[1] = "澳门";
company[2] = "易胜博";
company[3] = "皇冠";
company[8] = "BET365";
company[9] = "韦德";
company[31] = "利记";
var SelCompany = [1, 2, 3, 8, 9, 31];

var _hdpCompanyIds = [2, 3, 8, 9, 1, 31];
var _ouCompanyIds = [2, 3, 8, 9, 1, 31];
var _opCompanyIds = [2, 3, 8, 9, 1, 31];

var _glModel = new Object();

_glModel.SplitDomain = "$";
_glModel.SplitRecord = ";";
_glModel.SplitColumn = ",";
_glModel.SplitColumnCh = "^";

_glModel.List = function () {
    this.items = new Array();
    this.keys = new Array();

    this.Add = function (rkey, value) {
        if (typeof (rkey) != "undefined") {
            var vv = typeof (value) == "undefined" ? null : value;
            var key = rkey;
            if (parseInt(rkey) > 999999)
                key = parseInt(rkey) - 999999;

            var idx = this.keys[key];
            if (idx == null) {
                idx = this.items.length;
                this.keys[key] = idx;
            }
            this.items[idx] = vv;
        }
    }

    this.Get = function (rkey) {
        var key = rkey;
        if (parseInt(rkey) > 999999)
            key = parseInt(rkey) - 999999;

        var idx = this.keys[key];
        if (idx != null)
            return this.items[idx];
        return null;
    }
}

/*model*/
//联赛项类
_glModel.League = function (infoStr) {//2,1,#446DAB,美国女子职业篮球联赛,美國女子職業籃球聯賽,WNBA
    if (infoStr != '') {
        var infoArr = infoStr.split(_glModel.SplitColumn);
        this.lId = infoArr[0];
        this.kind = infoArr[1]; //1:联赛;2:杯赛
        this.color = infoArr[2];
        this.cnName = infoArr[3];
        this.sName = infoArr[4];
        this.matchNum = 0;
        this.show = infoArr[5];
        this.type = infoArr[6]; //2:二节；4:四节
        this.showNum = 0;
        this.getName = function () {
            return this.cnName;
        }
    }
}

//比赛项类
_glModel.Match = function (infoStr) {
    if (infoStr != '') {
        var infoArr = infoStr.split(_glModel.SplitColumn); //340076,151,1542926700000,2393,Vivo Franca,,,,1,2386,Sao Jose Unimed,,,,11,4,76,71,0,0
        this.mId = infoArr[0].trim();
        this.lId = infoArr[1].trim();
        this.time = numToDateNew(infoArr[2])[1];
        this.oTime = numToDateNew(infoArr[2])[0];
        this.t1Id = infoArr[3];
        this.t1EnName = infoArr[4];
        this.t1ThName = infoArr[5];
        this.t1Position = infoArr[8] != "" ? "[" + infoArr[8] + "]" : "";
        this.t2Id = infoArr[9];
        this.t2EnName = infoArr[10];
        this.t2ThName = infoArr[11];
        this.t2Position = infoArr[14] != "" ? "[" + infoArr[14] + "]" : "";
        this.state = infoArr[15] != "" ? infoArr[15] : "0";
        this.homeScore = infoArr[16];
        this.guestScore = infoArr[17];
        this.flag = "";
        if (infoArr[18] == "1") this.flag = "(N)";
    }
}


//比赛项类
_glModel.chMatch = function (infoStr) {
    if (infoStr != '') {
        var infoArr = infoStr.split(_glModel.SplitColumnCh); //340076,151,1542926700000,2393,Vivo Franca,,,,1,2386,Sao Jose Unimed,,,,11,4,76,71,0,0
        this.mId = infoArr[0].trim();
        this.state = parseInt(infoArr[1]);
        this.remainTime = infoArr[2];
        this.homeScore = infoArr[3];
        this.guestScore = infoArr[4];
        this.otCount = parseInt(infoArr[13]);
        this.explain = infoArr[14];
        this.hasStat = infoArr[15] == "True";
    }
}

//亚赔信息
_glModel.OddsAsian = function (infoStr) {
    if (infoStr != '') {
        var infoArr = infoStr.split(_glModel.SplitColumn); //100028,1,4.5,0.85,0.85,4.5,0.95,0.75,,,;
        this.mId = infoArr[0].toString().trim();
        this.cId = infoArr[1].trim();
        this.goalF = Goal2GoalCn(infoArr[2]);
        this.homeF = infoArr[3];
        this.awayF = infoArr[4];
        this.goal = Goal2GoalCn(infoArr[5]);//开场后停止更新
        this.home = infoArr[6];
        this.away = infoArr[7];
        this.goalR = Goal2GoalCn(infoArr[8]); //滚球
        this.homeR = infoArr[9];
        this.awayR = infoArr[10];
        //this.num = infoArr[11];
        //this.maxNum = infoArr[12];
        //this.zoudi = false;
    }
    this.checkList = ["home", "goal", "away"];
}

//欧赔信息
_glModel.Odds1x2 = function (infoStr) {
    if (infoStr != '') {
        var infoArr = infoStr.split(_glModel.SplitColumn); //209092,8,0.5,0.95,0.95,0.5,1.025,0.875
        this.mId = infoArr[0].trim();
        this.cId = infoArr[1].trim();
        this.hwF = infoArr[2];
        this.awF = infoArr[3];
        this.hw = infoArr[4];
        this.aw = infoArr[5];
        //this.num = infoArr[6];
    }
    this.checkList = ["hw", "aw"];
}

//大小赔率信息
_glModel.OddsOU = function (infoStr) {
    if (infoStr != '') {
        var infoArr = infoStr.split(_glModel.SplitColumn); //102643,12,161.5,0.909,0.909,160.5,1.00,0.80,,,
        this.mId = infoArr[0].trim();
        this.cId = parseInt(infoArr[1].trim()) - 3;
        this.goalF = infoArr[2];
        this.overF = infoArr[3];
        this.underF = infoArr[4];
        this.goal = infoArr[5];//开场后停止更新
        this.over = infoArr[6];
        this.under = infoArr[7];
        this.goalR = infoArr[8];//滚球
        this.overR = infoArr[9];
        this.underR = infoArr[10];
        //this.num = infoArr[11];
    }
    this.checkList = ["over", "goal", "under"];
}

_glModel.ViewMatch = function (mi, olist1, olist2, olist3) {
    this.mId = mi.mId; this.lId = mi.lId;
    this.lColor = _matchData.LeagueList.Get(mi.lId).color;
    this.date = formatDateLq(mi.time);
    this.time = formatTime2(mi.time, 4);
    this.oTime = mi.oTime;
    this.state = getMatchState(mi.state, isNCAA(mi));
    this.hName = mi.t1EnName;
    this.gName = mi.t2EnName;
    this.leaName = mi.leaName;
    this.hUrl = getTeamUrl(mi.t1Id);
    this.gUrl = getTeamUrl(mi.t2Id);
    for (var i = 1; i <= 6; i++) {
        this["o1_" + i] = olist1[i - 1];
        this["o2_" + i] = olist2[i - 1];
        this["o3_" + i] = olist3[i - 1];
    }
}

function formatDateLq(t) {
    return timeToText(t, 16)
}

function numToDate(t) {
    return new Date(parseInt(t));
}

function numToDateNew(t) {
    var ot = parseInt(t) - 8 * 60 * 60 * 1000;
    var t = ToLocalTime(ot);
    var arr = new Array(2);
    arr[0] = ot;
    arr[1] = t;
    return arr;
}

function getTeamUrl(id) {
    return _basketballWebDomain + "Team/Summary/" + id;
}

_glModel.ViewOdds = function (oi, l, d, r) {
    if (!oi) return null;
    this.mId = oi.mId;
    this.cId = oi.cId;
    this.o1 = oi[l] || "";
    this.o2 = oi[d] || "";
    this.o3 = oi[r] || "";
    var pl = oTool.getPL(_oddsType, oi[l], oi[d], oi[r], l == 'hw');
    this.new_o1 = pl[0] || "";
    this.new_o2 = pl[1] || "";
    this.new_o3 = pl[2] || "";
}



/*model end*/

var oddsHttp = zXmlHttp.createRequest();
var ch_oddsHttp = zXmlHttp.createRequest();

var odds_xml, ch_odds_xml;
var output, m_language;
var soundCheck = true;

var companyid = 3;
var ch_state = new Array(55);
ch_state[0] = "<font color=blue>" + _locModel.T.T_ST_Pause +"</font>";
ch_state[1] = "<font color=blue>" + _locModel.T.T_ST_Abd +"</font>";
ch_state[2] = "<strong><font color=#FF0000>" + _locModel.T.T_ST_FT +"</font></strong>";
ch_state[3] = "";
ch_state[4] = _locModel.T.T_ST_Q1;
ch_state[5] = _locModel.T.T_ST_Q2;
ch_state[6] = _locModel.T.T_ST_Q3;
ch_state[7] = _locModel.T.T_ST_Q4;
ch_state[8] = _locModel.T.T_ST_Ot;
ch_state[9] = _locModel.T.T_ST_Ot;
ch_state[10] = _locModel.T.T_ST_Ot;
ch_state[13] = _locModel.T.T_ST_HT;
ch_state[15] = _locModel.T.T_ST_HT;
ch_state[53] = _locModel.T.T_ST_HT;

function isNCAA(mi) {
    return mi.lId == 8;
}

function getMatchState(state, ncaa) {
    if (state > 0 && ncaa) {
        if (state == 1) return "1st Half";
        else if (state > 1 && state <= 3) return "2nd Half";
    }
    return ch_state[parseInt(state) + 3];
}


var _showRank = true;
if (getCookie("nbaRank") == "1") {
    _showRank = false;
    document.getElementById("rankCheck").checked = false;
}

var orderKind = 0;

orderKind = (getCookie("nbaOrder") == "1" ? 1 : 0);

var _matchData = new Object();
function LoadData() {
    //获取数据
    var oXmlHttp = zXmlHttp.createRequest();

    var ScoreFile = "/gf/nba/odds/oddsBskEn2.txt"

    if (orderKind == 1) {
        ScoreFile = "/gf/nba/odds/oddsBskEn.txt"
    }

    oXmlHttp.open("get", ScoreFile, false);

    oXmlHttp.send(null);
    var data = oXmlHttp.responseText;
    var hh = 0;
    hiddenID = getCookie("lqOdds_hiddenID");
    if (hiddenID == null) hiddenID = "_";
    var ArrayHiddenID = hiddenID.split("_");

    _matchData.LeagueList = new _glModel.List();
    _matchData.MatchList = new _glModel.List();
    _matchData.CompanyList = new _glModel.List();
    _matchData.Odds1List = new _glModel.List();
    _matchData.Odds2List = new _glModel.List();
    _matchData.Odds3List = new _glModel.List();

    _matchData.CTypeNum = new Object();

    //分隔大数据域
    var domains = data.split(_glModel.SplitDomain);

    var leagueItem, matchItem, companyItem, nd;

    //处理联赛数据域
    var leagueDomain = domains[0].split(_glModel.SplitRecord);
    if (leagueDomain[0] == '')
        _matchData.LeagueNum = 0;
    else
        _matchData.LeagueNum = leagueDomain.length;
    for (var i = 0; i < leagueDomain.length; i++) {
        leagueItem = new _glModel.League(leagueDomain[i]);
        _matchData.LeagueList.Add(leagueItem.lId, leagueItem);
    }

    //处理亚赔数据域
    var oddsDomain = domains[2].split(_glModel.SplitRecord);
    for (var i = 0; i < oddsDomain.length; i++) {
        oddsItem = new _glModel.OddsAsian(oddsDomain[i]);
        //if (oddsItem.num > 1) continue;
        _matchData.Odds1List.Add(oddsItem.mId + "_" + oddsItem.cId, oddsItem);
    }
    //处理欧赔数据域
    var oddsDomain = domains[3].split(_glModel.SplitRecord);
    for (var i = 0; i < oddsDomain.length; i++) {
        oddsItem = new _glModel.Odds1x2(oddsDomain[i]);
        _matchData.Odds2List.Add(oddsItem.mId + "_" + oddsItem.cId, oddsItem);
    }
    //处理大小球数据域
    var oddsDomain = domains[4].split(_glModel.SplitRecord);
    for (var i = 0; i < oddsDomain.length; i++) {
        oddsItem = new _glModel.OddsOU(oddsDomain[i]);
        //if (oddsItem.num > 1) continue;
        _matchData.Odds3List.Add(oddsItem.mId + "_" + oddsItem.cId, oddsItem);
    }

    //处理比赛数据
    var matchDomain = domains[1].split(_glModel.SplitRecord);

    _matchData.MatchNum = 0;
    var html = new Array();
    for (var i = 0; i < matchDomain.length; i++) {
        var matchItem = new _glModel.Match(matchDomain[i]);
        var haveOdds = false;

        for (var j = 0; j < _hdpCompanyIds.length; j++) {
            var o1 = _matchData.Odds1List.Get(matchItem.mId + "_" + _hdpCompanyIds[j]);
            if (o1) { matchItem["o1_" + (j + 1)] = o1; haveOdds = true; };
        }

        for (var j = 0; j < _ouCompanyIds.length; j++) {
            var o2 = _matchData.Odds2List.Get(matchItem.mId + "_" + _opCompanyIds[j]);
            if (o2) { matchItem["o2_" + (j + 1)] = o2; haveOdds = true; };
        }

        for (var j = 0; j < _opCompanyIds.length; j++) {
            var o3 = _matchData.Odds3List.Get(matchItem.mId + "_" + _ouCompanyIds[j]);
            if (o3) { matchItem["o3_" + (j + 1)] = o3; haveOdds = true; };
        }

        if (!haveOdds) continue;
        _matchData.MatchNum++;

        _matchData.MatchList.Add(matchItem.mId, matchItem);
        leagueItem = _matchData.LeagueList.Get(matchItem.lId);
        matchItem.leaName = leagueItem.sName;
        leagueItem.matchNum++;
        if (hiddenID != "_" && hiddenID.indexOf("_" + matchItem.mId + "_") != -1) {
            //hh++;
            continue;
        }
        leagueItem.showNum++;
    }

    makeTable();

    //makeSclass();

    var leagueArray = new Array();
    var leagueStr = "";
    for (i = 0; i < _matchData.LeagueList.items.length; i++) {
        leagueItem = _matchData.LeagueList.items[i];
        leagueStr = leagueItem.lId + "," + leagueItem.sName + "," + leagueItem.cnName + "," + leagueItem.color + ",0";
        leagueArray.push(leagueStr);
    }
    ComFilterObj.InitCookieKey("BbCompFilterKey", "BbCompFilterTypeKey");
    ComFilterObj.matchElmIdPre = "tr_";
    ComFilterObj.controlTitle = true;
    ComFilterObj.InitSource(leagueArray);
    ComFilterObj.MakeSclass();
    ComFilterObj.InitFilterByCookie();
    HandleMenuSelect();
}

function makeTable() {
    var html = new Array();
    html.push("<table class='odds-table-bg' border='0' cellpadding='2' cellspacing='1' width='100%'>");
    var timeColSpan = ([4, 3][orderKind]);
    html.push(buildTags(_$("tplHeader").innerHTML, { colSpan: timeColSpan }));

    var matchList = _matchData.MatchList.items;
    var leaId = 0;
    for (var i = 0; i < matchList.length; i++) {
        var hasLea = false;
        if (orderKind == 1) {
            if (leaId != matchList[i].lId) {
                hasLea = true;
                leaId = matchList[i].lId;
            }

            if (hasLea) {
                var lItem = _matchData.LeagueList.Get(leaId);
                lItem.colSpan = [21, 21][orderKind];
                if (lItem)
                    html.push(buildTags(_$("tplLea").innerHTML, lItem));
            }
        }

        html.push(dealMatchHtml(matchList[i], hasLea));
    }
    html.push("</table>");
    if (matchList.length == 0) {
        html.push(NoDataHtml());
    }
    _$("live").innerHTML = html.join("");
}

function dealMatchOdds(oi, t, cId, st) {
    if (!oi)
        return new _glModel.ViewOdds({ cId: cId });

    var props = [
        ["home", "goal", "away"],
        ["hw", "aw", "dw"],
        ["over", "goal", "under"]
    ];

    if ((t == 0 || t == 2) && st > 0) {
        var propsR = [
            ["homeR", "goalR", "awayR"],
            ["hw", "aw", "dw"],
            ["overR", "goalR", "underR"]
        ];

        if (!isNaN(parseFloat(oi[propsR[t][1]]))) {
            // real to first when game started
            for (var i = 0; i < propsR[t].length; i++) {
                oi[props[t][i]] = oi[propsR[t][i]];
            }
        }
    }

    return new _glModel.ViewOdds(oi, props[t][0], props[t][1], props[t][2]);
}

function dealMatchHtml(mItem, hasLea) {
    var olist1 = [, , , ,];
    var olist2 = [, , , ,];
    var olist3 = [, , , ,];

    for (var i = 0; i < 6; i++) {
        olist1[i] = new dealMatchOdds(mItem["o1_" + (i + 1)], 0, _hdpCompanyIds[i], mItem.state);
        olist2[i] = new dealMatchOdds(mItem["o2_" + (i + 1)], 1, _opCompanyIds[i], mItem.state);
        olist3[i] = new dealMatchOdds(mItem["o3_" + (i + 1)], 2, _ouCompanyIds[i], mItem.state);
    }

    var vm = new _glModel.ViewMatch(mItem, olist1, olist2, olist3);

    var tplTimeName = ["tplTimeByTime", "tplTime"][orderKind];
    vm.timeTd = buildTags(_$(tplTimeName).innerHTML, vm);

    return buildTags(_$("tplRow").innerHTML, vm);
}

function makeSclass() {
    var html = new Array();
    for (var i = 0; i < _matchData.LeagueList.items.length; i++) {

        var lItem = _matchData.LeagueList.items[i];
        if (lItem.matchNum)
            html.push(buildTags(_$("tplSclass").innerHTML, lItem));
    }

    _$("myleague").innerHTML = "<ul>" + html.join("") + "</ul>";
}

function buildTags(tpl, data) {
    var html = tpl.replace(/\{\@(\w+)\}/g, function (a, b) {
        return (b in data) ? data[b] : "";
    });

    html = html.replace(/\{\@(\w+).(\w+)\}/g, function (a, b) {
        var sp = a.split(/\{\@(\w+).(\w+)\}/g);
        return (sp[1] in data && sp[2] in data[sp[1]]) ? data[sp[1]][sp[2]] : "";
    });

    return html;
}

function oddsDetail(mId, cId, t) {
    var olist = [_matchData.Odds1List, _matchData.Odds3List, _matchData.Odds2List][t - 1];
    var oItem = olist.Get(mId + "_" + cId);
    if (oItem) {
        var window_width = 500;
        var window_height = 300;
        var window_top = 200;
        var window_left = (screen.width - window_width) / 2;
        window.open(_dataWebDomain + 'NBA/OddsDetail.aspx?id=' + mId + "&cId=" + cId + "&flag=" + t, 'odds', 'width=' + window_width + ',height=' + window_height + ',top=' + window_top + ',left=' + window_left + '');
    }
}

function getxml() {
    chXmlHttp.open("get", "/gf/nba/change_en.xml?" + Date.parse(new Date()), true);
    chXmlHttp.onreadystatechange = refresh;
    chXmlHttp.send(null);
    window.setTimeout("getxml()", 3000);
}

var ch_xml = null;
function refresh() {
    if (chXmlHttp.readyState != 4 || (chXmlHttp.status != 200 && chXmlHttp != 0)) return;
    var winStr = "";
    var matchNum = 0;
    var tmp = chXmlHttp.responseText;
    if (tmp == ch_xml || tmp == "") return;
    if (ch_xml == "") {
        ch_xml = tmp;
        return;
    }
    else
        ch_xml = tmp;

    var root = chXmlHttp.responseXML.documentElement;
    if (root.attributes[0].value != "0") {
        LoadData();
        return;
    }
    var C, matchid, sclassType;
    for (i = 0; i < root.childNodes.length; i++) {
        var scoreChange = false;
        var score = "";
        if (document.all && getIENumber() < 10)
            C = root.childNodes[i].text;
        else
            C = root.childNodes[i].textContent;

        var cItem = new _glModel.chMatch(C);
        var mItem = _matchData.MatchList.Get(cItem.mId);

        if (!mItem) continue;

        if (cItem.state != mItem.state) {
            mItem.state = cItem.state;
            _$("st_" + mItem.mId).innerHTML = getMatchState(cItem.state, isNCAA(mItem.mId));
        }
    }
}


function getoddsxml() {
    ch_oddsHttp.open("get", "/gf/nba/odds/ch_oddsBsk.xml?" + Date.parse(new Date()), true);
    ch_oddsHttp.onreadystatechange = refreshOdds;
    ch_oddsHttp.send(null);
    window.setTimeout("getoddsxml()", 3000);
}

var ch_odds_xml = null;
function refreshOdds() {
    if (ch_oddsHttp.readyState != 4 || (ch_oddsHttp.status != 200 && ch_oddsHttp != 0)) return;
    var winStr = "";
    var matchNum = 0;
    var tmp = ch_oddsHttp.responseText;
    if (tmp == ch_odds_xml || tmp == "") return;
    if (ch_odds_xml == "") {
        ch_odds_xml = tmp;
        return;
    }
    else
        ch_odds_xml = tmp;
    var arr, tmp;
    //亚赔
    var root = ch_oddsHttp.responseXML.documentElement.childNodes[0];
    for (i = 0; i < root.childNodes.length; i++) {
        arr = root.childNodes[i].childNodes[0].nodeValue.split(",");//matchid,companyid,goal,home,away,close,zoudi
        tmp = arr[0] + "," + arr[1] + "," + arr[2] + "," + arr[3] + "," + arr[4] + "," + arr[2] + "," + arr[3] + "," + arr[4] + "," + arr[2] + "," + arr[3] + "," + arr[4] + "," + arr[5] + "," + arr[6];
        var cItem = new _glModel.OddsAsian(tmp);
        //if (cItem.num > 1) continue;

        var mItem = _matchData.MatchList.Get(cItem.mId);
        if (!mItem) continue;

        var oItem = _matchData.Odds1List.Get(cItem.mId + "_" + cItem.cId);
        if (!oItem) {
            oItem = new _glModel.OddsAsian([cItem.mId, cItem.cId, , , , , , , , , ,].join(","));
            _matchData.Odds1List.Add(cItem.mId + "_" + cItem.cId, cItem);
        }

        checkOddsChanged(cItem, oItem, mItem, 1);
    }

    root = ch_oddsHttp.responseXML.documentElement.childNodes[1];
    for (i = 0; i < root.childNodes.length; i++) {
        arr = root.childNodes[i].childNodes[0].nodeValue.split(",");//matchid,companyid,goal,home,away,close,zoudi
        var tmp = arr[0] + "," + arr[1] + "," + arr[2] + "," + arr[3] + "," + arr[2] + "," + arr[3];
        var cItem = new _glModel.Odds1x2(tmp);
        var mItem = _matchData.MatchList.Get(cItem.mId);
        if (!mItem) continue;

        var oItem = _matchData.Odds2List.Get(cItem.mId + "_" + cItem.cId);
        if (!oItem) {
            oItem = new _glModel.Odds1x2([cItem.mId, cItem.cId, , , , , , , , , ,].join(","));
            _matchData.Odds2List.Add(cItem.mId + "_" + cItem.cId, cItem);
        }
        checkOddsChanged(cItem, oItem, mItem, 2);
    }

    root = ch_oddsHttp.responseXML.documentElement.childNodes[2];
    for (i = 0; i < root.childNodes.length; i++) {
        arr = root.childNodes[i].childNodes[0].nodeValue.split(",");//matchid,companyid,goal,home,away,close,zoudi
        var tmp = arr[0] + "," + arr[1] + "," + arr[2] + "," + arr[3] + "," + arr[4] + "," + arr[2] + "," + arr[3] + "," + arr[4] + "," + arr[2] + "," + arr[3] + "," + arr[4] + "," + arr[5];
        var cItem = new _glModel.OddsOU(tmp);
        if (cItem.num > 1) continue;
        var mItem = _matchData.MatchList.Get(cItem.mId);
        if (!mItem) continue;

        var oItem = _matchData.Odds3List.Get(cItem.mId + "_" + cItem.cId);
        if (!oItem) {
            oItem = new _glModel.OddsOU([cItem.mId, cItem.cId, , , , , , , , , ,].join(","));
            _matchData.Odds3List.Add(cItem.mId + "_" + cItem.cId, cItem);
        }

        checkOddsChanged(cItem, oItem, mItem, 3);
    }
}

function checkOddsChanged(cItem, oItem, mItem, otype) {
    var otdKey = cItem.mId + "_" + cItem.cId + "_" + otype;

    var otd = _$(otdKey);
    if (!otd) return;

    var oTags = otd.getElementsByTagName("div");

    for (var i = 0; i < cItem.checkList.length; i++) {
        var pname = cItem.checkList[i];

        if (oTags && oTags[i]) {
            var newData = cItem[pname];
            oTags[i].setAttribute("data-o", newData);
            if (pname == "home" || pname == "away" || pname == "over" || pname == "under") {
                newData = oTool.changePL(_oddsType, newData);
            }
            if (pname == "hw" || pname == "aw") {
                newData = oTool.changePL(_oddsType, newData, true);
            }
            oTags[i].innerHTML = newData;
        }

        if (cItem[pname] != oItem[pname]) {

            var val1 = parseFloat(cItem[pname]);
            var val2 = parseFloat(oItem[pname]);
            var compare = (val1 - val2) / (Math.abs(val1 - val2) || 1);

            oItem[pname] = cItem[pname];

            if (oTags && oTags[i]) {
                if (compare != 0)
                    oTags[i].classList.add(compare > 0 ? "up" : "down");
            }

            setTimeout("resetOddsColor('" + otdKey + "')", 3000);
        }
    }
}

function resetOddsColor(key) {
    var otd = _$(key);
    if (!otd) return;

    var oTags = otd.getElementsByTagName("div");
    for (var i = 0; i < oTags.length; i++) {
        oTags[i].classList.remove("up");
        oTags[i].classList.remove("down");
    }
}

function hideMatch(id) {
    //_$("tr_" + id).style.display = "none";
    ComFilterObj.HideMatch(id);
    addRemain(id);
    setHiddenCount();
    if (orderKind) {
        var sclassNodes = document.getElementsByName(_$("tr_" + id).getAttribute("name"));
        var showCount = 0;
        for (var i = 0; i < sclassNodes.length; i++) {
            if (sclassNodes[i].style.display == "")
                showCount++;
        }

        if (!showCount) {
            var sclassId = _$("tr_" + id).getAttribute("name").replace("Sclass_", "");
            SetNodes(sclassId);
        }
    }
}

function setHiddenCount() {
    var hiddenInfo = _$("hiddencount");
    if (hiddenInfo) {
        hiddenInfo.innerHTML = orgHiddenCount+_remainMatches.length;
    }
}

function SetNodes(id, ifshow) {
    var arr = document.getElementsByName("Sclass_" + id);
    for (i = 0; i < arr.length; i++) {
        var rId = parseInt(arr[i].id.replace("tr_", ""));
        if (ifshow) {
            arr[i].style.display = "";
            removeRemain(rId);
        }
        else {
            arr[i].style.display = "none";
            addRemain(rId);
            if (ComFilterObj.filter.HiddenMatchIds.indexOf("_" + rId + "_") != -1) {
                ComFilterObj.filter.HiddenMatchIds = ComFilterObj.filter.HiddenMatchIds.replace(rId + "_", "");
            }
        }
    }

    _$("close_" + id).style.display = ifshow ? "" : "none";
    _$("open_" + id).style.display = ifshow ? "none" : "";

    //_$("lcheck_" + id).checked = ifshow;
    setHiddenCount();
}

function addRemain(id) {
    var rId = parseInt(id);
    if (_remainMatches.indexOf(rId) == -1)
        _remainMatches.push(rId);
}

function removeRemain(id) {
    var rId = parseInt(id);
    var idx = _remainMatches.indexOf(rId);
    if (idx >= 0)
        _remainMatches.splice(idx, 1);
}

function showAll() {
    var rows = _$("live").getElementsByTagName("tr");
    for (var i = 0; i < rows.length; i++) {
        rows[i].style.display = "";
    }

    //var cbbs = _$("myleague2").getElementsByTagName("input");

    //var checkIds = new Array();
    //for (var i = 0; i < cbbs.length; i++) {
    //    cbbs[i].checked = true;
    //    checkIds.push(cbbs[i].id.replace("myleague_", ""));
    //}

    if (orderKind) {
        $(".collapse").show();
        $(".expand").hide();
        //for (var i = 0; i < checkIds.length; i++) {
        //    _$("close_" + checkIds[i]).style.display = "";
        //    _$("open_" + checkIds[i]).style.display = "none";
        //}
    }

    _remainMatches = new Array();
    setHiddenCount();
    ComFilterObj.ClearAllFilter();
    ComFilterObj.SelectAll();
    HandleMenuSelect();
}

//function checkOthers() {
//    var cbbs = _$("myleague").getElementsByTagName("input");
//    var checkIds = new Array();

//    for (var i = 0; i < cbbs.length; i++) {
//        cbbs[i].checked = !cbbs[i].checked;
//        checkIds.push(cbbs[i].id.replace("lcheck_", ""));
//    }

//    _remainMatches = new Array();

//    for (var i = 0; i < checkIds.length; i++) {
//        checkLeague(checkIds[i]);
//    }
//}

//function checkLeague(cID) {
//    try {
//        var hh = parseInt(document.getElementById("hiddencount").innerHTML);
//        if (document.getElementById("lcheck_" + cID).checked) {
//            var sel = document.getElementsByName('Sclass_' + cID);
//            var i = 0;
//            for (i = 0; i < sel.length; i++) {
//                if (sel[i].style.display != "") {
//                    sel[i].style.display = "";
//                    hh--;
//                }
//                removeRemain(sel[i].id.replace("tr_", ""));
//            }
//            if (orderKind) {
//                _$("close_" + cID).style.display = "";
//                _$("open_" + cID).style.display = "none";
//            }
//        }
//        else {
//            var sel = document.getElementsByName('Sclass_' + cID);
//            var i = 0;
//            for (i = 0; i < sel.length; i++) {
//                if (sel[i].style.display != "none") {
//                    sel[i].style.display = "none";
//                    addRemain(sel[i].id.replace("tr_", ""));
//                    hh++;
//                }
//            }
//            if (orderKind) {
//                _$("close_" + cID).style.display = "none";
//                _$("open_" + cID).style.display = "";
//            }
//        }

//        setHiddenCount();
//        HandleMenuSelect();
//    } catch (e) { }
//}

function changeOrder(opt) {
    orderKind = opt;
    onOrderKindChanged();
    writeCookie("nbaOrder", opt);
    LoadData();
    _remainMatches = new Array();
    //setHiddenCount();
}

function onOrderKindChanged() {
    if (orderKind == 0) {
        document.getElementById("li_time").style.display = "";
        document.getElementById("li_league").style.display = "none";
    } else {
        document.getElementById("li_time").style.display = "none";
        document.getElementById("li_league").style.display = "";
    }
    if (document.getElementById("hiddencount") != null)
        document.getElementById("hiddencount").innerHTML = "0";
}

function SelectMenu(menuId) {
    //document.getElementById("li_ShowAll").classList.remove("on");
    //document.getElementById("li_FilterLea").classList.remove("on");
    //if (document.getElementById(menuId))
    //    document.getElementById(menuId).classList.add("on");
    $('.filter_mue').removeClass('on');
    $('.filterLi').removeClass('on');
    $('#' + menuId).addClass('on');
}

function HandleMenuSelect() {
    if ($('input:checkbox[name=filterLea]:not(:checked)').length > 0) {
        SelectMenu("li_FilterLea");
    } else {
        SelectMenu("li_ShowAll");
    }
}

function changeOddsType() {
    var tds = document.getElementsByClassName("odds1");
    for (var i = 0; i < tds.length; i++) {
        var td = tds[i];
        var divs = td.getElementsByTagName("div");
        var h = divs[0].getAttribute("data-o");
        var p = divs[1].getAttribute("data-o");
        var g = divs[2].getAttribute("data-o");
        if (h == undefined || h == null || h == "" || p == undefined || p == null || p == "" || g == undefined || g == null || g == "") continue;
        var pl = oTool.getPL(_oddsType, h, p, g);
        divs[0].innerText = pl[0];
        //divs[1].innerText = pl[1];
        divs[2].innerText = pl[2];
    }
    tds = document.getElementsByClassName("odds2");
    for (var i = 0; i < tds.length; i++) {
        var td = tds[i];
        var divs = td.getElementsByTagName("div");
        var h = divs[0].getAttribute("data-o");
        var g = divs[1].getAttribute("data-o");

        divs[0].innerText = h ? oTool.changePL(_oddsType, h, true) : "";
        divs[1].innerText = g ? oTool.changePL(_oddsType, g, true) : ""
    }

    tds = document.getElementsByClassName("odds3");
    for (var i = 0; i < tds.length; i++) {
        var td = tds[i];
        var divs = td.getElementsByTagName("div");
        var h = divs[0].getAttribute("data-o");
        //var p = divs[1].getAttribute("data-o");
        var g = divs[2].getAttribute("data-o");
        if (h == undefined || h == null || h == "" || p == undefined || p == null || p == "" || g == undefined || g == null || g == "") continue;
        var pl = oTool.getPL(_oddsType, h, p, g);
        divs[0].innerText = pl[0];
        divs[1].innerText = pl[1];
        divs[2].innerText = pl[2];
    }
} 

function changeTimeZone(value) {
    var timeData = document.getElementsByName("timeData");
    for (var i = 0; i < timeData.length; i++) {
        var t = timeData[i];
        var tData = t.getAttribute("data-t");
        if (!tData) continue;
        var newT = ToLocalTime(parseInt(tData));
        t.innerHTML = timeToText(newT, 16) + "<br/>" + timeToText(newT, 4);
    }
}


onOrderKindChanged();
window.setTimeout("LoadData()", 50);
window.setTimeout("LoadData()", 3600 * 1000);

window.setTimeout("getxml()", 4000);
window.setTimeout("getoddsxml()", 4000);