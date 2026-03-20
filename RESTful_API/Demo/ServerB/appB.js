var express = require("express");
var app = express();
app.listen(5000);
console.log("連線成功");
console.log("「Ctrl + C」可結束伺服器程式.");


// npm install cors
var cors = require("cors"); 
app.use(cors());  // access-control-allow-origin: *

app.get("/getData", function (req, res) {
    res.send(' {"id": 3, "qty": 200 } ')
})

// http://localhost:5000/getData