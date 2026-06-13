package biblioteca.repository;

import biblioteca.model.persoana.Angajat;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AngajatRepository {
    private static AngajatRepository instance;
    private Connection connection;

    private AngajatRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public static AngajatRepository getInstance() {
        if (instance == null) {
            instance = new AngajatRepository();
        }
        return instance;
    }

    public void create(Angajat angajat) {
        String sql = "INSERT INTO ANGAJATI (id, nume, prenume, email, telefon, functie, salariu, ani_vechime) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, angajat.getId());
            stmt.setString(2, angajat.getNume());
            stmt.setString(3, angajat.getPrenume());
            stmt.setString(4, angajat.getEmail());
            stmt.setString(5, angajat.getTelefon());
            stmt.setString(6, angajat.getFunctie());
            stmt.setDouble(7, angajat.getSalariu());
            stmt.setInt(8, angajat.getAniVechime());
            stmt.executeUpdate();
            System.out.println("Angajat salvat în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la salvare angajat: " + e.getMessage());
        }
    }

    public List<Angajat> readAll() {
        List<Angajat> angajati = new ArrayList<>();
        String sql = "SELECT * FROM ANGAJATI";
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Angajat angajat = new Angajat(
                        rs.getString("nume"),
                        rs.getString("prenume"),
                        rs.getString("email"),
                        rs.getString("telefon"),
                        rs.getString("functie"),
                        rs.getDouble("salariu"),
                        rs.getInt("ani_vechime")
                );
                angajati.add(angajat);
            }
        } catch (SQLException e) {
            System.out.println("Eroare la citire angajati: " + e.getMessage());
        }
        return angajati;
    }

    public void update(Angajat angajat) {
        String sql = "UPDATE ANGAJATI SET nume=?, prenume=?, email=?, telefon=?, functie=?, salariu=?, ani_vechime=? WHERE id=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, angajat.getNume());
            stmt.setString(2, angajat.getPrenume());
            stmt.setString(3, angajat.getEmail());
            stmt.setString(4, angajat.getTelefon());
            stmt.setString(5, angajat.getFunctie());
            stmt.setDouble(6, angajat.getSalariu());
            stmt.setInt(7, angajat.getAniVechime());
            stmt.setInt(8, angajat.getId());
            stmt.executeUpdate();
            System.out.println("Angajat actualizat în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la actualizare angajat: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM ANGAJATI WHERE id=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Angajat șters din baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la ștergere angajat: " + e.getMessage());
        }
    }
}