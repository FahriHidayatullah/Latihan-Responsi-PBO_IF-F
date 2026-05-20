/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecruitController implements RecruitDAO {
    
    @Override
    public void add(Kandidat k) {
        String sql = "INSERT INTO recruit (nama, path, writing, coding, interview, score, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getNama());
            ps.setString(2, k.getPath());
            ps.setInt(3, k.getWriting());
            ps.setInt(4, k.getCoding());
            ps.setInt(5, k.getInterview());
            ps.setDouble(6, k.getScore());
            ps.setString(7, k.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error Add: " + e.getMessage());
        }
    }

    @Override
    public List<Kandidat> getAll() {
        List<Kandidat> list = new ArrayList<>();
        String sql = "SELECT * FROM recruit";
        try (Connection conn = Connector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Kandidat k;
                String path = rs.getString("path");
                if (path.equalsIgnoreCase("Android Developer")) {
                    k = new AndroidDeveloper(rs.getString("nama"), rs.getInt("writing"), rs.getInt("coding"), rs.getInt("interview"));
                } else {
                    k = new WebDeveloper(rs.getString("nama"), rs.getInt("writing"), rs.getInt("coding"), rs.getInt("interview"));
                }
                k.setId(rs.getInt("id"));
                list.add(k);
            }
        } catch (SQLException e) {
            System.err.println("Error Get All: " + e.getMessage());
        }
        return list;
    }

    @Override
    public void update(Kandidat k) {
        String sql = "UPDATE recruit SET nama=?, path=?, writing=?, coding=?, interview=?, score=?, status=? WHERE id=?";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getNama());
            ps.setString(2, k.getPath());
            ps.setInt(3, k.getWriting());
            ps.setInt(4, k.getCoding());
            ps.setInt(5, k.getInterview());
            ps.setDouble(6, k.getScore());
            ps.setString(7, k.getStatus());
            ps.setInt(8, k.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error Update: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM recruit WHERE id=?";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error Delete: " + e.getMessage());
        }
    }
}
