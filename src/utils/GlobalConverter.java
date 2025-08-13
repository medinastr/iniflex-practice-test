package utils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GlobalConverter {

    public static String toBrazilFormDate(LocalDate date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return date.format(formatter);
    }

    public static String formatDecimal(BigDecimal decimal) {
        String string = decimal.setScale(2, BigDecimal.ROUND_HALF_UP).toString();
        string = string.replace(".", ",");

        int posVirgula = string.indexOf(",");
        String parteInteira = string.substring(0, posVirgula);
        String decimalPart = string.substring(posVirgula);

        StringBuilder sb = new StringBuilder(parteInteira);
        for (int i = sb.length() - 3; i > 0; i -= 3) {
            sb.insert(i, ".");
        }

        return sb + decimalPart;
    }
}
