//TIP Для <b>запуска</b> кода нажмите <shortcut actionId="Run"/> или
// щелкните значок <icon src="AllIcons.Actions.Execute"/> в боковой области.
public class Main {
    public static void main (String[] args) {
        int a = 1250;
        System.out.println("Значение переменной а с типом int равно " + a);
        byte b = 11;
        System.out.println("Значение переменной b с типом byte равно " + b);
        short c = 155;
        System.out.println("Значение переменной c с типом short равно " + c);
        long d = 2515635;
        System.out.println("Значение переменной d с типом long равно " + d);
        float h = 2.5F;
        System.out.println("Значение переменной h с типом float равно " + h);
        double v = 3.9887642;
        System.out.println("Значение переменной v с типом double равно " + v);


        float vod = 27.12F;
        long way = 987678965549L;
        float shuger = 2.786F;
        short ball = 569;
        short ice = -159;
        int child = 27897;
        byte egs = 67;

        byte Ludmila = 23;
        byte Anna = 27;
        byte Ekaterina = 30;
        int allStudent = Ludmila + Anna + Ekaterina;
        int paper = 480 / allStudent;
        System.out.println("На каждого ученика рассчитано " + paper + " листов бумаги");

        byte bottle = 16;
        byte time = 2;
        int twentyMin =  (bottle * (20 / time));
        System.out.println("За 20 минут машина произвела " + twentyMin + " штук бутылок");
        int day =  (bottle * ((24 * 60) / time));
        System.out.println("За сутки машина произвела " + day + " штук бутылок");
        int freeDay =  (bottle * ((24 * 3 * 60) / time));
        System.out.println("За 3 дня машина произвела " + freeDay + " штук бутылок");
        int month =  (bottle * ((24 * 30 * 60) / time));
        System.out.println("За месяц машина произвела " + month + " штук бутылок");

        byte allBank = 120;
        byte white = 2;
        byte brown = 4;
        int Class = allBank / (white + brown);
        int whiteBank = Class * white;
        int brownBank = Class * brown;
        System.out.println("В школе, где " + Class + " клссов, нужно " + whiteBank + " банок белой краски и " + brownBank + " банок коричневой краски");

        byte bananas = 5;
        byte bananasWeight = 80;
        int allBananas = bananas * bananasWeight;
        short volumeMilk = 200;
        int milkWeight = 200 / 100 * 105;
        byte icecreame = 2;
        byte icecreameWeight = 100;
        int allIcecreame = icecreame * icecreameWeight;
        byte aggs = 4;
        byte aggsWeight = 70;
        int allAggs = aggs * aggsWeight;
        int breakfast = allBananas + milkWeight + allIcecreame + allAggs;
        System.out.println( breakfast + " грамм");
        int kg = 1000;
        float Breakfast = breakfast / (float)kg;
        System.out.println( Breakfast + " кипограмм");

        byte need = 7;
        int weightNeed = need * 1000;
        short little = 250;
        short lot = 500;
        int littleDay = weightNeed / little;
        System.out.println(littleDay + " дней");
        int lotDay = weightNeed / lot;
        System.out.println(lotDay + " дней");
        int averageDay = (littleDay + lotDay) / 2;
        System.out.println(averageDay + " день");

        int mashaTo = 67760;
        double mashaAdd = mashaTo * 0.1;
        double mashaAfter = mashaTo + mashaAdd;
        int mashaToYear = mashaTo * 12;
        double mashaAfterYear = mashaAfter * 12;
        double mashaDiff = mashaAfter  - mashaTo;
        System.out.println("Маша теперь получает " + mashaAfter + " рублей. Годовой доход вырос на " + mashaDiff + " рублей");

        int denisTo = 83690;
        double denisAdd = denisTo * 0.1;
        double denisAfter = denisTo + denisAdd;
        int denisToYear = denisTo * 12;
        double denisAfterYear = denisAfter * 12;
        double denisDiff = denisAfter  - mashaTo;
        System.out.println("Денис теперь получает " + denisAfter + " рублей. Годовой доход вырос на " + denisDiff + " рублей");

        int krisTo = 76230;
        double krisAdd = krisTo * 0.1;
        double krisAfter = krisTo + krisAdd;
        int krisToYear = krisTo * 12;
        double krisAfterYear = krisAfter * 12;
        double krisDiff = krisAfter  - krisTo;
        System.out.println("Кристина теперь получает " + krisAfter + " рублей. Годовой доход вырос на " + krisDiff + " рублей");




    }
}