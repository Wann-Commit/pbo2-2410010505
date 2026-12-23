/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao.jdbc;

/**
 *
 * @author USER
 */
import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AnggotaDaoJdbc implements AnggotaDao {

    private static final String SELECT = "SELECT id, npm, nama, prodi, email FROM anggota";

    @Override
    public List<Anggota> semua() {
        return query(SELECT + " ORDER BY npm");
    }

    @Override
    public List<Anggota> cari(String kataKunci) {
        String pola = "%" + kataKunci + "%";
        return query(SELECT + " WHERE npm LIKE ? OR nama LIKE ? ORDER BY npm", pola, pola);
    }

    @Override
    public Anggota cariId(int id) {
        List<Anggota> hasil = query(SELECT + " WHERE id = ?", id);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Anggota cariNpm(String npm) {
        List<Anggota> hasil = query(SELECT + " WHERE npm = ?", npm);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Anggota tambah(Anggota a) {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.buka(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isiParameter(ps, a.npm(), a.nama(), a.prodi(), a.email());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return a.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Anggota " + a.npm() + " gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Anggota a) {
        String sql = "UPDATE anggota SET npm = ?, nama = ?, prodi = ?, email = ? WHERE id = ?";
        try (Connection conn = Database.buka(); PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, a.npm(), a.nama(), a.prodi(), a.email(), a.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Anggota " + a.npm() + " gagal diubah.", e);
        }
    }

    @Override
    public void hapus(int id) {
        try (Connection conn = Database.buka(); PreparedStatement ps = conn.prepareStatement("DELETE FROM anggota WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException(
                    "Anggota tidak dapat dihapus karena sudah memiliki riwayat peminjaman.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Anggota gagal dihapus.", e);
        }
    }

    private List<Anggota> query(String sql, Object... parameter) {
        try (Connection conn = Database.buka(); PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                List<Anggota> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new Anggota(rs.getInt("id"), rs.getString("npm"),
                            rs.getString("nama"), rs.getString("prodi"), rs.getString("email")));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal dibaca.", e);
        }
    }

    private static void isiParameter(PreparedStatement ps, Object... nilai) throws SQLException {
        for (int i = 0; i < nilai.length; i++) {
            ps.setObject(i + 1, nilai[i]);
        }
    }
}
