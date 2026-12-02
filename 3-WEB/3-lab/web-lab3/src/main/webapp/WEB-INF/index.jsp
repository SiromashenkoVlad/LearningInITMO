<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE HTML>
<html>
  <head>
    <title>Лабораторная работа №3</title>

    <meta charset="utf-8">
    <style>
      #cns {
        background: wheat;
        border: 1px solid black;
      }
      canvas{
        background: pink;
      }

      header > ul {
        font-family: "sans-serif";
        font-size: medium;
        color: black;
      }
      td label{
        font-family : "Cousine Nerd Font Mono", "monospace";
      }
      input[type="text"]{
        padding: 1%;
        margin: 1%;
        font-family: cursive;
      }
      header::before{
        content: "Lab2";
        font-weight: bold;
        font-size: large;
      }
      #resultTable{
        padding: 2px;
      }
    </style>
  </head>
  <header>
    <ul>
      <li>ФИО студента: Сиромашенко Владислав Романович</li>
      <li>Группа: P3209</li>
      <li>Номер варианта: 320990</li>
    </ul>
  </header>

  <body>
    <table class="main">
      <canvas id="cns" width="500" height="500"></canvas>

      <form id="form" method="POST">
        <tr>
          <td>
            <label> Выберите значение X: </label>
            <input type="text" name="TextX" placeholder="Число принадлежит (-5;5)" required>
          </td>
        </tr>
        <tr>
          <td>
            <label> Введите координату Y: </label>
            <select name="SelectY" required>
              <option>-5</option>
              <option>-4</option>
              <option>-3</option>
              <option>-2</option>
              <option>-1</option>
              <option>0</option>
              <option>1</option>
              <option>2</option>
              <option>3</option>
            </select>
          </td>
        </tr>
        <tr>
          <td>
            <label> Выберите значение R: </label>
            <input type="text" name="TextR" placeholder="Число принадлежит (1;4)" required>
          </td>
        </tr>
        <tr>
          <td><p id="p"></p></td>
        </tr>
        <tr>
          <td id="Cell_with_button">
            <button type="submit">Отправить заявку</button>
          </td>
        </tr>
      </form>
      <table id="resultTable" border=1>
        <thead>
          <tr>
            <td>Значение X</td>
            <td>Значение Y</td>
            <td>Значение R</td>
            <td>Итог</td>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="line" items="${results}">
            <tr>
              <td><c:out value="${line.getX()}" /></td>
              <td><c:out value="${line.getY()}" /></td>
              <td><c:out value="${line.getR()}" /></td>
              <td><c:out value="${line.getStatus() ? 'Попадание':'Промах'}" /></td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </table>
    <script src="js/rawCanvas.js"></script>
    <script src="js/interactiveCanvas.js"></script>
  </body>
</html>
