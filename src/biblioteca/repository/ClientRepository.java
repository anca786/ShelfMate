package biblioteca.repository;

import biblioteca.model.persoana.Client;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ClientRepository {
    private static ClientRepository instance;
    private Connection connection;

    private ClientRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public static ClientRepository getInstance() {
        if (instance == null) {
            instance = new ClientRepository();
        }
        return instance;
    }

    public void create(Client client) {
        String sql = "INSERT INTO CLIENTI (id, nume, prenume, email, telefon, adresa, data_inregistrare, este_premium) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, client.getId());
            stmt.setString(2, client.getNume());
            stmt.setString(3, client.getPrenume());
            stmt.setString(4, client.getEmail());
            stmt.setString(5, client.getTelefon());
            stmt.setString(6, client.getAdresa());
            stmt.setDate(7, Date.valueOf(client.getDataInregistrare()));
            stmt.setInt(8, client.isEstePremium() ? 1 : 0);
            stmt.executeUpdate();
            System.out.println("Client salvat în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la salvare client: " + e.getMessage());
        }
    }

    public List<Client> readAll() {
        List<Client> clienti = new ArrayList<>();
        String sql = "SELECT * FROM CLIENTI";
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Client client = new Client(
                        rs.getString("nume"),
                        rs.getString("prenume"),
                        rs.getString("email"),
                        rs.getString("telefon"),
                        rs.getString("adresa"),
                        rs.getDate("data_inregistrare").toLocalDate(),
                        rs.getInt("este_premium") == 1
                );
                clienti.add(client);
            }
        } catch (SQLException e) {
            System.out.println("Eroare la citire clienti: " + e.getMessage());
        }
        return clienti;
    }

    public void update(Client client) {
        String sql = "UPDATE CLIENTI SET nume=?, prenume=?, email=?, telefon=?, adresa=?, este_premium=? WHERE id=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, client.getNume());
            stmt.setString(2, client.getPrenume());
            stmt.setString(3, client.getEmail());
            stmt.setString(4, client.getTelefon());
            stmt.setString(5, client.getAdresa());
            stmt.setInt(6, client.isEstePremium() ? 1 : 0);
            stmt.setInt(7, client.getId());
            stmt.executeUpdate();
            System.out.println("Client actualizat în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la actualizare client: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM CLIENTI WHERE id=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Client șters din baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la ștergere client: " + e.getMessage());
        }
    }
}