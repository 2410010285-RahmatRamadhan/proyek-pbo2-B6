package id.ac.uniska.pbo2.beanzy.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** Mengubah angka menjadi teks rupiah, misalnya 15000 menjadi "Rp15.000". */
public final class FormatRupiah {

    private FormatRupiah() {
    }

    public static String format(BigDecimal nilai) {
        DecimalFormatSymbols simbol = new DecimalFormatSymbols(Locale.ROOT);
        simbol.setGroupingSeparator('.');
        simbol.setDecimalSeparator(',');
        return "Rp" + new DecimalFormat("#,##0", simbol).format(nilai);
    }
}
