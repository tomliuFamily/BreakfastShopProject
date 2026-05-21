
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<html>
<head>
<meta charset="UTF-8">
<title>會員註冊</title>
</head>

<body>

<h2>會員註冊</h2>

<form action="RegisterController" method="post">

    姓名:<input type="text" name="name"><br><br>

    帳號:<input type="text" name="username"><br><br>

    密碼:<input type="password" name="password"><br><br>

    電話:<input type="text" name="phone"><br><br>

    <input type="submit" value="註冊">

</form>

</body>
</html>
