<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="navbar.jspf" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<h2>change</h2>

<style>
        table { width:680px; text-align:center; }
        th    { width:100px; background-color:cyan; }
        input[type=text], textarea { width:100%; }
    </style>
</head>
<body>
<form method="post" action="updateok">
    <table>
		<tr>
            <th>제목</th>
            <td><input type="text" name="title"  maxlength="80"
                       value="${board.title }">
            </td>
        </tr>
        <tr>
            <th>내용</th>
            <td><textarea name="content" rows="10">${board.content }</textarea>
            </td>
        </tr>
</table>

    <br>
    <input type="hidden" name="num" value="${board.num}" />
    <input type="submit" value="수정">
    <input type="button" value="취소" onclick="history.back()">
</form>
</body>
</html>