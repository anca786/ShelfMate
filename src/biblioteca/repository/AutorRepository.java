package biblioteca.repository;

import biblioteca.model.persoana.Autor;
import biblioteca.model.enums.TipOpera;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorRepository {
    private static AutorRepository instance;
    private Connection connection;

    private AutorRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public static AutorRepository getInstance() {
        if (instance == null) {
            instance = new AutorRepository();
        }
        return instance;
    }

    public void create(Autor autor) {
        String sql = "INSERT INTO AUTORI (id, nume, prenume, email, telefon, biografie, nationalitate, tip_opera) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, autor.getId());
            stmt.setString(2, autor.getNume());
            stmt.setString(3, autor.getPrenume());
            stmt.setString(4, autor.getEmail());
            stmt.setString(5, autor.getTelefon());
            stmt.setString(6, autor.getBiografie());
            stmt.setString(7, autor.getNationalitate());
            stmt.setString(8, autor.getTipOpera().name());
            stmt.executeUpdate();
            System.out.println("Autor salvat în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la salvare autor: " + e.getMessage());
        }
    }

    public List<Autor> readAll() {
        List<Autor> autori = new ArrayList<>();
        String sql = "SELECT * FROM AUTORI";
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Autor autor = new Autor(
                        rs.getString("nume"),
                        rs.getString("prenume"),
                        rs.getString("email"),
                        rs.getString("telefon"),
                        rs.getString("biografie"),
                        rs.getString("nationalitate"),
                        TipOpera.valueOf(rs.getString("tip_opera"))
                );
                autori.add(autor);
            }
        } catch (SQLException e) {
            System.out.println("Eroare la citire autori: " + e.getMessage());
        }
        return autori;
    }
}