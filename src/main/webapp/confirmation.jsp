<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.zinah.model.Reservation" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Confirmation - DigiTrans-Mada</title>
    <style>
        body { 
            font-family: Arial, sans-serif; 
            max-width: 800px; 
            margin: 50px auto; 
            padding: 20px; 
            background-color: #f5f5f5;
        }
        .confirmation-box {
            background-color: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        h1 { 
            color: #27ae60; 
            text-align: center;
        }
        .success-icon {
            font-size: 60px;
            text-align: center;
            margin-bottom: 20px;
        }
        .details {
            background-color: #ecf0f1;
            padding: 20px;
            border-radius: 5px;
            margin: 20px 0;
        }
        .detail-row {
            display: flex;
            justify-content: space-between;
            padding: 10px 0;
            border-bottom: 1px solid #bdc3c7;
        }
        .detail-row:last-child {
            border-bottom: none;
        }
        .label {
            font-weight: bold;
            color: #2c3e50;
        }
        .value {
            color: #34495e;
        }
        .price {
            font-size: 24px;
            color: #27ae60;
            font-weight: bold;
            text-align: center;
            margin: 20px 0;
        }
        .buttons {
            text-align: center;
            margin-top: 30px;
        }
        .btn {
            display: inline-block;
            padding: 12px 30px;
            margin: 5px;
            text-decoration: none;
            border-radius: 5px;
            font-size: 16px;
        }
        .btn-primary {
            background-color: #3498db;
            color: white;
        }
        .btn-primary:hover {
            background-color: #2980b9;
        }
        .btn-success {
            background-color: #27ae60;
            color: white;
        }
        .btn-success:hover {
            background-color: #229954;
        }
    </style>
</head>
<body>
    <div class="confirmation-box">
        <div class="success-icon">✅</div>
        <h1>Réservation confirmée !</h1>
        
        <% 
            Reservation r = (Reservation) request.getAttribute("reservation");
            if (r != null) {
        %>
            <div class="details">
                <div class="detail-row">
                    <span class="label">Numéro de réservation :</span>
                    <span class="value">#<%= r.getId() %></span>
                </div>
                <div class="detail-row">
                    <span class="label">Nom complet :</span>
                    <span class="value"><%= r.getNom() %> <%= r.getPrenom() %></span>
                </div>
                <div class="detail-row">
                    <span class="label">Effectif :</span>
                    <span class="value"><%= r.getEffectif() %> personne(s)</span>
                </div>
                <div class="detail-row">
                    <span class="label">Trajet :</span>
                    <span class="value"><%= r.getVilleDepart() %> → <%= r.getVilleDestination() %></span>
                </div>
                <div class="detail-row">
                    <span class="label">Voiture :</span>
                    <span class="value">N°<%= request.getAttribute("numeroVoiture") %></span>
                </div>
                <div class="detail-row">
                    <span class="label">Heure de départ :</span>
                    <span class="value"><%= r.getHeureDepart() %></span>
                </div>
                <div class="detail-row">
                    <span class="label">Date :</span>
                    <span class="value"><%= r.getDateReservation() %></span>
                </div>
            </div>
            
            <div class="price">
                Prix total : <%= r.getPrixTotal() != null ? String.format("%,d Ariary", r.getPrixTotal()) : "N/A" %>
            </div>
            
            <div class="buttons">
                <a href="TelechargerPDF?id=<%= r.getId() %>" class="btn btn-success">
                    📄 Télécharger mon ticket PDF
                </a>
                <a href="FormulaireReservation" class="btn btn-primary">
                    🚌 Faire une nouvelle réservation
                </a>
            </div>
        <% 
            } else {
        %>
            <p style="text-align: center; color: #e74c3c;">Erreur : Aucune information de réservation trouvée.</p>
            <div class="buttons">
                <a href="FormulaireReservation" class="btn btn-primary">
                    Retour au formulaire
                </a>
            </div>
        <% 
            }
        %>
    </div>
</body>
</html>
