package app;

import banking.BankAccount;
import counting.Counter;
import inheritance.Child;
import math.Constants;
import math.MathUtils;

public class Week3 {
    void main() {
        var account = new BankAccount("001234");
        IO.println("Номер счёта: " + account.getAccountNumber());

        var child = new Child();
        IO.println(child.displayMessage());

        IO.println("7 + 5 = " + MathUtils.add(7, 5));

        new Counter();
        new Counter();
        new Counter();
        IO.println("Создано объектов Counter: " + Counter.getCount());

        double radius = 5;
        double area = Constants.PI * radius * radius;
        IO.println("Площадь круга радиуса " + radius + ": " + area);
    }
}
