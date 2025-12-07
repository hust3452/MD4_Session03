<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Document</title>
</head>
<h1>Question List</h1>
<a href="/question/detail/${examId}/add">Add New Question</a>
<body>
<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Content</th>
        <th>Action</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach var="question" items="${questions}">
        <tr>
            <td>${question.id}</td>
            <td>${question.content}</td>
            <td>
                <a href="/question/detail/${question.id}">Detail</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<div>
    <c:forEach var="i" items="${totalPage}">
        <a href="/question/detail?page=${i}">${i+1}</a>
    </c:forEach>
</div>

</body>
</html>