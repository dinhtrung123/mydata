var filter = { state: 0, onlyNba: false, league: new Array() }; //用于确定筛选
//var FbMatchTimeKey = "BasketBallMatchTimeKey";
var BkFilterKey = "BasketBallFilterKey";
var minMatchTime = 0;
var isFromSch = false;

function InitConfig() {
    if (typeof (isResult) != "undefined" && isResult) {
        BkFilterKey = "BasketBallFilterKey_R";
    }
    if (typeof (isSchedule) != "undefined" && isSchedule) {
        isFromSch = true;
        BkFilterKey = "BasketBallFilterKey_2";
    }
}

function MakeSclassWithSorting(leaguesMap) {
    InitConfig();
    if (leaguesMap == null || leaguesMap.size() == 0) return;
    var filterGroups = new Array();
    for (var i = 65; i < 91; i++) {
        filterGroups.push({ name: String.fromCharCode(i), items: new Array() });
    }
    filterGroups.push({ name: "*", items: new Array() });
    var ids = leaguesMap.keySet();
    var names = leaguesMap.values();
    for (var i = 0; i < leaguesMap.size(); i++) {
        var isChecked = true;
        if (hidden_LeagueId.indexOf("_" + ids[i] + "_") != -1) {
            isChecked = false;
        }

        var fGroup = getFilterGroup(filterGroups, names[i]);
        fGroup.items.push({ idx: i, name: names[i], lid: ids[i], isChecked: isChecked });
    }

    var fg_idx = 0;
    var leaguehtml = new Array();
    for (var i = 0; i < filterGroups.length; i++) {
        var fGroup = filterGroups[i];
        if (fGroup.items.length == 0) continue;
        fg_idx++;
        leaguehtml.push("<div class='fg_Title' id='fG_" + fg_idx + "'>" + fGroup.name + "</div>");
        leaguehtml.push("<ul id='fGu_" + fg_idx + "' name='fG_" + fg_idx + "'>");
        for (var j = 0; j < fGroup.items.length; j++) {
            var fItem = fGroup.items[j];
            leaguehtml += "<li id='leaguesContent_" + j + "' title=\"" + fItem.name + "\"><input " + (fItem.isChecked ? "checked" : "") + " type=checkbox id='checkboxleague_" + j + "'  value='" + fItem.idx + "' name='filterLea'><label style='cursor:pointer' for='checkboxleague_" + j + "'>" + fItem.name + "</label></li>";
        }

        leaguehtml.push("</ul>");
    }

    document.getElementById("myleague2").innerHTML = leaguehtml.join("");
}

function MakeSclass(leaguesMap) {
    InitConfig();
    if (leaguesMap == null || leaguesMap.size() == 0) return;
    var leaguehtml = "<ul>";
    var ids = leaguesMap.keySet();
    var names = leaguesMap.values();
    for (var i = 0; i < leaguesMap.size(); i++) {
        var isChecked = true;
        if (hidden_LeagueId.indexOf("_" + ids[i] + "_") != -1) {
            isChecked = false;
        }
        leaguehtml += "<li id='leaguesContent_" + i + "' title=\"" + names[i] + "\" cid='" + ids[i]+"'><input " + (isChecked ? "checked" : "") + " type=checkbox id='checkboxleague_" + i + "'  value='" + ids[i] + "' name='filterLea'><label style='cursor:pointer' for='checkboxleague_" + i + "'>" + names[i] + "</label></li>";
        //leaguehtml += "<li style='float:left;width:48%;' title=\"" + names[i] + "\">&nbsp;&nbsp;<label style='cursor:hand' for='checkboxleague_" + i + "'><input " + (isChecked ? "checked" : "") + "  type=checkbox id='checkboxleague_" + i + "' value='" + ids[i] + "' name='filterLea'>&nbsp;" + names[i] + "</label></li>";
    }
    leaguehtml += "<ul>";
    document.getElementById("myleague2").innerHTML = leaguehtml;
}

