<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.zinah.model.Reservation" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des Réservations - DigiTrans-Mada</title>
    <style>
        body { 
            font-family: Arial, sans-serif; 
            max-width: 1200px; 
            margin: 30px auto; 
            padding: 20px;
            background-color: #f5f5f5;
        }
        h1 { 
            color: #2c3e50; 
            text-align: center;
            margin-bottom: 30px;
        }
        table { 
            width: 100%; 
            border-collapse: collapse; 
            background-color: white;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            border-radius: 8px;
            overflow: hidden;
        }
        thead {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }
        th, td { 
            padding: 12px; 
            text-align: left; 
            border-bottom: 1px solid #ddd;
        }
        tbody tr:hover {
            background-color: #f9f9f9;
        }
        .actions a {
            text-decoration: none;
            padding: 5px 10px;
            border-radius: 4px;
            margin: 0 2px;
            font-size: 14px;
        }
        .btn-modifier {
            background-color: #3498db;
            color: white;
        }
        .btn-supprimer {
            background-color: #e74c3c;
            color: white;
        }
        .btn-pdf {
            background-color: #27ae60;
            color: white;
        }
        .btn-nouveau {
            display: inline-block;
            background-color: #3498db;
            color: white;
            padding: 12px 30px;
            text-decoration: none;
            border-radius: 5px;
            margin-bottom: 20px;
            font-weight: bold;
        }
        .btn-admin {
            display: inline-block;
            background-color: #764ba2;
            color: white;
            padding: 12px 30px;
            text-decoration: none;
            border-radius: 5px;
            margin-bottom: 20px;
            margin-left: 10px;
            font-weight: bold;
        }
        .empty-message {
            text-align: center;
            padding: 30px;
            color: #999;
        }
        .prix {
            font-weight: bold;
            color: #27ae60;
        }
    </style>
</head>
<body>
    <h1>📋 Liste des Réservations - DigiTrans-Mada</h1>
    
    <div>
        <a href="FormulaireReservation" class="btn-nouveau">+ Nouvelle Réservation</a>
    </div>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Effectif</th>
                <th>Trajet</th>
                <th>Voiture</th>
                <th>Heure</th>
                <th>Date</th>
                <th>Prix Total</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <% 
                List<Reservation> liste = (List<Reservation>) request.getAttribute("mesReservations");
                
                if (liste != null && !liste.isEmpty()) {
                    for (Reservation r : liste) { 
            %>
                <tr>
                    <td>#<%= r.getId() %></td>
                    <td><%= r.getNom() %></td>
                    <td><%= r.getPrenom() %></td>
                    <td><%= r.getEffectif() %></td>
                    <td><%= r.getVilleDepart() %> → <%= r.getVilleDestination() %></td>
                    <td>N°<%= r.getVoitureId() != null ? r.getVoitureId() : "-" %></td>
                    <td><%= r.getHeureDepart() %></td>
                    <td><%= r.getDateReservation() %></td>
                    <td class="prix"><%= r.getPrixTotal() != null ? String.format("%,d Ar", r.getPrixTotal()) : "-" %></td>
                    <td class="actions">
                        <a href="AfficherModification?id=<%= r.getId() %>" class="btn-modifier">✏️ Modifier</a>
                        <a href="SupprimerReservation?id=<%= r.getId() %>" class="btn-supprimer" onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette réservation ?');">🗑️ Supprimer</a>
                    </td>
                </tr>
            <% 
                    } 
                } else { 
            %>
                <tr>
                    <td colspan="10" class="empty-message">Aucune réservation trouvée.</td>
                </tr>
            <% 
                } 
            %>
        </tbody>
    </table>
</body>
</html>
