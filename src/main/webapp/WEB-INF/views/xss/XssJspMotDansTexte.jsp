<%-- SÛR : le mot « email » est dans un texte constant, pas la variable email (CSPF ForgotPassword.jsp) --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%
  String email = request.getParameter("email");
  boolean ok = email != null && email.endsWith("@exemple.fr");
  if (!ok) {
    out.print("<b class='fail'>Wrong email or secret</b>");
  }
%>
