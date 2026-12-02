package ru.ifmo.se.SiromashenkoVlad.models;

public class RowTable {
  private String x, y, r;
  boolean status;

  public RowTable(String x, String y, String r, boolean status) {
    this.x = x;
    this.y = y;
    this.r = r;
    this.status = status;
  }

  public String getX() {
    return this.x;
  }

  public String getY() {
    return this.y;
  }

  public String getR() {
    return this.r;
  }

  public boolean getStatus() {
    return this.status;
  }
}
