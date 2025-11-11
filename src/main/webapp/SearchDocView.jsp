<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Tìm kiếm tài liệu</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f8ff;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .container {
            background-color: #fff;
            padding: 30px 50px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            width: 600px;
            text-align: center;
        }

        h2 {
            color: #002b80;
            margin-bottom: 25px;
        }

        form {
            margin-bottom: 25px;
        }

        label {
            font-weight: bold;
            margin-right: 10px;
        }

        input[type="text"] {
            padding: 6px;
            width: 200px;
            border-radius: 5px;
            border: 1px solid #ccc;
        }

        button {
            background-color: #4d8bf2;
            color: white;
            border: none;
            padding: 6px 15px;
            border-radius: 5px;
            cursor: pointer;
        }

        button:hover {
            background-color: #2f6be0;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }

        th, td {
            border: 1px solid #ccc;
            padding: 8px;
            text-align: center;
        }

        th {
            background-color: #e8f0ff;
        }

        td:nth-child(5) {
            background-color: #cde0ff;
        }

        .back-btn {
            margin-top: 20px;
            background-color: #8cbcff;
        }

        .back-btn:hover {
            background-color: #5d99f5;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Tìm kiếm tài liệu</h2>

    <!-- Form tìm kiếm -->
    <form action="searchDoc" method="get">
        <label for="keyword">Nhập tên :</label>
        <input type="text" id="keyword" name="keyword" placeholder="Nhập tên tài liệu..." value="${param.keyword}">
        <button type="submit">Tìm kiếm</button>
    </form>

    <c:choose>

        <c:when test="${listDocument == null}">
            <p style="color: gray;">Vui lòng nhập tên tài liệu để tìm kiếm.</p>
        </c:when>

        <c:when test="${empty listDocument}">
            <p style="color: red; text-align: left;">Không có tài liệu phù hợp.</p>
        </c:when>
        <c:otherwise>
            <h3 style="text-align:left;">Danh sách tài liệu:</h3>
            <table border="1">
                <tr>
                    <th>STT</th>
                    <th>Mã tài liệu</th>
                    <th>Tên tài liệu</th>
                    <th>Nhà xuất bản</th>
                    <th>Xem chi tiết</th>
                </tr>
                <c:forEach var="doc" items="${listDocument}" varStatus="loop">
                    <tr>
                        <td>${loop.index + 1}</td>
                        <td>${doc.id}</td>
                        <td>${doc.name}</td>
                        <td>${doc.publisher}</td>
                        <td><a href="detailDoc?id=${doc.id}">Chọn</a></td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

    <form action="ReaderMenuView.jsp" method="get">
        <button type="submit" class="back-btn">Quay lại</button>
    </form>
</div>
</body>
</html>
