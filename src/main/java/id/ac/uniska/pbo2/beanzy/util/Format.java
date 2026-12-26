/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.util;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;

/**
 *
 * @author MyBook Hype AMD
 */
public final class Format {
    
    private static final DateTimeFormatter TANGGAL =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final NumberFormat ANGKA =
            NumberFormat.getIntegerInstance(Locale.forLanguageTag("id-ID"));
    
    private Format() {
        // kelas utilitas, tidak perlu dibuat object-nya
    }
    
    public static String tanggal(LocalDate tanggal) {
        return tanggal == null ? "" : TANGGAL.format(tanggal);
    }
    
    public static LocalDate parseTanggal(String teks) {
        return LocalDate.parse(teks.trim(), TANGGAL);
    }
    
    public static String rupiah(long nilai) {
        return "Rp" + ANGKA.format(nilai);
    }
}
