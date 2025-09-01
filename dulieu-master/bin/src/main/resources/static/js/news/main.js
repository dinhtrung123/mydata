var PageData = {
    selLeague: 0,
    selAuthor: 0,
    sPageIndex: 0,
    clear: function () {
        this.selAuthor = this.selLeague = 0;
        $("#cbbLeague").val(0);
        $(".authorsBtn").attr("class", "authorsBtn")[0].setAttribute("class", "authorsBtn on");
    }
};

function loadMore() {
    if (PageData.sPageIndex >= 2) return;
    var idxArr = (PageData.sPageIndex == 0) ? [50, 100] : [100, 150];

    for (var i = idxArr[0]; i < idxArr[1]; i++) {
        var liObj = $("#newsLi_" + i);
        if (liObj.length > 0) {
            if (liObj.attr("imgPath") !== "") {
                liObj.find(".img img").attr("src", liObj.attr("imgPath"));
                liObj.attr("imgPath", "");
            }
            liObj.show();
        }
    }

    PageData.sPageIndex++;

    if (PageData.sPageIndex == 2) {
        $("#downLoadData").hide();
        $(".pagnav").show();
    }
}

function filterBySclass(val) {
    PageData.selLeague = parseInt(val);
    onFilter();
}

function filterByAuthor(idx) {
    PageData.selAuthor = idx;
    if (idx == 0) PageData.clear();
    else {
        $(".authorsBtn").attr("class", "authorsBtn")[idx].setAttribute("class", "authorsBtn on");
    }

    onFilter();
}

function onFilter() {
    $("#ulList2 li").remove();

    if (PageData.selLeague != 0 || PageData.selAuthor != 0) {
        var liObjs = $("#ulList1 li");
        var showNum = 0;
        for (var i = 0; i < liObjs.length; i++) {
            var oItem = liObjs[i];
            var isShow = true;
            if (PageData.selAuthor != 0) { isShow = (oItem.getAttribute("authorIdx") == PageData.selAuthor); }
            if (PageData.selLeague != 0) { isShow = isShow && (oItem.getAttribute("sclassId") == PageData.selLeague); }

            if (isShow) {
                var clo = $(oItem).clone();
                if (clo.attr("imgPath") !== "") {
                    clo.find(".img img").attr("src", clo.attr("imgPath"));
                    clo.attr("imgPath", "");
                }
                clo.show();
                $("#ulList2").append(clo);
                showNum++;
            }
        }
        if (showNum == 0) {
            $("#ulList2").append("<li style='line-height: 30px; color: red;'>No expert tips now!</li>");
        }

        $("#ulList2").show();
        $("#ulList1").hide();
        $(".pagnav").hide();
        $("#downLoadData").hide();
    }
    else {
        $("#ulList1").show();
        $("#ulList2").hide();

        if (PageData.sPageIndex < 2) {
            $("#downLoadData").show();
        }
        else {
            $(".pagnav").show();
        }
    }
}

function search() {
    var varsearch = document.getElementById("txtsearch").value;
    if (varsearch != null && varsearch != "" && varsearch != _locModel.T.T_SearchTips) {
        $("#ulList2 li").remove();
        PageData.clear();
        var liObjs = $("#ulList1 li");
        for (var i = 0; i < liObjs.length; i++) {
            var oItem = liObjs[i];
            var isShow = checkMatchSearch(oItem.innerHTML, varsearch);
            if (isShow) $("#ulList2").append($(oItem).clone());
        }
        $("#ulList2").show();
        $("#ulList1").hide();
        $("#downLoadData").hide();

        return;
    }
    else {
        $("#ulList1").show();
        $("#ulList2").hide();

        if (PageData.sPageIndex < 2) {
            $("#downLoadData").show();
        }
        else {
            $(".pagnav").show();
        }
    }
}

function checkMatchSearch(mainString, searchKey) {
    if (mainString == undefined) return false;
    var regex = new RegExp(searchKey.replace(/[\s\W]/g, ""), "i");

    return (regex.test(mainString.replace(/[\s\W]/g, "")));
}

function ofocus(obj) {
    if (obj.value == _locModel.T.T_SearchTips) {
        obj.value = '';
        obj.style.color = "#000";
    }
}
function oblur(obj) {
    if (obj.value == '') {
        obj.value = _locModel.T.T_SearchTips;
        obj.style.color = "#999";
    }
}

returnTop(1);