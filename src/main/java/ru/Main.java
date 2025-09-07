package ru;


import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/music_store";
        String username = "postgres";
        String password = "admin";

        try{
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to PostgreSQL database");
            Statement statement = connection.createStatement();
            System.out.println("Продемонстрировать выполнение запроса, выводящего название альбома и самую короткую композицию " +
                    "среди всех композиций для этого альбома, исключая композиции, для которых данное число менее 180");
            System.out.println();
            ResultSet resultSet = statement.executeQuery("select album_name, composition_name, min(composition_range)" +
                    "from album inner join composition ON album.album_id = composition.album" +
                    " group by album_name, composition_name, composition_range having composition_range < 180");
            while(resultSet.next()){
                System.out.println(resultSet.getString("album_name") + " " + resultSet.getString("composition_name"));
            }
            statement.executeUpdate("update musician set musician_name = 'Бонд с Кнопкой' where musician_name = 'Басков'");
            resultSet = statement.executeQuery("select * from musician");
            while(resultSet.next()){
                System.out.println(resultSet.getString("\nmusician_name"));
            }
            System.out.println("Delete Query");
            statement.executeUpdate("delete from musician where musician_name = 'Лепс'");
            resultSet = statement.executeQuery("select * from musician");
            while(resultSet.next()){
                System.out.println(resultSet.getString("musician_name"));
            }

            System.out.println("Insert Query");
            statement.executeUpdate("insert into musician(musician_name) values('Ария')");
            while(resultSet.next()){
                System.out.println(resultSet.getString("musician_name"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}