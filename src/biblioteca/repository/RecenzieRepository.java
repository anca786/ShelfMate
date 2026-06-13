package biblioteca.repository;

import biblioteca.model.recenzie.Recenzie;
import biblioteca.model.carte.Carte;
import biblioteca.model.persoana.Client;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RecenzieRepository {
    private static RecenzieRepository instance;
    private Connection connection;

    private RecenzieRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public static RecenzieRepository getInstance() {
        if (instance == null) {
            instance = new RecenzieRepository();
        }
        return instance;
    }

    public void create(Recenzie recenzie) {
        String sql = "INSERT INTO RECENZII (client_id, carte_id, comentariu, rating, data_recenzie) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, recenzie.getClient().getId());
            stmt.setInt(2, recenzie.getCarte().getId());
            stmt.setString(3, recenzie.getComentariu());
            stmt.setInt(4, recenzie.getRating());
            stmt.setDate(5, Date.valueOf(recenzie.getDataRecenzie()));
            stmt.executeUpdate();
            System.out.println("Recenzie salvată în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la salvare recenzie: " + e.getMessage());
        }
    }

    public List<RecenzieBruta> readAllRaw() {
        List<RecenzieBruta> list = new ArrayList<>();
        String sql = "SELECT * FROM RECENZII";
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                list.add(new RecenzieBruta(
                        rs.getInt("client_id"),
                        rs.getInt("carte_id"),
                        rs.getString("comentariu"),
                        rs.getInt("rating"),
                        rs.getDate("data_recenzie").toLocalDate()
                ));
            }
        } catch (SQLException e) {
            System.out.println("Eroare la citire recenzii: " + e.getMessage());
        }
        return list;
    }

    public static class RecenzieBruta {
        public int clientId, carteId, rating;
        public String comentariu;
        public LocalDate dataRecenzie;
        public RecenzieBruta(int clientId, int carteId, String comentariu, int rating, LocalDate dataRecenzie) {
            this.clientId = clientId;
            this.carteId = carteId;
            this.comentariu = comentariu;
            this.rating = rating;
            this.dataRecenzie = dataRecenzie;
        }
    }
}