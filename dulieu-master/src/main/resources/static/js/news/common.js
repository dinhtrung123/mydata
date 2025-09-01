function showsoccerrank(kind) {
    for (var i = 1; i < 5; i++) {
        document.getElementById("soccer_" + i).style.display = "none";
        document.getElementById("li_" + i).className = "";
    }
    document.getElementById("soccer_" + kind).style.display = "block";
    document.getElementById("li_" + kind).className = "nks";
}

function shownbarank(kind) {
    for (var i = 1; i <= 2; i++) {
        document.getElementById("nba_" + i).style.display = "none";
        document.getElementById("li_nba" + i).className = "";
    }
    document.getElementById("nba_" + kind).style.display = "block";
    document.getElementById("li_nba" + kind).className = "nks";
}

function showBaseballRank(kind, sub) {
    for (var i = 1; i <= 3; i++) {
        document.getElementById("baseball_" + i).style.display = "none";
        document.getElementById("li_baseball" + i).className = "";
    }
    document.getElementById("baseball_" + kind).style.display = "block";
    document.getElementById("li_baseball" + kind).className = "nks";

    if (sub > 0) {
        for (var j = 1; j <= 2; j++) {
            document.getElementById("baseball_" + kind + "_" + j).style.display = "none";
            document.getElementById("li_baseball" + kind + "_sub" + j).className = "";
        }
        document.getElementById("baseball_" + kind + "_" + sub).style.display = "block";
        document.getElementById("li_baseball" + kind + "_sub" + sub).className = "nks";
    }
}
