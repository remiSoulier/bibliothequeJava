package com.biblio.dao;

import com.biblio.model.Emprunt;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmpruntDAO {


    /*
        * Récupère tous les emprunts de la base de données
        * @return Liste des emprunts
     */
    public List<Emprunt> findAll() {
        List<Emprunt> list = new ArrayList<>();
        String sql = "SELECT * FROM emprunt";

        try (Connection conn = DataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(new Emprunt(
                        rs.getInt("id"),
                        rs.getInt("livre_id"),
                        rs.getString("emprunteur"),
                        rs.getDate("date_emprunt").toLocalDate(),
                        rs.getDate("date_retour_prevue") != null
                                ? rs.getDate("date_retour_prevue").toLocalDate() : null,
                        rs.getDate("date_retour_effective") != null
                                ? rs.getDate("date_retour_effective").toLocalDate() : null
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    /*
        * Insère un nouvel emprunt dans la base de données
        * @param emp L'emprunt à insérer
     */
    public void insert(Emprunt emp) {
        String sql = "INSERT INTO emprunt(livre_id, emprunteur, date_emprunt, date_retour_prevue) " +
                "VALUES (?,?,?,?)";

        try (Connection conn = DataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, emp.getLivreId());
            stmt.setString(2, emp.getEmprunteur());
            stmt.setDate(3, Date.valueOf(emp.getDateEmprunt()));
            stmt.setDate(4, emp.getDateRetourPrevue() != null ? Date.valueOf(emp.getDateRetourPrevue()) : null);

            stmt.executeUpdate();

            // Passe le livre en indisponible
            PreparedStatement updateLivre = conn.prepareStatement(
                    "UPDATE livre SET disponible = FALSE WHERE id = ?"
            );
            updateLivre.setInt(1, emp.getLivreId());
            updateLivre.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    /*
        * Enregistre le retour d'un emprunt
        * @param idEmprunt L'ID de l'emprunt à mettre à jour
     */
    public void retour(int idEmprunt) {
        String sql = "UPDATE emprunt SET date_retour_effective = ? WHERE id = ?";
        String sqlLivre = "UPDATE livre SET disponible = TRUE WHERE id = (SELECT livre_id FROM emprunt WHERE id = ?)";

        try (Connection conn = DataSource.getConnection()) {

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setDate(1, Date.valueOf(LocalDate.now()));
            stmt.setInt(2, idEmprunt);
            stmt.executeUpdate();

            PreparedStatement stmt2 = conn.prepareStatement(sqlLivre);
            stmt2.setInt(1, idEmprunt);
            stmt2.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
