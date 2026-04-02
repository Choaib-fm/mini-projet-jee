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

 <form method="post" action="servlet3" enctype="multipart/form-data">
 <input type="hidden" name="id" value="${car.idvoit}">
<input type="hidden" name="action" value="update">
 <div> <h1><pre>Modifier un voiture                                  <input type="submit" value="Modifier"></pre></h1></div>
 <div><pre>
 Marque :         <input type="text" value="${car.marque}" name="marque">                            Module :          <input type="text" value="${car.model}" name="module">
 
 Annee :          <input type="text" value="${car.annee}" name="annee">                            Couleur :         <input type="text" value="${car.couleur}" name="couleur">
 
 Immatriculation :<input type="text" value="${car.immatriculation}" name="immatriculation">                            Kilometrage :     <input type="text" value="${car.kilometrage}" name="kilometrage">

 Prix par jour :  <input type="text" value="${car.prix}" name="prix_par_jour">                            Carburant :       <input type="text" value="${car.carburant}" name="carburant">
 
 Transmission :   <input type="text" value="${car.transmission}" name="transmission">                            Nombre de places :<input type="number" value="${car.nbplaces}" name="nombre_de_places">
 
 Image :          <input type="file" value="${car.image}" name="image">                Categorie :       <select name="categorie" required>
                                                                                              <option value="${car.categorie}">Choisir categorie</option>
                                                                                              <option value="Sedan">Sedan</option>
                                                                                              <option value="SUV">SUV</option>

</select>

  </pre></div>
 <div></div>
 
 </form>
</body>
</html>