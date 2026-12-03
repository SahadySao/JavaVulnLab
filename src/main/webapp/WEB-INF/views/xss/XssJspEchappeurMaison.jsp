<%-- SÛR : esc() déclarée dans la page remplace & < > " par leurs entités --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%!
  private String esc(String s) {
    if (s == null) return "";
    return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
  }
%>
<% String commande = request.getParameter("commande"); %>
<p>Commande : <%= esc(commande) %></p>
<p>Page : <%= esc(request.getRequestURI()) %></p>
