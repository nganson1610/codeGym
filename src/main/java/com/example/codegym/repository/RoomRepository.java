package com.example.codegym.repository;

import com.example.codegym.model.PaymentMethod;
import com.example.codegym.model.Room;

import java.sql.SQLException;
import java.util.List;

public interface RoomRepository {
    public List<Room> getAll() throws SQLException;
    boolean create(Room room) throws SQLException;

    public  List<PaymentMethod> getAllPaymentMethod() throws SQLException;
}
