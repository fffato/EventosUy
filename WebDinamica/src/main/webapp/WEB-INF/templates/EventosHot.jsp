<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="publisher.DtEvento" %>
<%@ page import="publisher.DtEventoArray" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>

<%
	DtEventoArray wrapper = (DtEventoArray) request.getAttribute("eventosHot");
	List<DtEvento> eventosHot = (wrapper != null) ? wrapper.getItem() : java.util.Collections.emptyList();
    if (!eventosHot.isEmpty()) {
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

