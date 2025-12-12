package bd;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class basededatos {

    public static void crearTabla() {
        String sql = """
        CREATE TABLE IF NOT EXISTS Ranking (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            nombre TEXT NOT NULL,
            equipo INT NOT NULL,
            vida INT NOT NULL
        );
        """;

        try (Connection con = ConexionBD.getConnection()) {
            Statement st = con.createStatement();
            st.executeUpdate(sql);
            System.out.println("Tabla de soldados lista");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void insertarSoldado(String nombre, int vida, int equipo) {
        String sql = "INSERT INTO Ranking (nombre, vida, equipo) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setInt(2, vida);
            ps.setInt(3, equipo);
            ps.executeUpdate();
            System.out.println("Soldado insertado");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void listaRanking() {
        String sql = "SELECT * FROM Ranking ORDER BY vida DESC";

        try (Connection con = ConexionBD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("nombre") + " | " +
                    rs.getInt("vida") + " | " +
                    rs.getString("equipo")
            );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void guardarRanking(ArrayList<String> nombres, ArrayList<Integer> vidas, ArrayList<String> equipos) {
        // 1. Crear una lista temporal para ordenar
        class TempSoldado {
            String nombre;
            int vida;
            String equipo;
            TempSoldado(String n, int v, String e) {
                nombre = n;
                vida = v;
                equipo = e;
            }
        }
        ArrayList<TempSoldado> lista = new ArrayList<>();
        for (int i = 0; i < nombres.size(); i++) {
            lista.add(new TempSoldado(nombres.get(i), vidas.get(i), equipos.get(i)));
        }
        lista.sort((a, b) -> b.vida - a.vida);
        String borrar = "DELETE FROM Ranking";
        String insert = "INSERT INTO Ranking(nombre, vida, equipo) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.getConnection();
             Statement st = con.createStatement();
             PreparedStatement ps = con.prepareStatement(insert)) {

            st.executeUpdate(borrar);
            for (TempSoldado s : lista) {
                ps.setString(1, s.nombre);
                ps.setInt(2, s.vida);
                ps.setString(3, s.equipo);
                ps.executeUpdate();
            }
            System.out.println("Ranking GUARDADO en orden correcto.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
