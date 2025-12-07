<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Document</title>
</head>
<h1>Exam List</h1>
<body>
<form action="/exam/add" method="post">
    <label for="title">Title</label><br>
    <input type="text" id="title" name="title" value="${title}"><br>
    <label for="description">Description</label><br>
    <input type="text" name="description" id="description" value="${description}"><br>
    <input type="submit" value="examAdd">
</form>
<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Description</th>
        <th>Action</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach var="exam" items="${exams}">
        <tr>
            <td>${exam.id}</td>
            <td>${exam.title}</td>
            <td>${exam.description}</td>
            <td>
                <a href="/exam/delete/${exam.id}">Delete</a>
                <a href="/question/detail/${exam.id}">Detail</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<div>
    <c:forEach var="i" items="${totalPage}">
        <a href="/exam?page=${i}">${i+1}</a>
    </c:forEach>
</div>

</body>
</html>