<%-- SECOND ORDRE : le texte écrit est lu en base (XSS stocké à vérifier), pas la valeur de la requête --%>
<%@ page contentType="text/html; charset=UTF-8" import="java.sql.*" %>
<%
  String id = request.getParameter("id");
  Connection con = (Connection) application.getAttribute("connexion");
  PreparedStatement ps = con.prepareStatement("select titre, contenu from billets where id = ?");
  ps.setString(1, id);
  ResultSet rs = ps.executeQuery();
  while (rs.next()) {
    out.print("<h2>" + rs.getString("titre") + "</h2>");
    out.print("<div>" + rs.getString("contenu") + "</div>");
  }
%>
