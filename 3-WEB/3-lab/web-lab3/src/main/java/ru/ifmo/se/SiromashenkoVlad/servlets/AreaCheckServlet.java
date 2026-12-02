package ru.ifmo.se.SiromashenkoVlad.servlets;

import ru.ifmo.se.SiromashenkoVlad.models.RowTable;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;

@WebServlet("/AreaCheck")
public class AreaCheckServlet extends HttpServlet {
  String PATH_TO_RES_PAGE = "/WEB-INF/result.jsp";
  private static final Set<String> setY = Set.of("-5", "-4", "-3", "-2", "-1", "0", "1", "2", "3");

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    if (req.getAttribute("fromController") == null) {
      resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Доступ закрыт");
      return;
    }

    try {
      BigDecimal x = new BigDecimal(req.getParameter("TextX").trim().replace(',', '.'));
      BigDecimal y = new BigDecimal(req.getParameter("SelectY").trim().replace(',', '.'));
      BigDecimal r = new BigDecimal(req.getParameter("TextR").trim().replace(',', '.'));

      if (!checkData(x, req.getParameter("SelectY").trim().replace(',', '.'), r)) {
        resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Данные за допустимыми пределами");
        return;
      }

      boolean hit = checkHit(x, y, r);
      RowTable line = new RowTable(String.valueOf(x),
          String.valueOf(y), String.valueOf(r), hit);

      ServletContext context = req.getServletContext();
      List<RowTable> table = (List<RowTable>) context.getAttribute("results");
      if (table == null) {
        table = new ArrayList<>();
        context.setAttribute("results", table);
      }
      table.add(0, line);

      RequestDispatcher disp = req.getRequestDispatcher(PATH_TO_RES_PAGE);
      req.setAttribute("resLine", line);
      disp.forward(req, resp);

    } catch (NumberFormatException | NullPointerException e) {
      resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Плохо составленный запрос, " + e.getMessage());
    }
  }

  private boolean checkData(BigDecimal x, String y, BigDecimal r) {
    BigDecimal five = BigDecimal.valueOf(5);
    if (x.compareTo(five.negate()) <= 0 || x.compareTo(five) >= 0) {
      return false;
    } else if (!setY.contains(y)) {
      return false;
    } else if (r.compareTo(new BigDecimal("1")) <= 0 || r.compareTo(new BigDecimal("4")) >= 0) {
      return false;
    }
    return true;
  }

  private boolean checkHit(BigDecimal x, BigDecimal y, BigDecimal r) {
    BigDecimal zero = BigDecimal.ZERO;
    BigDecimal two = new BigDecimal("2");

    if (x.compareTo(zero) >= 0 && y.compareTo(zero) >= 0) {
      BigDecimal x2 = x.multiply(x);
      BigDecimal y2 = y.multiply(y);
      BigDecimal r2 = r.multiply(r);
      return x2.add(y2).compareTo(r2) <= 0;
    }

    if (x.compareTo(zero) <= 0 && y.compareTo(zero) <= 0) {
      BigDecimal lineY = r.negate().subtract(two.multiply(x));
      return y.compareTo(lineY) >= 0;
    }

    if (x.compareTo(zero) >= 0 && y.compareTo(zero) <= 0) {
      BigDecimal minusHalfR = r.negate().divide(two);
      return x.compareTo(r) <= 0 && y.compareTo(minusHalfR) >= 0;
    }

    return false;
  }
}
