<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ page import ="java.util.List"%>
	<%@ page import="java.net.URLEncoder" %>
	<%@ page import="jakarta.servlet.http.HttpSession" %>
<ul class="list-group">
	<li class="list-group-item fw-medium fs-5">Categorias</li>
	<a href="<%= request.getContextPath() %>/eventos" class="list-group-item list-group-item-action <% if (request.getParameter("cat") == null) { %> active <% } %>">
		Todos
	</a>
	<%
    	List<String> categorias = (List<String>) request.getAttribute("categorias");
		if (categorias != null)
			for (String categoria : categorias) {
	%>
		<a href="<%= request.getContextPath() %>/eventos?cat=<%= URLEncoder.encode(categoria, "UTF-8") %>" class="list-group-item list-group-item-action <% if (request.getParameter("cat") != null && request.getParameter("cat").equals(categoria)) { %> active <% } %>"><%= categoria %></a>
	<% } %>
</ul>
