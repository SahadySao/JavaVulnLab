<%-- VULNÉRABLE : gras() déclarée dans la page n'échappe rien, elle entoure la valeur de balises --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%!
  String gras(String s) {
    return "<b>" + s + "</b>";
  }
%>
<p>Bonjour <%= gras(request.getParameter("nom")) %></p>
