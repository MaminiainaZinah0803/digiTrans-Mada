<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.zinah.model.Reservation" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des Réservations - digiTrans-Mada</title>
</head>
<body>
    <h1>Liste des Réservations</h1>
    
    <a href="reservation.html">← Retour au formulaire de réservation</a>
    <br><br>

    <table border="1" cellpadding="8" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Effectif</th>
                <th>Ville Départ</th>
                <th>Ville Destination</th>
                <th>Heure</th>
                <th>Date</th>
		<th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <% 
                // On récupère la liste envoyée par la Servlet
                List<Reservation> liste = (List<Reservation>) request.getAttribute("mesReservations");
                
                if (liste != null && !liste.isEmpty()) {
                    for (Reservation r : liste) { 
            %>
                <tr>
                    <td><%= r.getId() %></td>
                    <td><%= r.getNom() %></td>
                    <td><%= r.getPrenom() %></td>
                    <td><%= r.getEffectif() %></td>
                    <td><%= r.getVilleDepart() %></td>
                    <td><%= r.getVilleDestination() %></td>
                    <td><%= r.getHeureDepart() %></td>
                    <td><%= r.getDateReservation() %></td>
		    <td>
   			 <a href="AfficherModification?id=<%= r.getId() %>">Modifier</a>
		    </td>
		    <td>
   		        <a href="AfficherModification?id=<%= r.getId() %>">Modifier</a> | 
    			<a href="SupprimerReservation?id=<%= r.getId() %>" onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette réservation ? Cette action est irréversible.');">
        		<span style="color: red;">Supprimer</span>
    			</a>
		    </td>
                </tr>
            <% 
                    } 
                } else { 
            %>
                <tr>
                    <td colspan="8">Aucune réservation trouvée.</td>
                </tr>
            <% 
                } 
            %>
        </tbody>
    </table>

</body>
</html>
