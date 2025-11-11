<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Thêm mới tài liệu</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            padding: 20px;
        }
        .container {
            max-width: 500px;
            margin: auto;
            background: white;
            padding: 30px;
            border: 1px solid #ccc;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            border-radius: 8px;
        }
        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }
        .form-group {
            margin-bottom: 15px;
            display: flex;
            align-items: center;
        }
        label {
            width: 120px;
            font-weight: bold;
            margin-right: 10px;
            text-align: right;
        }
        input[type="text"],
        input[type="number"] {
            width: 250px;
            padding: 8px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
        }
        .buttons {
            display: flex;
            justify-content: space-between;
            margin-top: 20px;
        }
        button {
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 14px;
            font-weight: bold;
        }
        .btn-back {
            background-color: #007bff;
            color: white;
        }
        .btn-add {
            background-color: #007bff;
            color: white;
        }
        button:hover {
            opacity: 0.9;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Thêm mới tài liệu</h2>

    <form action="addDoc" method="post">
        <div class="form-group">
            <label for="name">Tên tài liệu</label>
            <input type="text" id="name" name="name" required />
        </div>

        <div class="form-group">
            <label for="author">Tác giả</label>
            <input type="text" id="author" name="author" required />
        </div>

        <div class="form-group">
            <label for="publisher">Nhà xuất bản</label>
            <input type="text" id="publisher" name="publisher" required />
        </div>

        <div class="form-group">
            <label for="publishDate">Ngày xuất bản</label>
            <input type="date" id="publishDate" name="publishDate" required />
        </div>

        <div class="form-group">
            <label for="type">Thể loại</label>
            <input type="text" id="type" name="type" required />
        </div>

        <div class="form-group">
            <label for="price">Giá (VNĐ)</label>
            <input type="number" id="price" name="price" min="0" step="0.01" required />
        </div>

        <div class="form-group">
            <label for="number">Số lượng</label>
            <input type="number" id="number" name="number" min="0" required />
        </div>

        <div class="buttons">
            <button type="button" class="btn-back" onclick="window.history.back();">Quay lại</button>
            <button type="submit" class="btn-add">Thêm</button>
        </div>
    </form>
</div>

</body>
</html>