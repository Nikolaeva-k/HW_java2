//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int price = 15498; //Цена билета
        int rub = 20; // Кол-во рублей в 1 миле

        int bonus = (int) (price / rub); //Формула расчета бонусных миль

        System.out.println(bonus);
    }
}