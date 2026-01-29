package com.example.introjavafx.DAO;

import com.example.introjavafx.Model.Utilisateur;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DbUser {
    private String url = "jdbc:mysql://localhost:3306/db_users";
    private String user = "root";
    private String password = "";


    public void addUser(Utilisateur u){
        try(Connection connection = DriverManager.getConnection(url,user,password);
            PreparedStatement stmt = connection.prepareStatement("INSERT INTO utilisateurs (role,name,username,email,password) VALUES (?,?,?,?,?)");
        ){
            stmt.setString(1,u.getRole());
            stmt.setString(2,u.getName());
            stmt.setString(3,u.getUsername());
            stmt.setString(4,u.getEmail());
            stmt.setString(5,u.getPassword());
            stmt.executeUpdate();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void printAllUser(){
        try(Connection connection = DriverManager.getConnection(url,user,password);
            Statement stmt = connection.createStatement();
            ResultSet resultSet = stmt.executeQuery("SELECT * FROM utilisateurs");
        ){
            while (resultSet.next()){
                System.out.println("Id:"+resultSet.getInt("id")+" -- "+"Name: "+resultSet.getString("name")+" -- "+"Role: "+resultSet.getString("role")+" -- "+"Username :"+resultSet.getString("username")+" -- "+"Email :"+resultSet.getString("email"));
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public List<Utilisateur> getAllUser(){
        List<Utilisateur> users = new ArrayList<>();
        try(Connection connection = DriverManager.getConnection(url,user,password);
            Statement stmt = connection.createStatement();
            ResultSet resultSet = stmt.executeQuery("SELECT * FROM utilisateurs");
        ){
            while (resultSet.next()){
                Utilisateur u = new Utilisateur();
                u.setId(resultSet.getInt("id"));
                u.setName(resultSet.getString("name"));
                u.setRole(resultSet.getString("role"));
                u.setUsername(resultSet.getString("username"));
                u.setEmail(resultSet.getString("email"));
                u.setPassword(resultSet.getString("password"));
                users.add(u);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return users;
    }

    public Utilisateur getUserById(int id){
        try (Connection connection = DriverManager.getConnection(url,user,password);
             PreparedStatement stmt = connection.prepareStatement("SELECT * FROM utilisateurs WHERE id=?")){
            stmt.setInt(1,id);
            ResultSet resultSet = stmt.executeQuery();
            if(resultSet.next()){
                Utilisateur u = new Utilisateur(resultSet.getInt("id"),resultSet.getString("role"),resultSet.getString("name"),resultSet.getString("username"),resultSet.getString("email"),resultSet.getString("password"));
                return u;
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    public void updateUser(int id, String role, String name, String username, String email, String passwordd){
        Utilisateur u =getUserById(id);
        try(Connection connection = DriverManager.getConnection(url,user,password);
            PreparedStatement stmt = connection.prepareStatement("UPDATE utilisateurs SET role=?,name=?,username=?,email=?,password=? WHERE id=?");
        ){
            if (role.isEmpty()){
                role=u.getRole();
            }
            if (name.isEmpty()){
                name=u.getName();
            }
            if (username.isEmpty()){
                username=u.getUsername();
            }
            if (email.isEmpty()){
                email=u.getEmail();
            }
            if (passwordd.isEmpty()){
                passwordd=u.getPassword();
            }
            stmt.setString(1,role);
            stmt.setString(2,name);
            stmt.setString(3,username);
            stmt.setString(4,email);
            stmt.setString(5,passwordd);
            stmt.setInt(6,id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteUser(int id){
        Utilisateur u = getUserById(id);
        try (Connection connection = DriverManager.getConnection(url,user,password);
             PreparedStatement stmt = connection.prepareStatement("DELETE FROM utilisateurs WHERE id=?")
        ){
            stmt.setInt(1,id);
            stmt.executeUpdate();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public boolean isUsernameTaken(String username) {
        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = connection.prepareStatement("SELECT COUNT(*) FROM utilisateurs WHERE username = ?")) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0; // Retourne true si le compte est > 0
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }



    public Utilisateur userLogin(String username, String passwordd){
        try (Connection connection = DriverManager.getConnection(url,user,password);
             PreparedStatement stmt = connection.prepareStatement("SELECT * FROM utilisateurs WHERE username=? AND password=?")){
            stmt.setString(1,username);
            stmt.setString(2,passwordd);
            ResultSet resultSet = stmt.executeQuery();
            if(resultSet.next()){
                Utilisateur u = new Utilisateur(resultSet.getInt("id"),resultSet.getString("role"),resultSet.getString("name"),resultSet.getString("username"),resultSet.getString("email"),resultSet.getString("password"));
                return u;
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }
}
