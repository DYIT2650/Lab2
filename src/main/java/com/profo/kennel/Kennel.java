package com.profo.kennel;

public class Kennel {

    public static void main(String[] args) {
        //Complete the Dog class before finishing these tasks.
        
        //Create three dog objects.
        //You can give them and name, owner, and address that you would like.
        //For weight, start with one dog that weight 28, one that weights 35, and one that weights 49.
        Dog dog1 = new Dog("Mary", 28, "Daniel", "Doghouse");
        Dog dog2 = new Dog("Bary", 35, "Daniel", "Doghouse");
        Dog dog3 = new Dog("Harry", 49, "Daniel", "Doghouse");
        
        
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
    }
}
