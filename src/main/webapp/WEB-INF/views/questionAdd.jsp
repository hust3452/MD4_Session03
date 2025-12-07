<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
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
<h1>Add Question</h1>
<body>
<%--@elvariable id="question" type=""--%>
<form:form modelAttribute="question" action="/question/detail/${id}/add" method="post">
    <form:label path="content">Content</form:label><br>
    <form:input path="content"/><br>
    <form:errors path="content" cssClass="error"/>

    <button type="submit">Submit</button>
</form:form>

</body>
</html>