/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package processingexample;

import processing.core.PApplet;

public class Mysketch extends PApplet {

    private Person person1;
    private Person person2;

    public void settings() {
        size(400, 400);
    }

    public void setup() {
        background(255);
        textSize(16); 
        

        person1 = new Person(this, 200, 200, "", 30);
        person2 = new Person(this, 5, 5, "", 20);
    }

    public void draw() {
        background(255);


        
        
        if (keyPressed) {
            if (keyCode == LEFT)  person2.move(-5, 0);
            if (keyCode == RIGHT) person2.move(5, 0);
            if (keyCode == UP)    person2.move(0, -5);
            if (keyCode == DOWN)  person2.move(0, 5);
        }


        
        
        if (person1 != null && person2 != null) {
            if (person2.isCollidingWith(person1)) {

                person2.isColliding = true;
                person1.isColliding = false; 
            } else {
                person2.isColliding = false;
            }
        }


        
        if (person1 != null) person1.draw();
        if (person2 != null) person2.draw();
    }
}
