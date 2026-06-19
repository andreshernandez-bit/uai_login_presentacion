/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;

public class PruebaConexion {

    public static void main(String[] args) {

        try {

            Connection conexion = ConexionMySql.getConnection();

            if (conexion != null) {
                System.out.println("================================");
                System.out.println(" CONEXIÓN EXITOSA A MYSQL ");
                System.out.println("================================");
            }

            conexion.close();

        } catch (Exception e) {

            System.out.println("Error de conexión");
            e.printStackTrace();

        }

    }

}
