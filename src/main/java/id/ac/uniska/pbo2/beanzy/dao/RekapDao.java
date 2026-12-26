/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.dao;

import id.ac.uniska.pbo2.beanzy.model.RekapMenu;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author MyBook Hype AMD
 */

/** Query ringkasan penjualan dengan GROUP BY. */
public interface RekapDao {
    
    /** Rekap per menu untuk penjualan SELESAI pada rentang tanggal (inklusif). */
    List<RekapMenu> rekapMenu(LocalDate dari, LocalDate sampai);
}
