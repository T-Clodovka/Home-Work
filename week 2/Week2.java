void main() {
    IO.println(getTitle());
    IO.println(rootsToString(formatRoots(1, -5, 6)));
    IO.println(rootsToString(formatRoots(1, -2, 1)));
    IO.println(rootsToString(formatRoots(1, 0, 1)));

    IO.println("Палиндромы от 1 до 500 с суммой цифр больше 10:");
    for (int i = 1; i <= 500; i++) {
        if (isPalindromeWithDigitSumOver10(i)) {
            IO.println(i);
        }
    }
}

private String getTitle() {
    return "Корни квадратных уравнений:";
}

private List<Double> formatRoots(double a, double b, double c) {
    if (a == 0) {
        throw new IllegalArgumentException("Это не квадратное уравнение");
    }

    double d = b * b - 4 * a * c;
    if (d < 0) {
        return List.of();
    }
    if (d == 0) {
        return List.of(-b / (2 * a));
    }

    double x1 = (-b - Math.sqrt(d)) / (2 * a);
    double x2 = (-b + Math.sqrt(d)) / (2 * a);
    return List.of(x1, x2);
}

private String rootsToString(List<Double> roots) {
    if (roots.isEmpty()) {
        return "Нет действительных корней";
    }
    if (roots.size() == 1) {
        return "x = " + roots.get(0);
    }
    return "x1 = " + roots.get(0) + ", x2 = " + roots.get(1);
}

private boolean isPalindromeWithDigitSumOver10(int number) {
    int remaining = number;
    int sum = 0;
    long reversed = 0;
    while (remaining > 0) {
        int digit = remaining % 10;
        sum += digit;
        reversed = reversed * 10 + digit;
        remaining /= 10;
    }
    return number == reversed && sum > 10;
}
