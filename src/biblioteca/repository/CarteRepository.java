package biblioteca.repository;

import biblioteca.model.carte.Carte;
import biblioteca.model.carte.CarteAudio;
import biblioteca.model.carte.CarteFizica;
import biblioteca.model.persoana.Autor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarteRepository {
    private static CarteRepository instance;
    private Connection connection;

    private CarteRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public static CarteRepository getInstance() {
        if (instance == null) {
            instance = new CarteRepository();
        }
        return instance;
    }

    public void create(Carte carte) {
        String sql = "INSERT INTO CARTI (id, titlu, gen, pret_cumparare, tip, numar_pagini, pret_inchiriere, stoc, durata, narator, format) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, carte.getId());
            stmt.setString(2, carte.getTitlu());
            stmt.setString(3, carte.getGen());
            stmt.setDouble(4, carte.getPretCumparare());

            if (carte instanceof CarteFizica) {
                CarteFizica cf = (CarteFizica) carte;
                stmt.setString(5, "FIZICA");
                stmt.setInt(6, cf.getNumarPagini());
                stmt.setDouble(7, cf.getPretInchiriere());
                stmt.setInt(8, cf.getStoc());
                stmt.setNull(9, Types.NUMERIC);
                stmt.setNull(10, Types.VARCHAR);
                stmt.setNull(11, Types.VARCHAR);
            } else if (carte instanceof CarteAudio) {
                CarteAudio ca = (CarteAudio) carte;
                stmt.setString(5, "AUDIO");
                stmt.setNull(6, Types.NUMERIC);
                stmt.setNull(7, Types.NUMERIC);
                stmt.setNull(8, Types.NUMERIC);
                stmt.setInt(9, ca.getDurata());
                stmt.setString(10, ca.getNarator());
                stmt.setString(11, ca.getFormat());
            }

            stmt.executeUpdate();
            System.out.println("Carte salvată în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la salvare carte: " + e.getMessage());
        }
    }

    public List<Carte> readAll() {
        List<Carte> carti = new ArrayList<>();
        String sql = "SELECT c.*, a.id AS autor_id, a.nume AS autor_nume, a.prenume AS autor_prenume, " +
                "a.email AS autor_email, a.telefon AS autor_telefon, a.biografie AS autor_bio, " +
                "a.nationalitate AS autor_nat, a.tip_opera AS autor_tip_op " +
                "FROM CARTI c " +
                "LEFT JOIN CARTE_AUTOR ca ON c.id = ca.carte_id " +
                "LEFT JOIN AUTORI a ON ca.autor_id = a.id " +
                "ORDER BY c.id;";

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            Carte carteCurenta = null;
            int ultimulIdCarte = -1;

            while (rs.next()) {
                int idCarte = rs.getInt("id");

                if (idCarte != ultimulIdCarte) {
                    String tip = rs.getString("tip");

                    if (tip.equals("FIZICA")) {
                        carteCurenta = new CarteFizica(
                                rs.getString("titlu"),
                                new ArrayList<>(),
                                rs.getString("gen"),
                                rs.getDouble("pret_cumparare"),
                                rs.getInt("numar_pagini"),
                                rs.getDouble("pret_inchiriere"),
                                rs.getInt("stoc")
                        );
                    } else if (tip.equals("AUDIO")) {
                        carteCurenta = new CarteAudio(
                                rs.getString("titlu"),
                                new ArrayList<>(),
                                rs.getString("gen"),
                                rs.getDouble("pret_cumparare"),
                                rs.getInt("durata"),
                                rs.getString("narator"),
                                rs.getString("format")
                        );
                    }

                    if (carteCurenta != null) {
                        carteCurenta.setId(idCarte);
                        carti.add(carteCurenta);
                    }

                    ultimulIdCarte = idCarte;
                }
                int idAutor = rs.getInt("autor_id");
                if (idAutor != 0 && carteCurenta != null) {
                    Autor autor = new Autor(
                            rs.getString("autor_nume"),
                            rs.getString("autor_prenume"),
                            rs.getString("autor_email"),
                            rs.getString("autor_telefon"),
                            rs.getString("autor_bio"),
                            rs.getString("autor_nat"),
                            biblioteca.model.enums.TipOpera.valueOf(rs.getString("autor_tip_op"))
                    );
                    carteCurenta.getAutori().add(autor);
                }
            }
        } catch (SQLException e) {
            System.out.println("Eroare la citire carti: " + e.getMessage());
        }
        return carti;
    }

    public void update(Carte carte) {
        String sql = "UPDATE CARTI SET titlu=?, gen=?, pret_cumparare=?, numar_pagini=?, pret_inchiriere=?, stoc=?, durata=?, narator=?, format=? WHERE id=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, carte.getTitlu());
            stmt.setString(2, carte.getGen());
            stmt.setDouble(3, carte.getPretCumparare());

            if (carte instanceof CarteFizica) {
                CarteFizica cf = (CarteFizica) carte;
                stmt.setInt(4, cf.getNumarPagini());
                stmt.setDouble(5, cf.getPretInchiriere());
                stmt.setInt(6, cf.getStoc());
                stmt.setNull(7, Types.NUMERIC);
                stmt.setNull(8, Types.VARCHAR);
                stmt.setNull(9, Types.VARCHAR);
            } else if (carte instanceof CarteAudio) {
                CarteAudio ca = (CarteAudio) carte;
                stmt.setNull(4, Types.NUMERIC);
                stmt.setNull(5, Types.NUMERIC);
                stmt.setNull(6, Types.NUMERIC);
                stmt.setInt(7, ca.getDurata());
                stmt.setString(8, ca.getNarator());
                stmt.setString(9, ca.getFormat());
            }

            stmt.setInt(10, carte.getId());
            stmt.executeUpdate();
            System.out.println("Carte actualizată în baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la actualizare carte: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM CARTI WHERE id=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Carte ștearsă din baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare la ștergere carte: " + e.getMessage());
        }
    }
}