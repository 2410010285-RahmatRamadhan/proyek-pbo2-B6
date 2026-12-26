/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import org.junit.jupiter.api.Test;

/**
 *
 * @author MyBook Hype AMD
 */
class FormatTest {
    
    @Test
    void tanggalDiformatDdMmYyyy() {
        assertEquals("01/12/2026", Format.tanggal(LocalDate.of(2026, 12, 1)));
    }
    
    @Test
    void tanggalNullMenjadiTeksKosong() {
        assertEquals("", Format.tanggal(null));
    }
    
    @Test
    void parseTanggalValidMemangkasSpasi() {
        assertEquals(LocalDate.of(2026, 12, 1), Format.parseTanggal(" 01/12/2026 "));
    }
    
    @Test
    void parseTanggalYangTidakAdaDitolak() {
        assertThrows(DateTimeParseException.class, () -> Format.parseTanggal("31/02/2026"));
    }
    
    @Test
    void parseTanggalFormatSalahDitolak() {
        assertThrows(DateTimeParseException.class, () -> Format.parseTanggal("2026-12-01"));
    }
    
    @Test
    void rupiahMemakaiTitikPemisahRibuan() {
        assertEquals("Rp125.000", Format.rupiah(125000));
        assertEquals("Rp0", Format.rupiah(0));
    }
}
