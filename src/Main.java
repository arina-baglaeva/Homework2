public class Main {
    public static void main(String[] args) {
//1 задача
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println("dog = " + dog + " cat = " + cat + " paper = " + paper);
//2 задача
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println("dog = " + dog + " cat = " + cat + " paper = " + paper);
//3 задача
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println("dog = " + dog + " cat = " + cat + " paper = " + paper);
// 4 задача
        var friend = 19;
        System.out.println("friend = " + friend);
        friend = friend + 2;
        System.out.println("friend + 2 = " + friend);
        friend = friend / 7;
        System.out.println("friend / 7 = " + friend);
//5 задача
        var frog = 3.5;
        System.out.println("frog = " + frog);
        frog = frog * 10;
        System.out.println("frog * 10 = " + frog);
        frog = frog / 3.5;
        System.out.println("frog / 3.5 = " + frog);
        frog = frog + 4;
        System.out.println("frog + 4 = " + frog);
//6 задача
        var m1 = 78.2;
        var m2 = 82.7;
        var result = m1 + m2;
        System.out.println("Общая масса бойцов = " + result);
        var raz = m2 - m1;
        System.out.println("Разница масс бойцов = " + raz);
// 7 задача
        var md = m2 % m1;
        System.out.println("Остаток от деления = " + md);
//8.1 задача
        var fullTime = 640;
        var perTime = 8;
        var workers = fullTime / perTime;
        System.out.println("Всего работников в компании — " + workers + " человек».");
//8.2 задача
        workers = workers + 94;
        var hours = workers * perTime;
        System.out.println("Если в компании работает " + workers + " человек, то всего " + hours + " часов работы может быть поделено между сотрудниками.");
    }
}


