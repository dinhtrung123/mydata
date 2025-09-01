//var webTail = getWebTail();
//添加点击数
function AddHim() {
    if (typeof (articleID) == "undefined") return;
    var oXmlHttp = zXmlHttp.createRequest();
    oXmlHttp.open("get", "/AjaxCenter/NewsAjax.aspx?id=" + articleID + "&type=0", true);
    oXmlHttp.send(null);
}
LoadHead(1,10);
LoadRightData();
LoadFoot();
AddHim();
CheckWebTail();