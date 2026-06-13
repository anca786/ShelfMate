package biblioteca.repository;

import biblioteca.model.tranzactii.Imprumut;
import biblioteca.model.carte.CarteFizica;
import biblioteca.model.persoana.Client;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImprumutRepository {
    private static ImprumutRepository instance;
    private Connection connection;

    private ImprumutRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public static ImprumutRepository getInstance() {
        if (instance == null) {
            instance = new ImprumutRepository();
        }
        return instance;
    }

    public void create(Imprumut imprumut) {
        String sql = "INSERT INTO IMPRUMUTURI (id, client_id, carte_id, data_imprumut, data_limita, data_retur, este_returnata, penalizare) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, imprumut.getId());
            stmt.setInt(2, imprumut.getClient().getId());
            stmt.setInt(3, imprumut.getCarte().getId());
            stmt.setDate(4, Date.valueOf(imprumut.getDataImprumut()));
            stmt.setDate(5, Date.valueOf(imprumut.getDataLimita()));
            if (imprumut.getDataRetur() != null) {
                stmt.setDate(6, Date.valueOf(imprumut.getDataRetur()));
            } else {
                stmt.setNull(6, Types.DATE);
            }
            stmt.setInt(7, imprumut.isEsteReturnata() ? 1 : 0);
            stmt.setDouble(8, imprumut.getPenalizare());
            stmt.executeUpdate();
            System.out.println("Imprumut salvat în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la salvare imprumut: " + e.getMessage());
        }
    }

    public List<Imprumut> readAll() {
        List<Imprumut> imprumuturi = new ArrayList<>();
        String sql = "SELECT * FROM IMPRUMUTURI";
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Client clientGol = new Client();
                CarteFizica carteGoala = new CarteFizica();
                Imprumut imprumut = new Imprumut(
                        clientGol,
                        carteGoala,
                        rs.getDate("data_imprumut").toLocalDate()
                );
                imprumut.setEsteReturnata(rs.getInt("este_returnata") == 1);
                imprumut.setPenalizare(rs.getDouble("penalizare"));
                if (rs.getDate("data_retur") != null) {
                    imprumut.setDataRetur(rs.getDate("data_retur").toLocalDate());
                }
                imprumuturi.add(imprumut);
            }
        } catch (SQLException e) {
            System.out.println("Eroare la citire imprumuturi: " + e.getMessage());
        }
        return imprumuturi;
    }

    public void update(Imprumut imprumut) {
        String sql = "UPDATE IMPRUMUTURI SET este_returnata=?, data_retur=?, penalizare=? WHERE id=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, imprumut.isEsteReturnata() ? 1 : 0);
            if (imprumut.getDataRetur() != null) {
                stmt.setDate(2, Date.valueOf(imprumut.getDataRetur()));
            } else {
                stmt.setNull(2, Types.DATE);
            }
            stmt.setDouble(3, imprumut.getPenalizare());
            stmt.setInt(4, imprumut.getId());
            stmt.executeUpdate();
            System.out.println("Imprumut actualizat în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la actualizare imprumut: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM IMPRUMUTURI WHERE id=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Imprumut șters din baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la ștergere imprumut: " + e.getMessage());
        }
    }
}