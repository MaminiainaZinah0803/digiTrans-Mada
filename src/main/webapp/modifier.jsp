<%@ page import="com.zinah.model.Reservation" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Modifier une réservation - digiTrans-Mada</title>
</head>
<body>
    <h1>Modifier la réservation</h1>
    
    <a href="ListeReservations">← Retour à la liste</a>
    <br><br>

    <% 
        Reservation r = (Reservation) request.getAttribute("reservation");
        if (r != null) {
    %>
    
    <form action="ModifierReservation" method="POST">
        <!-- Champ caché pour envoyer l'ID -->
        <input type="hidden" name="id" value="<%= r.getId() %>">
        
        <label>Nom :</label>
        <input type="text" name="nom" value="<%= r.getNom() %>" required><br><br>
        
        <label>Prénom :</label>
        <input type="text" name="prenom" value="<%= r.getPrenom() %>" required><br><br>
        
        <label>Effectif :</label>
        <input type="number" name="effectif" value="<%= r.getEffectif() %>" required><br><br>
        
        <label>Ville de départ :</label>
        <input type="text" name="ville_depart" value="<%= r.getVilleDepart() %>" required><br><br>
        
        <label>Ville de destination :</label>
        <input type="text" name="ville_destination" value="<%= r.getVilleDestination() %>"><br><br>
        
        <label>Heure de départ :</label>
        <input type="time" name="heure_depart" value="<%= r.getHeureDepart() %>"><br><br>
        
        <label>Date de réservation :</label>
        <input type="date" name="date_reservation" value="<%= r.getDateReservation() %>"><br><br>
        
        <button type="submit">Enregistrer les modifications</button>
    </form>
    
    <% 
        } else {
    %>
        <p>Aucune réservation trouvée.</p>
    <% 
        } 
    %>

</body>
</html>