function DoFilter() {
    //清空旧选择
    filter.league = new Array();

    //if ($('input:checkbox[name=filterLea]:checked').length == 0) {
    //    alert('Mohon maaf, Setidaknya anda perlu pilih satu liga/negara.');
    //    return;
    //}

    //根据页面进行过滤筛选
    filter.state = $('input[name="selectType"]:checked').val();
    $('input:checkbox[name=filterLea]:not(:checked)').each(function () {
        filter.league.push($(this).val());
    });
    filter.onlyNba = $('#li_Simply').hasClass("on");

    var state = filter.state;
    var onNba = filter.onlyNba
    var league = filter.league;
    var hh = 0;

    for (var j = 0; j < matchcount; j++) {
        var isShow = true;
        var match = matchdata[j];
        //NBA筛选过滤
        if (onNba && match[1] != 'NBA') isShow = false;
        //状态过滤
        else if (state == 1 && parseInt(matchdata[j][5]) <= 0 || state == 2 && parseInt(matchdata[j][5]) != -1 || state == 3 && parseInt(matchdata[j][5]) != 0) isShow = false;
        //联赛过滤
        else if (league != null && league.length > 0) {
            var mName = getLeagueId(matchdata[j][1], matchdata[j][33], matchdata[j][3]);
            for (var k = 0; k < league.length; k++) {
                if (unescape(league[k]) == unescape(mName)) {
                    isShow = false;
                    break;
                }
            }
        }
        var matchElement = document.getElementById("table_" + matchdata[j][0]);
        if (matchElement) {
            if (isShow) {
                matchElement.style.display = "";
            }
            else {
                matchElement.style.display = "none";
                hh = hh + 1;
            }
        }
    }
    document.getElementById("hiddencount").innerHTML = hh;
    HandleTitle();
    SetFilterCookie();
    InitTipsNum();
}

function SelectOthers() {
    for (var i = 0; i <= sclasscount; i++) {
        //if (Bf_simply_disp && B[i][4] == 0) continue;
        var obj = document.getElementById("checkboxleague_" + i);
        if (typeof (obj) == "undefined" || obj == null) continue;
        obj.checked = !obj.checked;
    }
}

function SelectAll() {
    var i, inputs;
    inputs = document.getElementById("myleague2").getElementsByTagName("input");

    for (var i = 0; i < inputs.length; i++)
        inputs[i].checked = true;
}

// 点取消后按原来的筛选恢复选择
function SelectReset() {
    SelectAll();
    if (filter != null) {
        $("input:radio[name='selectType'][value='" + filter.state + "']").prop("checked", true);
        if (filter.league != null && filter.league.length > 0) {
            for (var i = 0; i < filter.league.length; i++) {
                if ($("input:checkbox[name='filterLea'][value='" + filter.league[i] + "']").length > 0)
                $("input:checkbox[name='filterLea'][value='" + filter.league[i] + "']").prop("checked", false);
            }
        }
        //按需求已去除状态栏
        //HideByState(1);
    }
}

//清除筛选缓存
function ClearAllFilter() {
    //writeCookie(BkFilterKey, "");
    sessionStorage.removeItem(BkFilterKey);
}

//设置缓存
function SetFilterCookie() {
    sessionStorage.setItem(BkFilterKey, JSON.stringify(filter));
    //if (minMatchTime > 0) {
    //    writeCookie(FbMatchTimeKey, minMatchTime);
    //    writeCookie(BkFilterKey, JSON.stringify(filter));
    //}
}

//选择赛事状态时隐藏没有的联赛或国家
function HideByState(type) {
    if (isFromSch) return;
    if (type == 0) {
        $('[id^=leaguesContent_]').show();
        return;
    }
    var filterState = "";       
    $('[id^=leaguesContent_]').hide();
    filterState = $('input[name="selectType"]:checked').val();

    for (var i = 0; i < matchcount; i++) {
        //状态过滤
        if (filterState ==0 || filterState == 1 && parseInt(matchdata[i][5]) > 0 || filterState == 2 &&  parseInt(matchdata[i][5]) == -1 || filterState == 3 && parseInt(matchdata[i][5]) == 0) {
            var mName = getLeagueId(matchdata[i][1], matchdata[i][33], matchdata[i][3]);
            $("li[cid='" + mName + "']").show();
        }
    }
}


function InitFilterByCookie() {
    if (sessionStorage.getItem(BkFilterKey) != null && sessionStorage.getItem(BkFilterKey) != "") {
        filter = JSON.parse(unescape(sessionStorage.getItem(BkFilterKey)));
        if (filter != null && filter != "") {
            //按照缓存恢复选项
            SelectReset();
            //按照选项重新过滤
            //CountFilter(filterType);
            DoFilter();
            SelectMenu("li_FilterLea");
        }
    }
    //if (getCookie(BkFilterKey) != null && getCookie(BkFilterKey) != "") {
    //    filter = JSON.parse(unescape(getCookie(BkFilterKey)));
    //    if (filter != null && filter != "") {
    //        //按照缓存恢复选项
    //        SelectReset();
    //        //按照选项重新过滤
    //        //CountFilter(filterType);
    //        DoFilter();
    //        SelectMenu("li_FilterLea");
    //    }
    //}
}