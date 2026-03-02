package com.biblio.dao;

import com.biblio.model.Emprunt;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmpruntDao {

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
                        rs.getInt("client_id"),
                        rs.getDate("date_emprunt").toLocalDate(),
                        rs.getDate("date_retour_prevue").toLocalDate(),
                        rs.getDate("date_retour_effective") != null ?
                                rs.getDate("date_retour_effective").toLocalDate() : null
                ));
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return list;
    }



    public Emprunt findById(int id) {
        String sql = "SELECT * FROM emprunt WHERE id = ?";
        try (Connection conn = DataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Emprunt(
                        rs.getInt("id"),
                        rs.getInt("livre_id"),
                        rs.getInt("client_id"),
                        rs.getDate("date_emprunt").toLocalDate(),
                        rs.getDate("date_retour_prevue").toLocalDate(),
                        rs.getDate("date_retour_effective") != null
                                ? rs.getDate("date_retour_effective").toLocalDate()
                                : null
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    public void insert(Emprunt e) {
        String sql = """
                INSERT INTO emprunt(livre_id, client_id, date_emprunt, date_retour_prevue)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = DataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, e.getLivreId());
            stmt.setInt(2, e.getClientId());
            stmt.setDate(3, Date.valueOf(e.getDateEmprunt()));
            stmt.setDate(4, Date.valueOf(e.getDateRetourPrevue()));
            stmt.executeUpdate();

            // Livre indisponible
            PreparedStatement update = conn.prepareStatement(
                    "UPDATE livre SET disponible = FALSE WHERE id = ?"
            );
            update.setInt(1, e.getLivreId());
            update.executeUpdate();

        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public void retour(int id) {
        String sql = "UPDATE emprunt SET date_retour_effective = ? WHERE id = ?";
        String sqlLivre = "UPDATE livre SET disponible = TRUE WHERE id = (SELECT livre_id FROM emprunt WHERE id = ?)";

        try (Connection conn = DataSource.getConnection()) {

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setDate(1, Date.valueOf(LocalDate.now()));
            stmt.setInt(2, id);
            stmt.executeUpdate();

            PreparedStatement stmt2 = conn.prepareStatement(sqlLivre);
            stmt2.setInt(1, id);
            stmt2.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }
}
