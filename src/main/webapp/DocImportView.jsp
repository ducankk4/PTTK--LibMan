<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nhập tài liệu</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f8ff;
            display: flex;
            justify-content: center;
            align-items: flex-start;
            padding: 30px;
        }
        .container {
            background-color: #fff;
            padding: 30px 50px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            width: 700px;
        }
        h2 {
            text-align: center;
            color: #002b80;
            margin-bottom: 20px;
        }
        form {
            text-align: center;
            margin-bottom: 20px;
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
        a.btn {
            background-color: #4d8bf2;
            color: white;
            text-decoration: none;
            padding: 4px 10px;
            border-radius: 4px;
        }
        a.btn:hover {
            background-color: #2f6be0;
        }
        .bottom-buttons {
            display: flex;
            justify-content: space-between;
            margin-top: 25px;
        }
        .btn-gray {
            background-color: #8cbcff;
        }
        .btn-gray:hover {
            background-color: #5d99f5;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Nhập tài liệu từ nhà cung cấp: ${suplier.getName()}</h2>


    <!-- Form tìm kiếm nhà tai lieu -->
    <form action="docImport" method="get">
        <input type="hidden" name="action" value="search">
        <label for="idDocSearch">Nhập mã:</label>
        <input type="text" id="idDocSearch" name="idDocSearch" placeholder="Nhập mã tài liệu ..."
               value="${param.idDocSearch}">
        <button type="submit">Tìm kiếm</button>
    </form>

    <!-- Hiển thị phần tài liệu tìm thấy nếu có -->
    <c:if test="${not empty doc}">
        <h3>Tài liệu tìm thấy:</h3>
        <form action="docImport" method="get">
            <input type="hidden" name="action" value="import">
            <input type="hidden" name="idDocImport" value="${doc.id}">
            <table>
                <tr>
                    <th>Mã tài liệu</th>
                    <th>Tên tài liệu</th>
                    <th>Số lượng</th>
                    <th>Đơn giá(VND)</th>
                    <th>Nhập</th>
                </tr>
                <tr>
                    <td>${doc.id}</td>
                    <td>${doc.name}</td>
                    <td>
                        <input type="number" name="number" min="1"
                               value="${number != null ? number : 1}"
                               style="width: 70px; text-align: center;">
                    </td>
                    <td>
                        <input type="number" name="price" min="0"
                               value="${price != null ? price : 0}"
                               style="width: 100px; text-align: right;">
                    </td>

                    <td>
                        <button type="submit" class="btn">Chọn</button>
                    </td>
                </tr>
            </table>
        </form>
    </c:if>
    <c:if test="${stateDoc == 'No'}">
        <p style="color: gray; font-weight: bold;">Không tìm thấy tài liệu phù hợp.</p>
    </c:if>

    <!-- Hiển thị danh sách nhập từ nhà cung cấp nếu đã có -->
    <c:if test="${not empty listInvDetail}">
        <h3>Danh sách nhập: </h3>
        <table>
            <tr>
                <th>STT</th>
                <th>Mã tài liệu</th>
                <th>Số lượng</th>
                <th>Đơn giá(VND)</th>
                <th>Tùy chọn</th>
            </tr>

            <c:forEach var="imp" items="${listInvDetail}" varStatus="loop">
                <tr>
                    <td>${loop.index + 1}</td>
                    <td>${imp.documentId}</td>
                    <td>${imp.number}</td>
                    <td>${imp.price}</td>
                    <td>
                        <a href="docImport?action=remove&idDocRemove=${imp.documentId}"
                           class="btn"
                           onclick="return confirm('Bạn có chắc chắn muốn xóa tài liệu này không?');">
                            Xóa
                        </a>
                    </td>

                </tr>
            </c:forEach>
        </table>

    </c:if>



        <div style="margin-top:20px; display:flex; justify-content:center; gap:10px;">
            <form action="addDoc" method="get">
                <button type="submit"
                        style="padding:6px 15px; border:none; border-radius:5px; background-color:#4d8bf2; color:white; cursor:pointer;">
                    Thêm mới tài liệu
                </button>
            </form>

            <form action="LibrarianMenuView.jsp" method="get">
                <button type="submit"
                        style="padding:6px 15px; border:none; border-radius:5px; background-color:#4d8bf2; color:white; cursor:pointer;">
                    Quay lại
                </button>
            </form>
            <c:if test="${not empty listInvDetail}">
                <form action="checkout" method="get">
                    <button type="submit"
                            style="padding:6px 15px; border:none; border-radius:5px; background-color:#4d8bf2; color:white; cursor:pointer;">
                        In hóa đơn
                    </button>
                </form>
            </c:if>
    </div>
</div>
</body>
</html>
