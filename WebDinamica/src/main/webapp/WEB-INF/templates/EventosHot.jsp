<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="publisher.DtEvento" %>

<%
	List<DtEvento> eventosHot = (List<DtEvento>) request.getAttribute("eventosHot");
    if (eventosHot != null) {
%>

<ul class="list-group">
    <li class="list-group-item fw-medium fs-5">Top <%= eventosHot.size() %> Eventos</li>
    <% for (DtEvento eventoHot : eventosHot) { %>
        <a href="#" class="list-group-item list-group-item-action">
            <%= eventoHot.getNombre() %>
        </a>
    <% } %>
</ul>

<% } %>

