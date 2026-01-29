package com.example.introjavafx.DAO;

import com.example.introjavafx.Model.Produit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbProduct {
    private String url = "jdbc:mysql://localhost:3306/db_users";
    private String user = "root";
    private String password = "";
    public DbUser dbUser = new DbUser();
    public void addProduct(Produit p){
        try(Connection connection = DriverManager.getConnection(url,user,password);
            PreparedStatement stmt = connection.prepareStatement("INSERT INTO produits (libelle,prix,quantite,idUser) VALUES (?,?,?,?)");
        ){
            stmt.setString(1,p.getLibelle());
            stmt.setDouble(2,p.getPrix());
            stmt.setInt(3,p.getQuantite());
            stmt.setInt(4,p.getIdUsers());
            stmt.executeUpdate();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void getAllProduct(){
        try(Connection connection = DriverManager.getConnection(url,user,password);
            Statement stmt = connection.createStatement();
            ResultSet resultSet = stmt.executeQuery("SELECT * FROM produits");
            //ResultSet resultSet = stmt.executeQuery("SELECT p.*, u.username FROM produits p " +
            //                                      "JOIN utilisateurs u ON p.idUser = u.id";); on met en deux ligne parce que SQL va rassabler les mots en par exemple pJOIN
        ){
            while (resultSet.next()){
                System.out.println("Id:"+resultSet.getInt("id")+" -- "+"Libelle: "+resultSet.getString("libelle")+" -- "+"Prix: "+resultSet.getDouble("prix")+" -- "+"Quantité :"+resultSet.getInt("quantite")+" -- "+"Username :"+dbUser.getUserById(resultSet.getInt("idUser")).getUsername());
                //System.out.println("Id:"+resultSet.getInt("id")+" -- "+"Libelle: "+resultSet.getString("libelle")+" -- "+"Prix: "+resultSet.getDouble("prix")+" -- "+"Quantité :"+resultSet.getInt("quantite")+" -- "+"Username :"+resultSet.getString("username"));
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public List<Produit> getAllProductByIdUser(int idUser){
        List<Produit> produits = new ArrayList<>();
        try(Connection connection = DriverManager.getConnection(url,user,password);
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM produits WHERE idUser=?");
            //"SELECT p.*, u.username FROM produits p " + "JOIN utilisateurs u ON p.idUser = u.id " +
            //                 "WHERE p.idUser = ?";
        ){
            stmt.setInt(1,idUser);
            ResultSet resultSet = stmt.executeQuery();
            while (resultSet.next()){
                Produit p = new Produit();
                p.setId(resultSet.getInt("id"));
                p.setLibelle(resultSet.getString("libelle"));
                p.setPrix(resultSet.getDouble("prix"));
                p.setQuantite(resultSet.getInt("quantite"));
                produits.add(p);
                //System.out.println("Id:"+)+" -- "+"Libelle: "++" -- "+"Prix: "++" -- "+"Quantité :"++" -- "+"Username :"+getUserById(resultSet.getInt("idUser")).getUsername());
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return produits;
    }

    public Produit getProductById(int id, int idUser){
        try (Connection connection = DriverManager.getConnection(url,user,password);
             PreparedStatement stmt = connection.prepareStatement("SELECT * FROM produits WHERE id=? AND idUser=?")){
            stmt.setInt(1,id);
            stmt.setInt(2,idUser);
            ResultSet resultSet = stmt.executeQuery();
            if(resultSet.next()){
                Produit p = new Produit(resultSet.getInt("id"),resultSet.getString("libelle"),resultSet.getDouble("prix"),resultSet.getInt("quantite"),resultSet.getInt("idUser"));
                return p;
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    public void updateProduct(int id, String libelle, double prix, int quantite, int idUser){
        Produit p =getProductById(id, idUser);
        try(Connection connection = DriverManager.getConnection(url,user,password);
            PreparedStatement stmt = connection.prepareStatement("UPDATE produits SET libelLe=?,prix=?,quantite=? WHERE id=? AND idUser=?");
        ){
            if (libelle.isEmpty()){
                libelle=p.getLibelle();
            }
            if (prix<=0.0){
                prix=p.getPrix();
            }
            if(quantite<0){
                quantite=p.getQuantite();
            }
            stmt.setString(1,libelle);
            stmt.setDouble(2,prix);
            stmt.setInt(3,quantite);
            stmt.setInt(4,id);
            stmt.setInt(5,idUser);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteProduct(int id, int idUser){
        try (Connection connection = DriverManager.getConnection(url,user,password);
             PreparedStatement stmt = connection.prepareStatement("DELETE FROM produits WHERE id=? AND idUser=?")
        ){
            stmt.setInt(1,id);
            stmt.setInt(2,idUser);
            stmt.executeUpdate();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
