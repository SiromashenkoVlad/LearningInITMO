<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Результат проверки</title>
</head>
<body>
    <h2>Результат проверки точки</h2>

    <table border="1">
        <thead>
            <tr>
                <th>X</th>
                <th>Y</th>
                <th>R</th>
                <th>Результат</th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td>${resLine.getX()}</td>
                <td>${resLine.getY()}</td>
                <td>${resLine.getR()}</td>
                <td>${resLine.getStatus() ? 'Попал' : 'Промах'}</td>
            </tr>
        </tbody>
    </table>

    <br>
     <a href="${pageContext.request.contextPath}/">Вернуться к форме</a>
</body>
</html>
