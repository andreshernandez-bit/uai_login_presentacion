/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionMySql;
import modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Andres
 */
public class ClienteDAO {

    public List<Cliente> listarClientes() {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM table_cliente";

        try (
                Connection con = ConexionMySql.getConnection(); 
                Statement st = con.createStatement(); 
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Cliente c = new Cliente();

                c.setIdCliente(rs.getInt("idCliente"));
                c.setNombreCliente(rs.getString("Nombre_Cliente"));
                c.setApellidoCliente(rs.getString("Apellido_Cliente"));

                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
