package mediateca.controlador;

import mediateca.db.ConexionDB;
import mediateca.modelo.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.apache.log4j.Logger;

public class MaterialDAO {

    private static final Logger logger = Logger.getLogger(MaterialDAO.class);

    public String generarCodigo(String tipo) {
        String prefijo;
        switch (tipo.toUpperCase()) {
            case "LIBRO":   prefijo = "L";  break;
            case "REVISTA": prefijo = "R";  break;
            case "CDAUDIO": prefijo = "CD"; break;
            case "DVD":     prefijo = "D";  break;
            default:        prefijo = "X";  break;
        }
        String sql = "SELECT COUNT(*) FROM Material WHERE tipo = ?";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, tipo.toUpperCase());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int n = rs.getInt(1) + 1;
                String codigo = prefijo + String.format("%03d", n);
                logger.info("Código generado: " + codigo);
                return codigo;
            }
        } catch (SQLException e) {
            logger.error("Error al generar código: " + e.getMessage(), e);
        }
        return prefijo + "001";
    }

    public boolean agregarLibro(Libro libro) {
        Connection con = ConexionDB.getConexion();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps1 = con.prepareStatement("INSERT INTO Material(codigo,titulo,unidades,tipo) VALUES(?,?,?,?)");
            ps1.setString(1, libro.getCodigo()); ps1.setString(2, libro.getTitulo());
            ps1.setInt(3, libro.getUnidades()); ps1.setString(4, "LIBRO");
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement("INSERT INTO MaterialEscrito(codigo,editorial) VALUES(?,?)");
            ps2.setString(1, libro.getCodigo()); ps2.setString(2, libro.getEditorial());
            ps2.executeUpdate();

            PreparedStatement ps3 = con.prepareStatement("INSERT INTO Libro(codigo,ISBN,autor,num_paginas,anio_publicacion) VALUES(?,?,?,?,?)");
            ps3.setString(1, libro.getCodigo()); ps3.setString(2, libro.getISBN());
            ps3.setString(3, libro.getAutor()); ps3.setInt(4, libro.getNumPaginas());
            ps3.setInt(5, libro.getAnioPublicacion());
            ps3.executeUpdate();

            con.commit();
            logger.info("Libro agregado: " + libro.getCodigo());
            return true;
        } catch (SQLException e) {
            try { con.rollback(); } catch (SQLException ex) { logger.error("Rollback fallido", ex); }
            logger.error("Error al agregar libro: " + e.getMessage(), e);
            return false;
        } finally {
            try { con.setAutoCommit(true); } catch (SQLException e) { logger.error(e.getMessage(), e); }
        }
    }

    public boolean agregarRevista(Revista revista) {
        Connection con = ConexionDB.getConexion();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps1 = con.prepareStatement("INSERT INTO Material(codigo,titulo,unidades,tipo) VALUES(?,?,?,?)");
            ps1.setString(1, revista.getCodigo()); ps1.setString(2, revista.getTitulo());
            ps1.setInt(3, revista.getUnidades()); ps1.setString(4, "REVISTA");
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement("INSERT INTO MaterialEscrito(codigo,editorial) VALUES(?,?)");
            ps2.setString(1, revista.getCodigo()); ps2.setString(2, revista.getEditorial());
            ps2.executeUpdate();

            PreparedStatement ps3 = con.prepareStatement("INSERT INTO Revista(codigo,periodicidad,fecha_publicacion) VALUES(?,?,?)");
            ps3.setString(1, revista.getCodigo()); ps3.setString(2, revista.getPeriodicidad());
            ps3.setString(3, revista.getFechaPublicacion());
            ps3.executeUpdate();

            con.commit();
            logger.info("Revista agregada: " + revista.getCodigo());
            return true;
        } catch (SQLException e) {
            try { con.rollback(); } catch (SQLException ex) { logger.error("Rollback fallido", ex); }
            logger.error("Error al agregar revista: " + e.getMessage(), e);
            return false;
        } finally {
            try { con.setAutoCommit(true); } catch (SQLException e) { logger.error(e.getMessage(), e); }
        }
    }

    public boolean agregarCDAudio(CDAudio cd) {
        Connection con = ConexionDB.getConexion();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps1 = con.prepareStatement("INSERT INTO Material(codigo,titulo,unidades,tipo) VALUES(?,?,?,?)");
            ps1.setString(1, cd.getCodigo()); ps1.setString(2, cd.getTitulo());
            ps1.setInt(3, cd.getUnidades()); ps1.setString(4, "CDAUDIO");
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement("INSERT INTO MaterialAudiovisual(codigo,duracion,genero) VALUES(?,?,?)");
            ps2.setString(1, cd.getCodigo()); ps2.setInt(2, cd.getDuracion()); ps2.setString(3, cd.getGenero());
            ps2.executeUpdate();

            PreparedStatement ps3 = con.prepareStatement("INSERT INTO CDAudio(codigo,artista,num_canciones) VALUES(?,?,?)");
            ps3.setString(1, cd.getCodigo()); ps3.setString(2, cd.getArtista()); ps3.setInt(3, cd.getNumCanciones());
            ps3.executeUpdate();

            con.commit();
            logger.info("CDAudio agregado: " + cd.getCodigo());
            return true;
        } catch (SQLException e) {
            try { con.rollback(); } catch (SQLException ex) { logger.error("Rollback fallido", ex); }
            logger.error("Error al agregar CDAudio: " + e.getMessage(), e);
            return false;
        } finally {
            try { con.setAutoCommit(true); } catch (SQLException e) { logger.error(e.getMessage(), e); }
        }
    }

    public boolean agregarDVD(DVD dvd) {
        Connection con = ConexionDB.getConexion();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps1 = con.prepareStatement("INSERT INTO Material(codigo,titulo,unidades,tipo) VALUES(?,?,?,?)");
            ps1.setString(1, dvd.getCodigo()); ps1.setString(2, dvd.getTitulo());
            ps1.setInt(3, dvd.getUnidades()); ps1.setString(4, "DVD");
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement("INSERT INTO MaterialAudiovisual(codigo,duracion,genero) VALUES(?,?,?)");
            ps2.setString(1, dvd.getCodigo()); ps2.setInt(2, dvd.getDuracion()); ps2.setString(3, dvd.getGenero());
            ps2.executeUpdate();

            PreparedStatement ps3 = con.prepareStatement("INSERT INTO DVD(codigo,director) VALUES(?,?)");
            ps3.setString(1, dvd.getCodigo()); ps3.setString(2, dvd.getDirector());
            ps3.executeUpdate();

            con.commit();
            logger.info("DVD agregado: " + dvd.getCodigo());
            return true;
        } catch (SQLException e) {
            try { con.rollback(); } catch (SQLException ex) { logger.error("Rollback fallido", ex); }
            logger.error("Error al agregar DVD: " + e.getMessage(), e);
            return false;
        } finally {
            try { con.setAutoCommit(true); } catch (SQLException e) { logger.error(e.getMessage(), e); }
        }
    }

    public List<Material> listarMateriales() {
        List<Material> lista = new ArrayList<>();
        String sql = "SELECT * FROM Material ORDER BY tipo, codigo";
        try (Statement st = ConexionDB.getConexion().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Material m = construirMaterial(rs.getString("codigo"), rs.getString("tipo"));
                if (m != null) lista.add(m);
            }
            logger.info("Listado obtenido: " + lista.size() + " registros.");
        } catch (SQLException e) {
            logger.error("Error al listar: " + e.getMessage(), e);
        }
        return lista;
    }

    public Material buscarPorCodigo(String codigo) {
        String sql = "SELECT tipo FROM Material WHERE codigo = ?";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                logger.info("Material encontrado: " + codigo);
                return construirMaterial(codigo, rs.getString("tipo"));
            } else {
                logger.warn("No encontrado: " + codigo);
            }
        } catch (SQLException e) {
            logger.error("Error al buscar: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Material> buscarPorTitulo(String titulo) {
        List<Material> lista = new ArrayList<>();
        String sql = "SELECT codigo, tipo FROM Material WHERE titulo LIKE ?";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, "%" + titulo + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Material m = construirMaterial(rs.getString("codigo"), rs.getString("tipo"));
                if (m != null) lista.add(m);
            }
            logger.info("Búsqueda '" + titulo + "': " + lista.size() + " resultados.");
        } catch (SQLException e) {
            logger.error("Error en búsqueda: " + e.getMessage(), e);
        }
        return lista;
    }

    public boolean modificarMaterial(String codigo, String nuevoTitulo, int nuevasUnidades) {
        String sql = "UPDATE Material SET titulo=?, unidades=? WHERE codigo=?";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, nuevoTitulo);
            ps.setInt(2, nuevasUnidades);
            ps.setString(3, codigo);
            int filas = ps.executeUpdate();
            if (filas > 0) { logger.info("Modificado: " + codigo); return true; }
            else { logger.warn("No encontrado para modificar: " + codigo); return false; }
        } catch (SQLException e) {
            logger.error("Error al modificar: " + e.getMessage(), e);
            return false;
        }
    }

    public boolean borrarMaterial(String codigo) {
        String sql = "DELETE FROM Material WHERE codigo=?";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, codigo);
            int filas = ps.executeUpdate();
            if (filas > 0) { logger.info("Eliminado: " + codigo); return true; }
            else { logger.warn("No encontrado para eliminar: " + codigo); return false; }
        } catch (SQLException e) {
            logger.error("Error al borrar: " + e.getMessage(), e);
            return false;
        }
    }

    private Material construirMaterial(String codigo, String tipo) {
        try {
            Connection con = ConexionDB.getConexion();
            switch (tipo.toUpperCase()) {
                case "LIBRO": {
                    String sql = "SELECT m.titulo, m.unidades, me.editorial, l.ISBN, l.autor, l.num_paginas, l.anio_publicacion " +
                                 "FROM Material m JOIN MaterialEscrito me ON m.codigo=me.codigo " +
                                 "JOIN Libro l ON me.codigo=l.codigo WHERE m.codigo=?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, codigo);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) return new Libro(codigo, rs.getString("titulo"), rs.getInt("unidades"),
                            rs.getString("editorial"), rs.getString("ISBN"), rs.getString("autor"),
                            rs.getInt("num_paginas"), rs.getInt("anio_publicacion"));
                    break;
                }
                case "REVISTA": {
                    String sql = "SELECT m.titulo, m.unidades, me.editorial, r.periodicidad, r.fecha_publicacion " +
                                 "FROM Material m JOIN MaterialEscrito me ON m.codigo=me.codigo " +
                                 "JOIN Revista r ON me.codigo=r.codigo WHERE m.codigo=?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, codigo);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) return new Revista(codigo, rs.getString("titulo"), rs.getInt("unidades"),
                            rs.getString("editorial"), rs.getString("periodicidad"),
                            rs.getString("fecha_publicacion"));
                    break;
                }
                case "CDAUDIO": {
                    String sql = "SELECT m.titulo, m.unidades, ma.duracion, ma.genero, c.artista, c.num_canciones " +
                                 "FROM Material m JOIN MaterialAudiovisual ma ON m.codigo=ma.codigo " +
                                 "JOIN CDAudio c ON ma.codigo=c.codigo WHERE m.codigo=?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, codigo);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) return new CDAudio(codigo, rs.getString("titulo"), rs.getInt("unidades"),
                            rs.getInt("duracion"), rs.getString("genero"),
                            rs.getString("artista"), rs.getInt("num_canciones"));
                    break;
                }
                case "DVD": {
                    String sql = "SELECT m.titulo, m.unidades, ma.duracion, ma.genero, d.director " +
                                 "FROM Material m JOIN MaterialAudiovisual ma ON m.codigo=ma.codigo " +
                                 "JOIN DVD d ON ma.codigo=d.codigo WHERE m.codigo=?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, codigo);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) return new DVD(codigo, rs.getString("titulo"), rs.getInt("unidades"),
                            rs.getInt("duracion"), rs.getString("genero"), rs.getString("director"));
                    break;
                }
            }
        } catch (SQLException e) {
            logger.error("Error al construir objeto: " + e.getMessage(), e);
        }
        return null;
    }
}