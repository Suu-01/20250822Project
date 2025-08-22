<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="navbar.jspf" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
	<style>
        table { width:680px; text-align:center; }
        th    { width:100px; background-color:cyan; }
        input[type=text], textarea { width:100%; }
    </style>
</head>
<body>
    <table>
		<tr>
            <th>게시번호</th>
            <td><input type="text" name="num"  maxlength="20"
                       value="${dto.num }">
            </td>
        </tr>
        <tr>
            <th>제목</th>
            <td><input type="text" name="title" maxlength="20"
                       value="${dto.title }">
            </td>
        </tr>
        <tr>
            <th>내용</th>
            <td><input type="text" name="content" maxlength="20"
                       value="${dto.content }">
            </td>
        </tr>
        <tr>
            <th>작성자</th>
            <td><input type="text" name="writer" maxlength="20"
                       value="${dto.writer }">
            </td>
        </tr>
        <tr>
            <th>작성시간</th>
            <td><input type="text" name="regtime" maxlength="20"
                       value="${dto.regtime }">
            </td>
        </tr>
</table>

    <br>
    <input type="hidden" name="num" value="${dto.num }>"/>
    <input type="button" value="뒤로" onclick="history.back()">
</body>
</html>