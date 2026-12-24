<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><title>Login</title></head>
<body>
<h2>${message}</h2>
<form action="${pageContext.request.contextPath}/login" method="post">
    <label>Tên đăng nhập hoặc email <input name="idOrEmail" value="${param.idOrEmail}"></label><br>
    <label>Mật khẩu <input type="password" name="password"></label><br>
    <button type="submit">Đăng nhập</button>
</form>
</body></html>
