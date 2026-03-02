package com.biblio.dao;

import com.biblio.model.Livre;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivreDao {


    /*
        * Récupère tous les livres de la base de données
        * @return Liste des livres
     */
    public List<Livre> findAll() {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT * FROM livre";

        try (Connection conn = DataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                livres.add(new Livre(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("auteur"),
                        rs.getString("isbn"),
                        rs.getInt("annee"),
                        rs.getBoolean("disponible")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return livres;
    }


    /*
        * Insère un nouveau livre dans la base de données
        * @param livre Le livre à insérer
     */
    public void insert(Livre livre) {
        String sql = "INSERT INTO livre(titre, auteur, isbn, annee, disponible) VALUES (?,?,?,?,?)";

        try (Connection conn = DataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, livre.getTitre());
            stmt.setString(2, livre.getAuteur());
            stmt.setString(3, livre.getIsbn());
            stmt.setInt(4, livre.getAnnee());
            stmt.setBoolean(5, true);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM livre WHERE id = ?";
        try (Connection conn = DataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            // Erreur typique : livre référencé dans un emprunt
            return false;
        }
    }

}
