
package com.alumni.dao;

import java.sql.*;
import java.util.*;

import com.alumni.model.Alumni;
import com.alumni.util.DBUtil;

public class AlumniDAO {

    public boolean register(Alumni a) {

        String sql = "INSERT INTO alumni_users "
            + "(username,password,email,batch,company,city,mentoring) "
            + "VALUES(?,?,?,?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, a.getUsername());
            ps.setString(2, a.getPassword());
            ps.setString(3, a.getEmail());
            ps.setString(4, a.getBatch());
            ps.setString(5, a.getCompany());
            ps.setString(6, a.getCity());
            ps.setString(7, a.getMentoring());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean login(String username, String password) {

        String sql = "SELECT * FROM alumni_users "
                   + "WHERE username=? AND password=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Alumni> getAllAlumni() {

        List<Alumni> list = new ArrayList<>();

        String sql = "SELECT * FROM alumni_users";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Alumni a = new Alumni();

                a.setUsername(rs.getString("username"));
                a.setEmail(rs.getString("email"));
                a.setBatch(rs.getString("batch"));
                a.setCompany(rs.getString("company"));
                a.setCity(rs.getString("city"));
                a.setMentoring(rs.getString("mentoring"));

                list.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
