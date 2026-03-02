package com.biblio.dao;

import com.biblio.model.Client;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDao {

    public List<Client> findAll() {
        List<Client> list = new ArrayList<>();
        String sql = "SELECT * FROM client";

        try (Connection conn = DataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(new Client(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getBoolean("bloque")
                ));
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return list;
    }

    public void insert(Client c) {
        String sql = "INSERT INTO client(nom, prenom, bloque) VALUES (?,?,?)";

        try (Connection conn = DataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getNom());
            stmt.setString(2, c.getPrenom());
            stmt.setBoolean(3, c.isBloque());
            stmt.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void bloquer(int id) {
        String sql = "UPDATE client SET bloque = TRUE WHERE id = ?";

        try (Connection conn = DataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }
}
