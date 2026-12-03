<%-- SÛR : sel() ne rend que "selected" ou "" : la valeur de la requête n'est jamais écrite --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%!
  String sel(String actuel, String option) {
    return actuel != null && actuel.equals(option) ? "selected" : "";
  }
%>
<% String theme = request.getParameter("theme"); %>
<select name="theme">
  <option value="clair" <%= sel(theme, "clair") %>>Clair</option>
  <option value="sombre" <%= sel(theme, "sombre") %>>Sombre</option>
</select>
