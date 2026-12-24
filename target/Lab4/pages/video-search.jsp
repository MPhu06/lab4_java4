<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><title>Tìm kiếm video</title></head>
<body>
<form action="${pageContext.request.contextPath}/video-search" method="get">
    <label>Từ khóa <input name="keyword" value="${keyword}"></label>
    <button type="submit">Tìm kiếm</button>
</form>
<table border="1">
    <thead><tr><th>Tiêu đề video</th><th>Số lượt thích</th><th>Còn hiệu lực</th></tr></thead>
    <tbody><c:forEach var="video" items="${videos}">
        <tr><td>${video.title}</td><td>${video.favorites.size()}</td><td>${video.active}</td></tr>
    </c:forEach></tbody>
</table>
</body></html>
