const fs=require('fs')
// 异步读取
// 第一个参数是读取的文件名
// 第二个参数是回调函数
//其中err是读取失败返回，data是读取成功返回
fs.readFile('./f1.md', function (err, data) {
    if (err) {
        return console.error(err);
    }
    console.log("异步读取f1: " + data.toString());
 });

 fs.readFile('./f2.md', function (err, data) {
    if (err) {
        return console.error(err);
    }
    console.log("异步读取f2: " + data.toString());
 });

 fs.readFile('./f3.md', function (err, data) {
    if (err) {
        return console.error(err);
    }
    console.log("异步读取f3: " + data.toString());
 });