/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionMySql;
import modelo.Vendedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Andres
 */
public class VendedorDAO {

    public List<Vendedor> listarVendedores() {

        List<Vendedor> lista = new ArrayList<>();

        String sql = "SELECT * FROM table_vendedor";

        try (
                Connection con = ConexionMySql.getConnection(); 
                Statement st = con.createStatement(); 
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Vendedor v = new Vendedor();

                v.setIdVendedor(rs.getInt("idVendedor"));
                v.setNombreVendedor(rs.getString("nombreVendedor"));
                v.setPassword(rs.getString("password"));

                lista.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Vendedor login(String usuario, String clave) {

        String sql = """
                 SELECT *
                 FROM table_vendedor
                 WHERE nombreVendedor=? AND password=?
                 """;

        try (
                Connection con = ConexionMySql.getConnection(); 
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, clave);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Vendedor(
                        rs.getInt("idVendedor"),
                        rs.getString("nombreVendedor"),
                        rs.getString("password")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
