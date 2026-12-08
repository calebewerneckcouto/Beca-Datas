package application.javatime;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Conceitos:
 *  - Data-[hora] local : ano-mês-dia-[hora] SEM fuso horário  -> LocalDate, LocalDateTime
 *  - Data-hora global  : ano-mês-dia-hora COM fuso horário    -> Instant
 *  - Duração           : tempo decorrido entre duas data-horas -> Duration
 *
 * Padrão ISO 8601
 *  Local : 2022-07-21 | 2022-07-21T14:52 | 2022-07-22T14:52:09 | 2022-07-22T14:52:09.4073
 *  Global: 2022-07-23T14:52:09Z | 2022-07-23T14:52:09.254935Z | 2022-07-23T14:52:09-03:00
 *
 * Instanciação:
 *  - (agora) -> Data-hora
 *  - Texto ISO 8601 -> Data-hora
 *  - Texto formato customizado -> Data-hora
 *  - dia, mês, ano, [horário] -> Data-hora local
 */
public class Program04Instanciacao {

    public static void main(String[] args) {

        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        // (agora) -> Data-hora
        LocalDate d01 = LocalDate.now();
        LocalDateTime d02 = LocalDateTime.now();
        Instant d03 = Instant.now();

        // Texto ISO 8601 -> Data-hora
        LocalDate d04 = LocalDate.parse("2022-07-20");
        LocalDateTime d05 = LocalDateTime.parse("2022-07-20T01:30:26");
        Instant d06 = Instant.parse("2022-07-20T01:30:26Z");
        Instant d07 = Instant.parse("2022-07-20T01:30:26-03:00");

        // Texto formato customizado -> Data-hora
        LocalDate d08 = LocalDate.parse("20/07/2022", fmt1);
        LocalDateTime d09 = LocalDateTime.parse("20/07/2022 01:30", fmt2);

        // dia, mês, ano, [horário] -> Data-hora local
        LocalDate d10 = LocalDate.of(2022, 7, 20);
        LocalDateTime d11 = LocalDateTime.of(2022, 7, 20, 1, 30);

        System.out.println("d01 = " + d01);
        System.out.println("d02 = " + d02);
        System.out.println("d03 = " + d03);
        System.out.println("d04 = " + d04);
        System.out.println("d05 = " + d05);
        System.out.println("d06 = " + d06);
        System.out.println("d07 = " + d07);
        System.out.println("d08 = " + d08);
        System.out.println("d09 = " + d09);
        System.out.println("d10 = " + d10);
        System.out.println("d11 = " + d11);
    }
}
