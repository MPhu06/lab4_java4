<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><title>Báo cáo chia sẻ video</title></head>
<body>
<table border="1">
    <thead><tr><th>Tiêu đề video</th><th>Số lượt chia sẻ</th><th>Ngày chia sẻ đầu tiên</th><th>Ngày chia sẻ cuối cùng</th></tr></thead>
    <tbody><c:forEach var="report" items="${reports}">
        <tr>
            <td>${report[0]}</td><td>${report[1]}</td>
            <td><fmt:formatDate value="${report[2]}" pattern="yyyy-MM-dd"/></td>
            <td><fmt:formatDate value="${report[3]}" pattern="yyyy-MM-dd"/></td>
        </tr>
    </c:forEach></tbody>
</table>
</body></html>
