<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/templates" %>

<t:WrapperLayout>
	<h1>Hola</h1>
	
	<jsp:attribute name="rightColumn">
		<h1>Hola2</h1>
	</jsp:attribute>
	
	<jsp:attribute name="modals">
		<h2>Modals aqui</h2>
	</jsp:attribute>
</t:WrapperLayout>