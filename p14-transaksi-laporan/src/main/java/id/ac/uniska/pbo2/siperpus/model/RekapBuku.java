/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.model;

/**
 *
 * @author USER
 */

/** Satu baris rekap peminjaman per buku. */
public record RekapBuku(String kode, String judul, int jumlahPinjam, long totalDenda) {}
