<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.zinah.model.Trajet" %>
<%@ page import="com.zinah.model.Voiture" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Réservation - DigiTrans-Mada</title>
    <style>
        body { font-family: Arial, sans-serif; max-width: 800px; margin: 50px auto; padding: 20px; }
        h1 { color: #2c3e50; }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input, select { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 5px; }
        button { background-color: #3498db; color: white; padding: 12px 30px; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; }
        button:hover { background-color: #2980b9; }
        .info-box { background-color: #ecf0f1; padding: 15px; border-radius: 5px; margin-bottom: 20px; }
        #prix-display { font-size: 18px; color: #27ae60; font-weight: bold; }
    </style>
</head>
<body>
    <h1>🚌 DigiTrans-Mada - Réservation</h1>
    
    <div class="info-box">
        <strong>Informations :</strong>
        <ul>
            <li>15 voitures disponibles (numéros 1 à 15)</li>
            <li>22 places par voiture</li>
            <li>Choisissez votre trajet pour voir le prix et la durée</li>
        </ul>
    </div>

    <form action="Reservation" method="POST">
        <!-- Informations personnelles -->
        <div class="form-group">
            <label>Nom :</label>
            <input type="text" name="nom" required>
        </div>

        <div class="form-group">
            <label>Prénom :</label>
            <input type="text" name="prenom" required>
        </div>

        <div class="form-group">
            <label>Effectif (nombre de personnes) :</label>
            <input type="number" name="effectif" min="1" max="22" value="1" required>
        </div>

        <!-- Sélection du trajet -->
        <div class="form-group">
            <label>Choisissez votre trajet :</label>
            <select name="trajet_id" id="trajet-select" required onchange="afficherPrix()">
                <option value="">-- Sélectionnez un trajet --</option>
                <% 
                    List<Trajet> trajets = (List<Trajet>) request.getAttribute("trajets");
                    if (trajets != null) {
                        for (Trajet t : trajets) {
                %>
                    <option value="<%= t.getId() %>" 
                            data-prix="<%= t.getPrix() %>" 
                            data-duree="<%= t.getDuree() %>">
                        <%= t.getVilleDepart() %> → <%= t.getVilleDestination() %> 
                        (<%= t.getPrix() %> Ar, <%= t.getDuree() %>)
                    </option>
                <% 
                        }
                    }
                %>
            </select>
        </div>

        <!-- Affichage dynamique du prix -->
        <div id="prix-display" style="display: none;">
            Prix total : <span id="prix-total">0</span> Ariary
        </div>

        <!-- Sélection de la voiture -->
        <div class="form-group">
            <label>Choisissez votre voiture :</label>
            <select name="voiture_id" required>
                <option value="">-- Sélectionnez une voiture --</option>
                <% 
                    List<Voiture> voitures = (List<Voiture>) request.getAttribute("voitures");
                    if (voitures != null) {
                        for (Voiture v : voitures) {
                %>
                    <option value="<%= v.getId() %>">
                        Voiture n°<%= v.getNumero() %> (<%= v.getCapacite() %> places)
                    </option>
                <% 
                        }
                    }
                %>
            </select>
        </div>

        <!-- Heure de départ -->
        <div class="form-group">
            <label>Heure de départ :</label>
            <input type="time" name="heure_depart" required>
        </div>

        <!-- Date de réservation -->
        <div class="form-group">
            <label>Date de réservation :</label>
            <input type="date" name="date_reservation" required>
        </div>

        <button type="submit">Réserver ma place</button>
    </form>

    <br>
    <a href="ListeReservations">← Voir la liste des réservations</a>

    <script>
        function afficherPrix() {
            var select = document.getElementById('trajet-select');
            var option = select.options[select.selectedIndex];
            var prix = option.getAttribute('data-prix');
            var prixDisplay = document.getElementById('prix-display');
            var prixTotal = document.getElementById('prix-total');
            
            if (prix) {
                prixTotal.textContent = parseInt(prix).toLocaleString('fr-FR');
                prixDisplay.style.display = 'block';
            } else {
                prixDisplay.style.display = 'none';
            }
        }
    </script>
</body>
</html>
