<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<table class="table">
    <thead>
        <tr>
            <th>Voiture</th>
            <th>Prix</th>
            <th>Model</th>
            <th>Carburant</th>
            <th><form action="ajouter_voiture.jsp" method="post" enctype="multipart/form-data">
            <input type="submit" value=" ajouter voiture"></form></th>
            
        </tr>
    </thead>
    
        <c:forEach var="car" items="${listevoiture}">
            <tr>
                <td>
                    <img src="${pageContext.request.contextPath}/images/${car.image}" width="100">
                           <strong>${car.marque} ${car.model}</strong>
                </td>
                <td><PRE>      ${car.prix} MAD<small> par jour</small></PRE></td>
                <td><PRE>      ${car.marque} ${car.annee}</PRE></td>
                <td><PRE>      ${car.carburant}</PRE></td>
                <td><PRE><form action='servlet2' method='post' enctype="multipart/form-data"><input type="hidden" name="id" value="${car.idvoit}">
                      <input type='submit' name='action' value='modefier'> <input type='submit' name='action' value='supprimer'>
                          </form></PRE></td>
            </tr>
        </c:forEach>
    
</table>
</body>
</html>