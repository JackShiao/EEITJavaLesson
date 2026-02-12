var express = require("express");
var app = express();
app.listen(3000);
console.log("連線成功");
console.log("「Ctrl + C」可結束伺服器程式.");

app.use(express.static("public"));

// app.get("/getData", function (req, res) {
//     res.send(' {"id": 3, "qty": 100 } ')
// })
