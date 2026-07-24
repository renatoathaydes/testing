package examples;

import mod1.FromModule1;

final class Main {
    public static String greeting() {
        return FromModule1.hi() + " world!";
    }

    public static void main(String[] args) {
        System.out.println(FromModule1.hi());
    }
}
