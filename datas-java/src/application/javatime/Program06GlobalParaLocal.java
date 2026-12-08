package application.javatime;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * Converter data-hora global para local:
 *   Data-hora global, timezone (sistema local) -> Data-hora local
 *
 * Obter dados de uma data-hora local:
 *   Data-hora local -> dia, mês, ano, horário
 *
 * Timezones: GMT/UTC ("Z", Zulu time). Outros fusos são relativos a ele:
 *   São Paulo GMT-3, Manaus GMT-4, Portugal GMT+1.
 *   Nomes comuns: "America/Sao_Paulo", "US/Pacific", ...
 *
 * Boa prática: armazene UTC, mostre local.
 */
public class Program06GlobalParaLocal {

    public static void main(String[] args) {

        // Lista todos os ZoneIds disponíveis (descomente se quiser ver):
        // for (String s : ZoneId.getAvailableZoneIds()) System.out.println(s);

        LocalDate d04 = LocalDate.parse("2022-07-20");
        LocalDateTime d05 = LocalDateTime.parse("2022-07-20T01:30:26");
        Instant d06 = Instant.parse("2022-07-20T01:30:26Z");

        // Global -> local
        LocalDate r1 = LocalDate.ofInstant(d06, ZoneId.systemDefault());
        LocalDate r2 = LocalDate.ofInstant(d06, ZoneId.of("Portugal"));
        LocalDateTime r3 = LocalDateTime.ofInstant(d06, ZoneId.systemDefault());
        LocalDateTime r4 = LocalDateTime.ofInstant(d06, ZoneId.of("Portugal"));
        LocalDateTime r5 = LocalDateTime.ofInstant(d06, ZoneId.of("America/Sao_Paulo"));

        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
        System.out.println("r3 = " + r3);
        System.out.println("r4 = " + r4);
        System.out.println("r5 = " + r5);

        // Obter dados de uma data-hora local
        System.out.println("d04 dia = " + d04.getDayOfMonth());
        System.out.println("d04 mês = " + d04.getMonthValue());
        System.out.println("d04 ano = " + d04.getYear());

        System.out.println("d05 hora = " + d05.getHour());
        System.out.println("d05 minutos = " + d05.getMinute());
    }
}
