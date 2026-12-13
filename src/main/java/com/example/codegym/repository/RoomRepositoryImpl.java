package com.example.codegym.repository;

import com.example.codegym.config.DBContext;
import com.example.codegym.model.PaymentMethod;
import com.example.codegym.model.Room;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomRepositoryImpl implements RoomRepository{

    @Override
    public List<Room> getAll() throws SQLException {
        String sql = "select ROW_NUMBER() OVER (ORDER BY r.id ASC) AS stt, r.*,p.payment_name\n" +
                "from room r\n" +
                "join payment_method p\n" +
                "on r.payment_id = p.id";
        List<Room> rooms = new ArrayList<>();

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rooms.add(mapRow(rs));
                }
            }
        }

        return rooms;
    }

    @Override
    public List<Room> findByKeyword(String keyword) throws SQLException {

        String sql = "select ROW_NUMBER() OVER (ORDER BY r.id ASC) AS stt, r.*,p.payment_name\n" +
                "from room r\n" +
                "join payment_method p\n" +
                "on r.payment_id = p.id";
        String where=    buildWhere( keyword) ;
        sql = sql + where;
        List<Room> rooms = new ArrayList<>();

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (keyword != null && !keyword.isBlank()) {
                int index = 1;
                String pattern = "%" + keyword.trim() + "%";

                ps.setString(index++, pattern);
                ps.setString(index++, pattern);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rooms.add(mapRow(rs));
                }
            }
        }

        return rooms;
    }
    private String buildWhere(String keyword) {
        StringBuilder sql = new StringBuilder(" WHERE 1=1 ");

        if (keyword != null && !keyword.isBlank()) {
            sql.append(" AND (hire_fullname LIKE ? OR mobile LIKE ?) ");
        }

        return sql.toString();
    }

    @Override
    public boolean create(Room room) throws SQLException {
        String sql = """
                insert into room (hire_fullname,mobile,start_date,payment_id,note)
                 value(?,?,?,?,?)
                """;
        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            //java.sql.Date sqlDate = new java.sql.Date(room.getStartDate());

            Date sqlDate = Date.valueOf(room.getStartDate());
            ps.setString(1, room.getHireFullName());
            ps.setString(2, room.getMobile());
            ps.setDate(3, sqlDate);
            ps.setInt(4, room.getPaymentId());
            ps.setString(5, room.getNote());

            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                return false;
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    room.setId(keys.getInt(1));
                }
            }

            return true;
        }
    }


    @Override
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM room WHERE id = ?";

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<PaymentMethod> getAllPaymentMethod() throws SQLException{

        String sql = "select * from payment_method";
        List<PaymentMethod> paymentMethods = new ArrayList<>();

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PaymentMethod paymentMethod = new PaymentMethod();
                    paymentMethod.setId(rs.getInt("id"));
                    paymentMethod.setPaymentName(rs.getString("payment_name"));
                    paymentMethods.add(paymentMethod);
                }
            }
        }

        return paymentMethods;
    }

    private Room mapRow(ResultSet rs) throws SQLException {
        Room room = new Room();

        room.setId(rs.getInt("id"));
        room.setHireFullName(rs.getString("hire_fullname"));
        room.setMobile(rs.getString("mobile"));
        //product.setStartDate(rs.getDate("start_date"));
        room.setPaymentId(rs.getInt("payment_id"));
        room.setPaymentName(rs.getString("payment_name"));
        room.setNote(rs.getString("note"));
        room.setStt(rs.getInt("stt"));

        Timestamp createdAt = rs.getTimestamp("start_date");
        if (createdAt != null) {
            room.setStartDate(createdAt.toLocalDateTime().toLocalDate());
        }

        return room;
    }
}
