<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Welcome to Library</title>
  <style>
    /* --- Tá»ng thá» trang --- */
    body {
      font-family: 'Segoe UI', Arial, sans-serif;
      background: linear-gradient(to right, #e3f2fd, #bbdefb);
      margin: 0;
      padding: 0;
    }

    /* --- Khung chÃ­nh --- */
    .container {
      width: 480px;
      margin: 120px auto;
      background-color: #ffffff;
      border-radius: 12px;
      box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
      padding: 40px 30px;
      text-align: center;
      transition: 0.3s;
    }

    .container:hover {
      transform: translateY(-3px);
      box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
    }

    /* --- TiÃªu Äá» --- */
    h1 {
      color: #1565c0;
      margin-bottom: 15px;
    }

    h2 {
      color: #2e7d32;
      margin-bottom: 30px;
    }

    /* --- NÃºt --- */
    button {
      padding: 12px 25px;
      font-size: 16px;
      border: none;
      border-radius: 8px;
      background-color: #42a5f5;
      color: white;
      cursor: pointer;
      transition: 0.2s;
    }

    button:hover {
      background-color: #1e88e5;
    }

    /* --- DÃ²ng chá»¯ nhá» cuá»i trang --- */
    .footer {
      margin-top: 30px;
      font-size: 13px;
      color: #555;
    }
  </style>
</head>
<body>
<div class="container">
  <h1>Hệ thống quản lý thư viện</h1>

  <%
    String username = (String) session.getAttribute("username");
    if (username != null) {
  %>
  <h2>Chúc mừng, <%= username %>!</h2>
  <%
  } else {
  %>
  <h2>Hãy đăng nhập!</h2>
  <%
    }
  %>

  <form action="login" method="get">
    <button type="submit">Đăng nhập</button>
  </form>

</div>
</body>
</html>
