import java.util.ArrayList;
import java.util.List;

/**
 * Solução de exercícios relacionados ao calendário Gregoriano.
 *
 * <p>O programa realiza dois estudos:
 * <ul>
 *     <li>identifica intervalos entre meses cujo número de dias é múltiplo de 7;</li>
 *     <li>identifica os anos que começam em um domingo.</li>
 * </ul>
 *
 * <p>O calendário Gregoriano foi adotado a partir de 1582. Para o cálculo
 * dos anos que começam no domingo, o programa utiliza 1587 como primeiro
 * ano conhecido cujo dia 1º de janeiro foi um domingo.
 *
 * @author Hamilton
 */
public class Solution {
    /**
     * Calcula a quantidade total de dias entre dois meses.
     *
     * <p>O cálculo considera o mês inicial e todos os meses seguintes até,
     * mas não incluindo, {@code month2}.
     *
     * <p>O parâmetro {@code leap} determina qual tabela de dias será utilizada:
     * {@code 0} para ano não-bissexto e {@code 1} para ano bissexto.
     *
     * @param month1 mês inicial, de 1 a 12
     * @param month2 mês final, de 1 a 12
     * @param leap indicador de ano bissexto ({@code 0} ou {@code 1})
     * @return quantidade total de dias entre os meses
     */
    private static int numberOfDaysFromMonthToMonth(int month1, int month2, int leap) {
        final int[][] daysOfMonth = {
                {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31},
                {0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31}
        };

        int total = 0;

        for (int i = month1; i < month2; i++) {
            total += daysOfMonth[leap][i];
        }

        return total;
    }

    /**
     * Retorna o nome de um mês.
     *
     * @param month número do mês, de 1 (janeiro) a 12 (dezembro)
     * @return nome do mês em português
     */
    private static String monthName(int month) {
        String[] name = {
                "", "janeiro", "fevereiro", "março", "abril", "maio", "junho",
                "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"
        };

        return name[month];
    }

    /**
     * Retorna uma descrição do tipo de ano correspondente ao indicador
     * informado.
     *
     * @param leap indicador de ano bissexto; {@code 0} representa ano
     *             não-bissexto e qualquer valor diferente de {@code 0}
     *             representa ano bissexto
     * @return {@code "não-bissexto"} ou {@code "bissexto"}
     */
    private static String isLeap(int leap) {
        return (leap == 0) ? "não-bissexto" : "bissexto";
    }

    /**
     * Determina se um determinado ano é bissexto segundo as regras
     * do calendário Gregoriano.
     *
     * <p>Um ano é bissexto quando:
     * <ul>
     *     <li>é divisível por 400; ou</li>
     *     <li>é divisível por 4, mas não por 100.</li>
     * </ul>
     *
     * @param year ano a ser analisado
     * @return {@code true} se o ano for bissexto; {@code false} caso contrário
     */
    private static boolean isLeapYear(int year) {
        return (year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0));
    }

    /**
     * Calcula a quantidade de dias transcorridos entre dois anos,
     * considerando os anos bissextos.
     *
     * <p>O intervalo considerado começa em {@code yearBegins} e termina
     * imediatamente antes de {@code yearEnds}.
     *
     * <p>Um ano comum possui 365 dias e um ano bissexto possui 366.
     *
     * @param yearBegins primeiro ano do intervalo
     * @param yearEnds limite superior do intervalo, não incluído
     * @return quantidade total de dias no intervalo
     */
    private int leapYearOn(int yearBegins, int yearEnds) {
        int total = 0;

        for (int i = yearBegins; i < yearEnds; i++) {
            if (isLeapYear(i)) total++;
            total++;
        }

        return total;
    }

    /**
     * Encontra todos os anos, a partir de 1587, cujo dia 1º de janeiro
     * cai em um domingo.
     *
     * <p>O cálculo utiliza o deslocamento do dia da semana provocado
     * pela duração de cada ano:
     * <ul>
     *     <li>ano comum: o dia da semana avança 1 posição;</li>
     *     <li>ano bissexto: o dia da semana avança 2 posições.</li>
     * </ul>
     *
     * <p>Como 1º de janeiro de 1587 foi um domingo, o algoritmo começa
     * com {@code day = 0}, onde zero representa domingo.
     *
     * @param yearEnds último ano a ser analisado, inclusive
     * @return lista dos anos cujo dia 1º de janeiro cai em um domingo
     */
    private static List<Integer> yearsBeginsOnSunday(int yearEnds) {
        final int FIRST_SUNDAY_GREGORIAN = 1587;
        List<Integer> years = new ArrayList<>();
        int day = 0; // domingo

        for (int year = FIRST_SUNDAY_GREGORIAN; year <= yearEnds; year++) {
            if (day == 0)
                years.add(year);

            /*
             * Um ano comum possui 365 dias:
             *     365 % 7 = 1
             *
             * Um ano bissexto possui 366 dias:
             *     366 % 7 = 2
             *
             * Portanto, o primeiro dia do ano seguinte avança
             * uma posição em anos comuns e duas em anos bissextos.
             */
            day = (day + (isLeapYear(year) ? 2 : 1)) % 7;
        }

        return years;
    }

    /**
     * Executa os cálculos e apresenta os resultados no console.
     *
     * <p>Primeiramente são analisados os intervalos entre meses para anos
     * comuns e bissextos. Em seguida são exibidos os anos, desde 1587,
     * cujo dia 1º de janeiro cai em um domingo.
     *
     * @param args argumentos da linha de comando, não utilizados
     */
    public static void main(String[] args) {
        for (int leap = 0; leap <= 1; leap++) {
            System.out.println();

            for (int month = 1; month <= 12; month++) {
                System.out.print("\nComeçando em " + monthName(month) +
                        "(" + isLeap(leap) + "): ");

                boolean found = false;

                for (int i = month + 1; i <= 12; i++) {
                    int numberOfDays =
                            numberOfDaysFromMonthToMonth(month, i, leap);

                    if (numberOfDays % 7 == 0) {
                        System.out.print(monthName(i) +
                                "(" + numberOfDays + ")   ");
                        found = true;
                    }
                }

                if (!found)
                    System.out.print("nenhuma outra");
            }
        }

        System.out.println(
                "\n\nDo início do calendário Gregoriano, " +
                        "os anos que começam no domingo são:");

        List<Integer> sundays = yearsBeginsOnSunday(2026);
        for (Integer sunday : sundays) {
            System.out.print(sunday + " ");
        }

        System.out.println("\nSão exatamente " + sundays.size() + " anos.");
    }
}
