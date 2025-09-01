var filter = { state: 0, onlyNba: false, league: new Array() }; //用于确定筛选
var TnFilterKey = "TennisFilterKey";
var TnFilterTypeKey = "TennisFilterTypeKey";
function FilterSclass(sclassid) {
    var noData = true;
    for (var j = 0; j < matchcount; j++) {
        var matchElement = document.getElementById("table_" + matchdata[j][0]);
        if (matchElement) {
            if (matchdata[j][1] == sclassid) {
                matchElement.style.display = "";
                noData = false;
            } else {
                matchElement.style.display = "none";
            }
        }
    }
    $(".leagueTable").hide();
    $(".leagueTable[sclass=" + sclassid + "]").show();
    if (noData) alert("No Matches Available.");

}

function MakeSclass(leaguesMap) {
    if (leaguesMap == null || leaguesMap.size() == 0) return;
    var leaguehtml = "<ul>";
    var ids = leaguesMap.keySet();
    var names = leaguesMap.values();
    for (var i = 0; i < leaguesMap.size(); i++) {
        var isChecked = true;
        if (hidden_LeagueId.indexOf("_" + ids[i] + "_") != -1) {
            isChecked = false;
        }
        leaguehtml += "<li id='leaguesContent_" + i + "' ><input " + (isChecked ? "checked" : "") + " type='checkbox' id='checkboxleague_" + ids[i] + "' value='" + names[i] + "' name='filterLea'><label style='cursor:pointer' for='checkboxleague_" + ids[i] + "'>" + names[i] + "</label></li>";
    }
    leaguehtml += "<ul>";
    document.getElementById("myleague2").innerHTML = leaguehtml;
}

function SelectOtherLeague() {
    var hh = 0;
    for (var i = 0; i < sclasscount; i++) {
        var obj = document.getElementById("checkboxleague_" + i);
        obj.checked = !obj.checked;
        if (obj.checked) {
            $('[sclass="' + i + '"]').show();
            for (var j = 0; j < matchcount; j++) {
                if (matchdata[j][1] == i) {
                    document.getElementById("table_" + matchdata[j][0]).style.display = "";
                }
            }
        }
        else {
            $('[sclass="' + i + '"]').hide();
            for (var j = 0; j < matchcount; j++) {
                if (matchdata[j][1] == i) {
                    document.getElementById("table_" + matchdata[j][0]).style.display = "none";
                    hh = hh + 1;
                }
            }
        }
    }
    document.getElementById("hiddencount").innerHTML = hh;
}


function DoFilter() {
    //清空旧选择
    filter.league = new Array();

    //根据页面进行过滤筛选
    filter.state = $('input[name="selectType"]:checked').val();
    $('input:checkbox[name=filterLea]:not(:checked)').each(function () {
        filter.league.push($(this).val());
    });

    var state = filter.state;
    var league = filter.league;
    var hh = 0;

    for (var j = 0; j < matchcount; j++) {
        var isShow = true;
        var match = matchdata[j];
        //状态过滤
        if (state == 1 && parseInt(match[21]) <= 0 || state == 2 && parseInt(match[21]) != -1 || state == 3 && parseInt(match[21]) != 0) isShow = false;
        //联赛过滤
        else if (league != null && league.length > 0) {
            var mName = match[3].toString().replace("'", "^") + " - " + match[2];;
            for (var k = 0; k < league.length; k++) {
                if (unescape(league[k]) == unescape(mName)) {
                    isShow = false;
                    break;
                }
            }
        }
        var matchElement = document.getElementById("table_" + match[0]);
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
    InitTipsNum();
    SetFilterCookie(1);
}

function SelectOthers() {
    for (var i = 0; i <= sclasscount; i++) {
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
                $("input:checkbox[name='filterLea'][value='" + filter.league[i] + "']").prop("checked", false);
            }
        }
    }
}

//按当前赛事显隐去掉标题栏
function HandleTitle() {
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
}

//选择赛事状态时隐藏没有的联赛或国家
function HideByState(type) {
    if (type == 0) {
        $('[id^=leaguesContent_]').show();
        return;
    }
    var filterState = "";
    $('[id^=leaguesContent_]').hide();
    filterState = $('input[name="selectType"]:checked').val();
    for (var i = 0; i < matchcount; i++) {
        //状态过滤
        if (filterState == 0 || filterState == 1 && parseInt(matchdata[i][21]) > 0 || filterState == 2 && parseInt(matchdata[i][21]) == -1 || filterState == 3 && parseInt(matchdata[i][21]) == 0) {
            var leaIndex = $("#table_" + matchdata[i][0]).attr("leaindex");
            if (leaIndex != null && leaIndex != "") {
                $('#leaguesContent_' + leaIndex).show();
            }
        }
    }
}

//清除筛选缓存
function ClearAllFilter() {
    sessionStorage.removeItem(TnFilterTypeKey);
    sessionStorage.removeItem(TnFilterKey);
}

//设置缓存
function SetFilterCookie(filterType) {
    if (filterType > 0) {
        sessionStorage.setItem(TnFilterTypeKey, filterType);
        sessionStorage.setItem(TnFilterKey, JSON.stringify(filter));
    }
}

function InitFilterByCookie() {
    if ((sessionStorage.getItem(TnFilterTypeKey) != "" && sessionStorage.getItem(TnFilterTypeKey) != 0) && sessionStorage.getItem(TnFilterKey) != null && sessionStorage.getItem(TnFilterKey) != "") {
        filter = JSON.parse(unescape(sessionStorage.getItem(TnFilterKey)));
        var filterType = parseInt(sessionStorage.getItem(TnFilterTypeKey));
        if (filterType > 0) {
            if (filterType == 1) {
                //按照缓存恢复选项
                SelectReset(filterType);
                //按照选项重新过滤
                //CountFilter(filterType);
                DoFilter(filterType);
                if (document.getElementById("li_FilterLea") && typeof (SelectMenu) == "function") {
                    SelectMenu("li_FilterLea");
                }
            } 
        }
    }
}