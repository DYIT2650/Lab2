package com.profo.kennel;

public class Kennel {

    public static void main(String[] args) {
        Owner owner1 = new Owner("Daniel", "1600 Address Rd.", "Cleveland", "OH");
        Owner owner2 = new Owner("Edward", "900 Address Ln.", "Pittsburgh", "PA");
        Dog dog1 = new Dog("Mary", 28, owner1);
        Dog dog2 = new Dog("Bary", 35, owner1);
        Dog dog3 = new Dog("Harry", 49, owner2);
        
        
        //After creating the three dogs, have each dog speak and output the resulting strings here.
        System.out.println(dog1.speak());
        System.out.println(dog2.speak());
        System.out.println(dog3.speak());
        
        //Then, have the first dog poop an amount of 5,
        //and have the third dog eat an amount of 10.
        dog1.poop(5);
        dog3.eat(10);
        
        //Finally, have each dog speak again.
        System.out.println(dog1.speak());
        System.out.println(dog2.speak());
        System.out.println(dog3.speak());

        System.out.println(dog1);
        System.out.println(dog2);
        System.out.println(dog3);
    }
}
