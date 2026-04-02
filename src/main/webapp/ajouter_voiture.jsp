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

 <form method="post" action="servletgeer" enctype="multipart/form-data">
 <div> <h1><pre>Ajouter un voiture                                  <input type="submit" value="Ajouter"></pre></h1></div>
 <div><pre>
 Marque :         <input type="text" value="" name="marque">                            Module :          <input type="text" value="" name="module">
 
 Annee :          <input type="text" value="" name="annee">                            Couleur :         <input type="text" value="" name="couleur">
 
 Immatriculation :<input type="text" value="" name="immatriculation">                            Kilometrage :     <input type="text" value="" name="kilometrage">

 Prix par jour :  <input type="text" value="" name="prix_par_jour">                            Carburant :       <input type="text" value="" name="carburant">
 
 Transmission :   <input type="text" value="" name="transmission">                            Nombre de places :<input type="number" value="" name="nombre_de_places">
 
 Image :          <input type="file" value="" name="image">                Categorie :       <select name="categorie" required>
                                                                                              <option value="">Choisir categorie</option>
                                                                                              <option value="Sedan">Sedan</option>
                                                                                              <option value="SUV">SUV</option>

</select>

  </pre></div>
 <div></div>
 
 </form>
</body>
</html>