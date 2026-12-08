# datas-java

Projeto IntelliJ com os exemplos dos materiais:

- **Date e Calendar** (Nelio Alves – educandoweb) → pacote `application.legado`
- **Trabalhando com data-hora** (Nelio Alves – DevSuperior) → pacote `application.javatime`

## Como abrir
IntelliJ IDEA → *File > Open* → selecione a pasta `datas-java`.
Se pedir, configure o SDK em *File > Project Structure > Project SDK* (Java 17+).
Depois é só clicar no ▶ ao lado do `main` de cada classe.

| Classe | Assunto |
|---|---|
| Program01DateCriacaoImpressao | Date, SimpleDateFormat, TimeZone GMT, ISO 8601 |
| Program02CalendarSomando | Calendar: somar unidade de tempo |
| Program03CalendarObtendo | Calendar: obter minuto/mês |
| Program04Instanciacao | LocalDate, LocalDateTime, Instant: now, parse, of |
| Program05Formatacao | DateTimeFormatter: ISO e customizado |
| Program06GlobalParaLocal | Instant → local com ZoneId; obter dia/mês/ano |
| Program07Calculos | plus/minus, Duration, ChronoUnit |

**Boa prática:** armazene UTC, mostre local.
