package ru.ifmo.se.SiromashenkoVlad.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;

@WebServlet("")
public class ControllerServlet extends HttpServlet {
  static String PATH_TO_JSP = "/WEB-INF/index.jsp";
  static String PATH_TO_AREA_CHECK = "/AreaCheck";

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setAttribute("fromController", true);
    RequestDispatcher dispatcher = req.getRequestDispatcher(PATH_TO_JSP);
    dispatcher.forward(req, resp);
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setAttribute("fromController", true);
    if (req.getParameter("TextX") == null || req.getParameter("SelectY") == null || req.getParameter("TextR") == null) {
      RequestDispatcher dispatcher = req.getRequestDispatcher(PATH_TO_JSP);
      dispatcher.forward(req, resp);
    } else {
      RequestDispatcher dispatcher = req.getRequestDispatcher(PATH_TO_AREA_CHECK);
      dispatcher.forward(req, resp);
    }
  }
}
