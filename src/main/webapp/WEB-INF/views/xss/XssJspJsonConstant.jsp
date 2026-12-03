<%-- SÛR : JSON constant ; « payee » et « amount » sont des mots du texte, pas les variables --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%
  String payee = request.getParameter("payee");
  String amount = request.getParameter("amount");
  if (payee == null || amount == null) {
    out.print("{\"sent\":false,\"error\":\"Enter a payee and an amount.\"}");
  }
%>
