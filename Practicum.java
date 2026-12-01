import java.util.Scanner;

public class Practicum {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean isTrafficLightGreen = false; // эта переменная отвечает за зелёный сигнал светофора

        boolean isVehicleApproaching = false; // эта переменная отвечает за приближающийся транспорт

        // Правило 1: дорогу переходят на пешеходном переходе или в другом разрешённом месте.
        System.out.println("Вы находитесь около пешеходного перехода (да/нет)?");
        String onCrosswalk = scanner.nextLine();
        boolean isOnCrosswalk = onCrosswalk.equals("да"); // эта переменная отвечает за пешеходный переход, проверьте, ответил ли пользователь утвердительно

        if (isOnCrosswalk) {
            // Если пешеход находится на пешеходном переходе, смотрим сигнал светофора.
            // На красный свет переходить нельзя, поэтому при отказе дальше ничего не спрашиваем.
            System.out.println("Горит ли зелёный сигнал светофора (да/нет)?");
            String trafficLightGreen = scanner.nextLine();
            isTrafficLightGreen = trafficLightGreen.equals("да");
            if (!isTrafficLightGreen) {
                // Если светофор красный:
                System.out.println("Не переходите дорогу на красный свет светофора!");
            }
        } else {
            // Вне перехода сначала проверяем транспорт (правило 2).
            // Если автомобиль уже приближается, переход небезопасен и остальные вопросы не нужны.
            System.out.println("Видите ли вы приближающиеся автомобили (да/нет)?");
            String vehicleApproaching = scanner.nextLine();
            isVehicleApproaching = vehicleApproaching.equals("да");
            if (isVehicleApproaching) {
                // Если к пешеходу приближается транспортное средство:
                System.out.println("Дождитесь, пока проедет транспортное средство!");
            }
        }

        boolean isSafePlace = false; // эта переменная отвечает за то, безопасное ли место перехода

        // Правило 4 — про перебежку вне перехода. На самом переходе место уже разрешено,
        // там решает только светофор. Если вне перехода едет машина, дальше тоже не спрашиваем:
        // переход уже небезопасен, а число полос в этом тесте не придёт.
        if (!isOnCrosswalk && !isVehicleApproaching) {
            // Проверка на перебежку дороги в небезопасном месте.
            // Кодовые буквы: П — поворот, Х — перекрёсток, А — остановка.
            System.out.println("Находится ли вблизи вас поворот (П), остановка (А), перекрёсток (Х) или нет?");
            String unsafePlaceType = scanner.nextLine();
            switch (unsafePlaceType) {
                case "П":
                    System.out.println("Не перебегайте дорогу вблизи поворотов!");
                    break;
                case "Х":
                    System.out.println("Не перебегайте дорогу вблизи перекрестков!");
                    break;
                case "А":
                    System.out.println("Не перебегайте дорогу вблизи остановок общественного транспорта!");
                    break;
                default:
                    isSafePlace = true;
                    break;
            }
        }

        // Одно решение по всем ответам.
        // На переходе достаточно зелёного света: место там уже проверено тем, что это переход.
        // Вне перехода не должно быть машин, и рядом не должно быть поворота, перекрёстка или остановки.
        if ((isOnCrosswalk && isTrafficLightGreen)
                || (!isOnCrosswalk && !isVehicleApproaching && isSafePlace)) {
            System.out.println("Вы можете перейти дорогу!");
            System.out.println("Сколько полос движения на дороге?");
            // Число читаем строкой: nextInt() падает с NoSuchElementException,
            // если вопрос задан, а числа во вводе уже нет.
            if (scanner.hasNextLine()) {
                String linesCountInput = scanner.nextLine().trim();
                if (!linesCountInput.isEmpty()) {
                    int linesCount = Integer.parseInt(linesCountInput);
                    if (linesCount < 2) {
                        // Меньше двух полос: смотрим в обе стороны и только потом шагаем.
                        System.out.println("Посмотрите в обе стороны и переходите.");
                    } else {
                        // Правило 3: первая половина дороги — взгляд налево, вторая — направо.
                        int halfWay = linesCount / 2;
                        for (int line = 1; line <= linesCount; line++) {
                            if (line <= halfWay) {
                                System.out.println("Посмотрите налево и переходите.");
                            } else {
                                System.out.println("Посмотрите направо и переходите.");
                            }
                        }
                    }
                }
            }
        } else {
            System.out.println("Вы не можете перейти дорогу в этом месте!");
        }
    }
}
