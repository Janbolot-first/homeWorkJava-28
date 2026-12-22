package kg.attractor.java.task1;

import java.util.Comparator;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);
        Printer.print(cats);
        cats.sort(Comparator.comparing(Cat::getBreed));
        Printer.print(cats);
        cats.sort(Comparator.comparing(Cat::getName).thenComparingInt(Cat::getAge));
        Printer.print(cats);
        Cat.Color colorToRemove = Cat.Color.GRAY;
        cats.removeIf(cat -> cat.getColor() == colorToRemove);
        Printer.print(cats);
        cats.removeIf(cat -> cat.getName().length() == 5);
        Printer.print(cats);
    }

}
