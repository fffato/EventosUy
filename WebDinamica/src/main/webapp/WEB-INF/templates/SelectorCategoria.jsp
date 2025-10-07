<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ page import ="java.util.List"%>
<ul class="list-group">
	<li class="list-group-item fw-medium fs-5">Categorias</li>
	<a href="#" class="list-group-item list-group-item-action active">Todos</a>
	<%
    	List<String> categorias = (List<String>) request.getAttribute("categorias");
		if (categorias != null)
			for (String categoria : categorias) {
	%>
		<a href="#" class="list-group-item list-group-item-action"><%= categoria %></a>
	<% } %>
</ul>
