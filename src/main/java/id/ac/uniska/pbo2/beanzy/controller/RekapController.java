/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.controller;

import id.ac.uniska.pbo2.beanzy.dao.DataAksesException;
import id.ac.uniska.pbo2.beanzy.dao.RekapDao;
import id.ac.uniska.pbo2.beanzy.model.RekapMenu;
import id.ac.uniska.pbo2.beanzy.util.EksporCsv;
import id.ac.uniska.pbo2.beanzy.util.Format;
import id.ac.uniska.pbo2.beanzy.view.PanelRekapMenu;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

/**
 *
 * @author MyBook Hype AMD
 */

/** Menampilkan rekap penjualan per menu dan mengekspornya ke CSV. */
public class RekapController {
    
    private final RekapDao dao;
    private final PanelRekapMenu view;

    public RekapController(RekapDao dao, PanelRekapMenu view) {
        this.dao = dao;
        this.view = view;

        LocalDate hariIni = LocalDate.now();
        view.setRentang(Format.tanggal(hariIni.withDayOfMonth(1)), Format.tanggal(hariIni));
        view.getTampilkanButton().addActionListener(e -> segarkan());
        view.getEksporButton().addActionListener(e -> ekspor());
        view.getHariIniButton().addActionListener(e -> pilihRentang(LocalDate.now()));
        view.getMingguIniButton().addActionListener(e -> pilihRentang(
                LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))));
        view.getBulanIniButton().addActionListener(e -> pilihRentang(
                LocalDate.now().withDayOfMonth(1)));
    }
    
    public void segarkan() {
        try {
            tampilkan();
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(e.getMessage());
        }
    }
    
    /** Mengisi rentang dari tanggal awal sampai hari ini, lalu langsung menampilkan rekap. */
    private void pilihRentang(LocalDate dari) {
        view.setRentang(Format.tanggal(dari), Format.tanggal(LocalDate.now()));
        segarkan();
    }

    private void tampilkan() {
        LocalDate dari;
        LocalDate sampai;
        try {
            dari = Format.parseTanggal(view.getDari());
            sampai = Format.parseTanggal(view.getSampai());
        } catch (DateTimeParseException e) {
            view.tampilkanPeringatan("Tanggal harus berformat dd/mm/yyyy, contoh 01/12/2026.");
            return;
        }
        if (dari.isAfter(sampai)) {
            view.tampilkanPeringatan("Tanggal awal tidak boleh setelah tanggal akhir.");
            return;
        }

        List<RekapMenu> rekap = dao.rekapMenu(dari, sampai);
        view.tampilkanRekap(rekap);

        int totalPorsi = rekap.stream().mapToInt(RekapMenu::jumlah).sum();
        long totalPendapatan = rekap.stream().mapToLong(RekapMenu::pendapatan).sum();
        view.tampilkanRingkasan(rekap.size() + " menu terjual, " + totalPorsi
                + " porsi, pendapatan " + Format.rupiah(totalPendapatan) + " (sebelum diskon)");
    }

    private void ekspor() {
        Path file = view.pilihFileCsv("rekap_menu.csv");
        if (file == null) {
            return;
        }
        try {
            EksporCsv.tulis(view.getModel(), file);
            view.tampilkanInfo("Rekap disimpan ke " + file.getFileName() + ".");
        } catch (IOException e) {
            view.tampilkanKesalahan("Rekap gagal disimpan: " + e.getMessage());
        }
    }
}
