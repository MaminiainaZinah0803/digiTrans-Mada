<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.zinah.model.Reservation" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Tableau de Bord Admin - DigiTrans-Mada</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { 
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; 
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }
        .container {
            max-width: 1400px;
            margin: 0 auto;
        }
        h1 {
            color: white;
            text-align: center;
            margin-bottom: 30px;
            font-size: 32px;
            text-shadow: 2px 2px 4px rgba(0,0,0,0.3);
        }
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 20px;
            margin-bottom: 30px;
        }
        .stat-card {
            background: white;
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.2);
            text-align: center;
            transition: transform 0.3s;
        }
        .stat-card:hover {
            transform: translateY(-5px);
        }
        .stat-icon {
            font-size: 48px;
            margin-bottom: 10px;
        }
        .stat-value {
            font-size: 36px;
            font-weight: bold;
            color: #667eea;
            margin: 10px 0;
        }
        .stat-label {
            color: #666;
            font-size: 14px;
            text-transform: uppercase;
            letter-spacing: 1px;
        }
        .section {
            background: white;
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.2);
            margin-bottom: 30px;
        }
        .section h2 {
            color: #667eea;
            margin-bottom: 20px;
            font-size: 24px;
            border-bottom: 3px solid #667eea;
            padding-bottom: 10px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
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
            background-color: #f5f5f5;
        }
        .btn-back {
            display: inline-block;
            background: white;
            color: #667eea;
            padding: 12px 30px;
            border-radius: 25px;
            text-decoration: none;
            font-weight: bold;
            margin-bottom: 20px;
            transition: all 0.3s;
        }
        .btn-back:hover {
            background: #667eea;
            color: white;
        }
        .highlight {
            color: #27ae60;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>📊 Tableau de Bord Administrateur - DigiTrans-Mada</h1>
        
        <a href="FormulaireReservation" class="btn-back">← Retour à l'accueil</a>
        
        <!-- Statistiques Globales -->
        <div class="stats-grid">
            <div class="stat-card">
                <div class="stat-icon">📋</div>
                <div class="stat-value"><%= request.getAttribute("nbReservations") %></div>
                <div class="stat-label">Réservations Totales</div>
            </div>
            
            <div class="stat-card">
                <div class="stat-icon">💰</div>
                <div class="stat-value"><%= String.format("%,d", request.getAttribute("recetteTotale")) %> Ar</div>
                <div class="stat-label">Recette Totale</div>
            </div>
            
            <div class="stat-card">
                <div class="stat-icon">🚌</div>
                <div class="stat-value">15</div>
                <div class="stat-label">Voitures Disponibles</div>
            </div>
            
            <div class="stat-card">
                <div class="stat-icon">🗺️</div>
                <div class="stat-value">6</div>
                <div class="stat-label">Trajets Proposés</div>
            </div>
        </div>
        
        <!-- Statistiques par Trajet -->
        <div class="section">
            <h2>📈 Statistiques par Trajet</h2>
            <table>
                <thead>
                    <tr>
                        <th>Trajet</th>
                        <th>Nb Réservations</th>
                        <th>Nb Passagers</th>
                        <th>Recette</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        List<Map<String, Object>> stats = (List<Map<String, Object>>) request.getAttribute("statsParTrajet");
                        if (stats != null) {
                            for (Map<String, Object> stat : stats) {
                    %>
                        <tr>
                            <td><%= stat.get("ville_depart") %> → <%= stat.get("ville_destination") %></td>
                            <td><%= stat.get("nb_reservations") %></td>
                            <td><%= stat.get("nb_passagers") %></td>
                            <td class="highlight"><%= String.format("%,d Ar", stat.get("recette")) %></td>
                        </tr>
                    <% 
                            }
                        }
                    %>
                </tbody>
            </table>
        </div>
        
        <!-- Liste Complète des Réservations -->
        <div class="section">
            <h2>📋 Toutes les Réservations</h2>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom Complet</th>
                        <th>Effectif</th>
                        <th>Trajet</th>
                        <th>Voiture</th>
                        <th>Heure</th>
                        <th>Date</th>
                        <th>Prix Total</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        List<Reservation> reservations = (List<Reservation>) request.getAttribute("toutesReservations");
                        if (reservations != null && !reservations.isEmpty()) {
                            for (Reservation r : reservations) {
                    %>
                        <tr>
                            <td>#<%= r.getId() %></td>
                            <td><%= r.getNom() %> <%= r.getPrenom() %></td>
                            <td><%= r.getEffectif() %></td>
                            <td><%= r.getVilleDepart() %> → <%= r.getVilleDestination() %></td>
                            <td>N°<%= r.getVoitureId() %></td>
                            <td><%= r.getHeureDepart() %></td>
                            <td><%= r.getDateReservation() %></td>
                            <td class="highlight"><%= r.getPrixTotal() != null ? String.format("%,d Ar", r.getPrixTotal()) : "-" %></td>
                        </tr>
                    <% 
                            }
                        } else {
                    %>
                        <tr>
                            <td colspan="8" style="text-align: center; color: #999;">Aucune réservation pour le moment</td>
                        </tr>
                    <% 
                        }
                    %>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>
