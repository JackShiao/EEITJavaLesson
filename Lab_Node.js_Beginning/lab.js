// 讀寫檔案
// var fs = require("fs");
// console.log("Starting...");

// var dataList = [
//     {"todoTableId": 1, "title": "Job A", "isComplete": 0},
//     {"todoTableId": 2, "title": "Job B", "isComplete": 1},
//     {"todoTableId": 3, "title": "Job C", "isComplete": 0}
// ]
// var s = JSON.stringify( dataList );

// var dataList2 = JSON.parse( s );

// fs.writeFile("./lab.json",
//     s,
//     function (error) {
//         if (error) {
//             console.log(error);
//         }
//         else {
//             console.log("已建立檔案.");
//         }
//     }
// );
// console.log("Finish Flag.");

// 創建伺服器
// var http = require("http");
// var fs = require("fs");
// console.log("Starting...");
// var host = "127.0.0.1";
// var port = 80;
// var server = http.createServer( function (request, response) {
//     console.log("Got a request: " + request.url);
//     fs.readFile("." + request.url, function (error, data) {
//         if (error) {
//             response.writeHead(404, {"Content-type": "text/plain"});
//             response.end();
//         } else {
//             // response.writeHead(200, {"Content-type": "text/plain"});
//             // response.writeHead(200, {"Content-type": "text/html"});
//             response.writeHead(200, {"Content-type": "application/xml"});
//             response.end(data);
//         }
//     });
// });

// server.listen(port, host, function () {
//     console.log("Listening...");
// });


var express = require("express");
var app = express();
app.listen(80);

app.use(function (request, res, next) {
    request.lab = Data();
    next();
})

app.get("/", function (request, resonse) {
    resonse.send("Home page: " + request.lab);
})