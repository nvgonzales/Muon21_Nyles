/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SampleCode.attribsMethods;


/**
 *
 * @author G10-MUON
 */
public class Cat {
    
        private String name;
        private String breed;
        private int age;
        private boolean isHappy;
        
        public Cat(String name, String breed, int age) {
            this.name = name;
            this.breed = breed;
            this.age = age;
            this.isHappy = true;
        }
        
        public void meow() {
        System.out.println(this.name + " says: Meow meow");
        }
        
        public void scratch() {
            this.isHappy = true;
            System.out.println(this.name + " is scratching you");
        }
        
        public void displayInfo() {
            System.out.println(">>> Cat Info <<<");
            System.out.println("Name: " + this.name);
            System.out.println("Breed: " + this.breed);
            System.out.println("Age: " + this.age);
            System.out.println("isHappy: " + this.isHappy);
            System.out.println("------------------------");
            
        }
        
        
        
    }


    

