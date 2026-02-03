package org.example;

public class Main {
    public static void main(String[] args) {
        Animal[] an_arr = new Animal[10];
        an_arr[0] = new Animal();
        for(int i = 1; i < an_arr.length-1; i++){
            if(i % 2 == 0){
                an_arr[i] = new Dog();
            }else{
                an_arr[i] = new Cat();
            }
        }
        an_arr[an_arr.length-1] = new Animal();
        for(int i = 0; i < an_arr.length; i++){
            an_arr[i].f();
        }

        A a = new B();
        a.process("HI");

        Animal aa = new Dog();
        Animal bb = new Cat();

        for(int i = 0; i < an_arr.length; i++){
            if(an_arr[i] instanceof Dog){
                ((Dog) an_arr[i]).fetchStick();
            }else{
                IO.println("NOT A DOG!");
            }
        }
        try {
            Animal c = new Animal();
            c = (Cat) c;//Will produce ClassCastException
        }
        catch (ClassCastException e){
            IO.println("Downcasting may be dangerous!");
        }

    }
}
