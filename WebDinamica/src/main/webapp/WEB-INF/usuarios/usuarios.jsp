<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>


<t:WrapperLayout>
    <jsp:attribute name="centerColumn">
    	<div class = "container">
    		<div class = "row ">
    			<div class ="col">
        			<h1 class = "fs-1 fw-bold">Listado de Usuarios</h1>
    			</div>
    		</div>
        
        	<c:forEach var="usuario" items="${usuarios.values()}">
       	 		<h3>${usuario.nombre}</h3>
        	</c:forEach>
		</div>
    </jsp:attribute>
</t:WrapperLayout>
