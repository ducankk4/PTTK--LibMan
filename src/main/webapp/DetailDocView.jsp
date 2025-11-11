<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chi tiết tài liệu</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f7fa;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .container {
            background-color: #fff;
            border: 2px solid #ccc;
            border-radius: 10px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
            padding: 30px;
            width: 400px;
            text-align: center;
        }

        h2 {
            color: #0078d7;
            margin-bottom: 20px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 20px;
        }

        td, th {
            border: 1px solid #999;
            padding: 8px;
            text-align: left;
        }

        td:first-child {
            font-weight: bold;
            width: 40%;
        }

        .btn-back {
            background-color: #0078d7;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 8px;
            cursor: pointer;
            font-size: 15px;
            transition: 0.3s;
        }

        .btn-back:hover {
            background-color: #005fa3;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Chi tiết tài liệu</h2>

    <table>
        <tr>
            <td>Mã tài liệu</td>
            <td>${document.id}</td>
        </tr>
        <tr>
            <td>Tên tài liệu</td>
            <td>${document.name}</td>
        </tr>
        <tr>
            <td>Tác giả</td>
            <td>${document.author}</td>
        </tr>
        <tr>
            <td>Nhà xuất bản</td>
            <td>${document.publisher}</td>
        </tr>
        <tr>
            <td>Số lượng</td>
            <td>${document.number}</td>
        </tr>
        <tr>
            <td>Thể loại</td>
            <td>${document.type}</td>
        </tr>
        <tr>
            <td>Giá</td>
            <td>${document.price}</td>
        </tr>
        <tr>
            <td>Năm xuất bản</td>
            <td>${document.publishDate}</td>
        </tr>
    </table>

    <form action="searchDoc" method="get">
        <button type="submit" class="btn-back">Quay lại</button>
    </form>
</div>
</body>
</html>
