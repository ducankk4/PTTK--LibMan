<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.libsystem.model.InvoiceDetail" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hóa đơn nhập tài liệu</title>
    <style>
        body {
            font-family: "Segoe UI", Arial, sans-serif;
            background-color: #f9f9f9;
        }
        .invoice-container {
            width: 700px;
            margin: 40px auto;
            border: 2px solid #000;
            padding: 20px 30px;
            background-color: #fff;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        h2 {
            text-align: center;
            margin-bottom: 20px;
        }
        .info {
            margin-left: 20px;
            font-size: 16px;
            line-height: 1.6;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
            text-align: center;
        }
        th, td {
            border: 1px solid #000;
            padding: 8px;
        }
        th {
            background-color: #e6f0ff;
        }
        .total-row td {
            font-weight: bold;
            border-top: 2px solid #000;
        }
        .btn-container {
            text-align: center;
            margin-top: 25px;
        }
        .btn {
            background-color: #8fbafc;
            border: none;
            border-radius: 6px;
            padding: 10px 20px;
            margin: 0 15px;
            cursor: pointer;
            font-size: 15px;
            transition: 0.2s;
        }
        .btn:hover {
            background-color: #6ea2f5;
        }
    </style>
</head>
<body>

<div class="invoice-container">
    <h2>Hóa đơn nhập tài liệu</h2>

    <div class="info">
        <p><b>Ngày:</b> ${date}</p>
        <p><b>Nhà cung cấp:</b> ${suplier.name}</p>
        <p><b>Địa chỉ:</b> ${suplier.address}</p>
        <p><b>Liên hệ:</b> ${suplier.phone}</p>
        <p><b>Nhân viên thực hiện:</b> ${member.name}</p>
    </div>

    <h3>Danh sách tài liệu:</h3>
    <table>
        <tr>
            <th>STT</th>
            <th>Mã tài liệu</th>
            <th>Số lượng</th>
            <th>Đơn giá(VND)</th>
            <th>Thành tiền(VND)</th>
        </tr>

        <c:choose>
            <c:when test="${not empty listInvDetail}">
                <c:set var="total" value="0" scope="page" />
                <c:forEach var="imp" items="${listInvDetail}" varStatus="loop">
                    <c:set var="amount" value="${imp.number * imp.price}" />
                    <c:set var="total" value="${total + amount}" scope="page" />
                    <tr>
                        <td>${loop.index + 1}</td>
                        <td>${imp.documentId}</td>
                        <td>${imp.number}</td>
                        <td>${imp.price}</td>
                        <td>${amount}</td>
                    </tr>
                </c:forEach>

                <tr class="total-row">
                    <td colspan="4" style="text-align:right;">Tổng cộng</td>
                    <td>${total}</td>
                </tr>
            </c:when>

            <c:otherwise>
                <tr>
                    <td colspan="5">Không có tài liệu nào trong hóa đơn</td>
                </tr>
            </c:otherwise>
        </c:choose>
    </table>

    <div class="btn-container">
        <form action="docImport" method="get" style="display:inline;">
            <input type="hidden" name="action" value="cancel">
            <button type="submit" class="btn">Hủy</button>
        </form>

        <form action="checkout" method="post" style="display:inline;">
            <input type="hidden" name="action" value="confirm">
            <button type="submit" class="btn">Xác nhận</button>
        </form>
    </div>
</div>

</body>
</html>
