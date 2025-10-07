<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ page import="java.util.Map" %>
<%@ page import = "datatypes.DTUsuario" %>


<t:WrapperLayout>
    <jsp:attribute name="centerColumn">
        <jsp:include page="/WEB-INF/usuarios/listadousuarios.jsp" />
    </jsp:attribute>
</t:WrapperLayout>

```
