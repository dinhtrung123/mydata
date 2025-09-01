function SearchBasketball(obj, hm) {
    if (obj.value != "" && obj.value != _locModel.T.T_SearchTips) {
        MM_showHideLayers('div_search', '', 'show');
        document.getElementById("div_search").innerHTML = "";
        var varcount = 0;
        for (var i = 0; i < searchArray.length; i++) {
            if (varcount > 9)
                break;
            if (checkMatchSearch(searchArray[i], obj.value)) {
                document.getElementById("div_search").style.display = "block";
                document.getElementById("div_search").innerHTML += "  " + searchArray[i] + "<br />";
                varcount += 1;
            }
        }
        document.getElementById("div_search").innerHTML = "<div class=\"sotit\"><span class=\"cc\"><a style=\"cursor:pointer;\" onClick=\"MM_showHideLayers('div_search','','hide')\"></a></span><font class=red>" + varcount + "</font> " + _locModel.T.T_SearchFound + "</div>" + document.getElementById("div_search").innerHTML;
    }
    else if (hm) {
        ShowNewsHotMatches(obj);
    }
}