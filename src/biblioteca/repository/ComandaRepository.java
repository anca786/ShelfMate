package biblioteca.repository;

import biblioteca.model.tranzactii.Comanda;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ComandaRepository {
    private static ComandaRepository instance;
    private Connection connection;

    private ComandaRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public static ComandaRepository getInstance() {
        if (instance == null) {
            instance = new ComandaRepository();
        }
        return instance;
    }

    public void create(Comanda comanda) {
        String sqlComanda = "INSERT INTO COMENZI (client_id, angajat_id, data_comanda, pret_final) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sqlComanda, Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, comanda.getClient().getId());
            stmt.setInt(2, comanda.getAngajat().getId());
            stmt.setDate(3, Date.valueOf(comanda.getDataComanda()));
            stmt.setDouble(4, comanda.getPretFinal());
            stmt.executeUpdate();

            System.out.println("Comandă salvată în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la salvare comandă: " + e.getMessage());
        }
    }

    public List<ComandaBruta> readAllRaw() {
        List<ComandaBruta> list = new ArrayList<>();
        String sql = "SELECT * FROM COMENZI";
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                list.add(new ComandaBruta(
                        rs.getInt("id"),
                        rs.getInt("client_id"),
                        rs.getInt("angajat_id"),
                        rs.getDate("data_comanda").toLocalDate()
                ));
            }
        } catch (SQLException e) {
            System.out.println("Eroare la citire comenzi: " + e.getMessage());
        }
        return list;
    }

    public static class ComandaBruta {
        public int id, clientId, angajatId;
        public LocalDate dataComanda;
        public ComandaBruta(int id, int clientId, int angajatId, LocalDate dataComanda) {
            this.id = id;
            this.clientId = clientId;
            this.angajatId = angajatId;
            this.dataComanda = dataComanda;
        }
    }
}