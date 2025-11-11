<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Tìm kiếm nhà cung cấp</title>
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
            width: 700px;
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
            width: 220px;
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

        td:nth-child(6) {
            background-color: #cde0ff;
        }

        .back-btn {
            margin-top: 20px;
            background-color: #5d99f5;
        }

        .back-btn:hover {
            background-color: #5d99f5;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Tìm kiếm nhà cung cấp</h2>
    <c:if test="${not empty state}">
        <div id="modalOverlay" style="position:fixed; top:0; left:0; width:100%; height:100%; background-color:rgba(0,0,0,0.5); display:flex; justify-content:center; align-items:center; z-index:1000;">
            <div style="background-color:#d4edda; color:#638a95; padding:20px 30px; border-radius:8px; text-align:center; min-width:300px;">
                <p style="font-weight:bold;">${state}</p>
                <button onclick="document.getElementById('modalOverlay').style.display='none'"
                        style="margin-top:15px; padding:6px 15px; border:none; border-radius:5px; background-color:#4d8bf2; color:white; cursor:pointer;">
                    OK
                </button>
            </div>
        </div>
    </c:if>


    <!-- Form tìm kiếm -->
    <form action="searchSuplier" method="get">
        <label for="keyword">Nhập tên :</label>
        <input type="text" id="suplName" name="suplName" placeholder="Nhập tên nhà cung cấp..." value="${param.suplName}">
        <button type="submit">Tìm kiếm</button>
    </form>

    <c:choose>
        <c:when test="${listSuplier == null}">
            <p style="color: gray;">Vui lòng nhập tên nhà cung cấp để tìm kiếm.</p>
        </c:when>
        <c:when test="${listSuplier.isEmpty()}">
            <p style="color: gray;">Không tìm thấy nhà cung cấp.</p>
        </c:when>
        <c:otherwise>
            <h3 style="text-align:left;">Danh sách nhà cung cấp:</h3>
            <table border="1">
                <tr>
                    <th>STT</th>
                    <th>Mã </th>
                    <th>Tên nhà cung cấp</th>
                    <th>Liên hệ</th>
                    <th>Nhập tài liệu</th>
                </tr>
                <c:forEach var="s" items="${listSuplier}" varStatus="loop">
                    <tr>
                        <td>${loop.index + 1}</td>
                        <td>${s.id}</td>
                        <td>${s.name}</td>
                        <td>${s.phone}</td>
                        <td><a href="docImport?action=null&idSupl=${s.id}"
                        >Chọn</a></td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

    <!-- Container chứa 2 nút -->
    <div style="margin-top:20px; display:flex; justify-content:center; gap:10px;">
        <form action="addSuplier" method="get">
            <button type="submit"
                    style="padding:6px 15px; border:none; border-radius:5px; background-color:#4d8bf2; color:white; cursor:pointer;">
                Thêm mới
            </button>
        </form>

        <form action="LibrarianMenuView.jsp" method="get">
            <button type="submit"
                    style="padding:6px 15px; border:none; border-radius:5px; background-color:#4d8bf2; color:white; cursor:pointer;">
                Quay lại
            </button>
        </form>
    </div>

</div>
</body>
</html>
