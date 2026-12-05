package com.edutech.progressive.dao;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Warehouse;

public class WarehouseDAOImpl implements WarehouseDAO {
    @Override 
    public int addWarehouse(Warehouse warehouse) throws SQLException{
        Connection connection = DatabaseConnectionManager.getConnection();
        String queryString = "INSERT INTO warehouse (supplier_id, warehouse_name, location, capacity) VALUES (?,?,?,?)";
        PreparedStatement pStatement = connection.prepareStatement(queryString,Statement.RETURN_GENERATED_KEYS);
        pStatement.setInt(1,warehouse.getSupplierId());
        pStatement.setString(2,warehouse.getWarehouseName());
        pStatement.setString(3,warehouse.getLocation());
        pStatement.setInt(4,warehouse.getCapacity());
        pStatement.executeUpdate();
        ResultSet rs = pStatement.getGeneratedKeys();
        if(rs.next()){
            int generatedId= rs.getInt(1);
            warehouse.setWarehouseId(generatedId);
            return generatedId;
        }
        return -1;
    }
    @Override
    public Warehouse getWarehouseById(int warehouseId) throws SQLException{
        Connection connection= DatabaseConnectionManager.getConnection();
        String queryString = "SELECT * FROM warehouse WHERE warehouse_id =?";
        PreparedStatement pStatement = connection.prepareStatement(queryString);
        pStatement.setInt(1,warehouseId);
        ResultSet rs = pStatement.executeQuery();
        if(rs.next()){
            Warehouse warehouse = new Warehouse();
            warehouse.setWarehouseId(rs.getInt("warehouse_id"));
            warehouse.setSupplierId(rs.getInt("supplier_id"));
            warehouse.setWarehouseName(rs.getString("warehouse_name"));
            warehouse.setLocation(rs.getString("location"));
            warehouse.setCapacity(rs.getInt("capacity"));
            return warehouse;

        }
        return null;
    }
    @Override 
    public void updateWarehouse(Warehouse warehouse) throws SQLException{
        Connection connection = DatabaseConnectionManager.getConnection();
        String queryString= "UPDATE warehouse SET supplier_id = ?, warehouse_name = ?, location = ?, capacity = ? WHERE warehouse_id = ?";
        PreparedStatement pStatement= connection.prepareStatement(queryString);
        pStatement.setInt(1,warehouse.getSupplierId());
        pStatement.setString(2,warehouse.getWarehouseName());
        pStatement.setString(3, warehouse.getLocation());
        pStatement.setInt(4,warehouse.getCapacity());
        pStatement.setInt(5,warehouse.getWarehouseId());
        pStatement.executeUpdate();
    }
    @Override 
    public void deleteWarehouse(int warehouseId) throws SQLException{
        Connection connection = DatabaseConnectionManager.getConnection();
        String queryString= "DELETE FROM warehouse WHERE warehouse_id = ?";
        PreparedStatement pStatement= connection.prepareStatement(queryString);
        pStatement.setInt(1,warehouseId);
        pStatement.executeUpdate();
    }
    @Override
    public List<Warehouse> getAllWarehouse() throws SQLException{
        Connection connection = DatabaseConnectionManager.getConnection();
        String queryString = "SELECT * FROM warehouse";
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(queryString);
        List<Warehouse> warehouses = new ArrayList<>();
        while(rs.next()){
            Warehouse warehouse = new Warehouse();
            warehouse.setWarehouseId(rs.getInt("warehouse_id"));
            warehouse.setSupplierId(rs.getInt("supplier_id"));
            warehouse.setWarehouseName(rs.getString("warehouse_name"));
            warehouse.setLocation(rs.getString("location"));
            warehouse.setCapacity(rs.getInt("capacity"));
            warehouses.add(warehouse);

        }
        return warehouses;

    }


}
