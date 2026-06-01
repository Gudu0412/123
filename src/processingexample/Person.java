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
import processing.core.PImage;

public class Person {

    private PApplet app;
    public int x;
    public int y;
    
    public int width = 50;
    public int height = 50;

    private String name;
    private int age;
    private PImage img;


    public boolean isColliding = false; 

    public Person(PApplet app, int x, int y, String name, int age) {
        this.app = app;
        this.x = x;
        this.y = y;
        this.name = name;
        this.age = age;
        img = app.loadImage("Image/rectangle.png");
    }

    public void draw() {

        if (img != null) {
            app.image(img, x, y, width, height);
        }


        app.fill(0);
        app.text(name, x - 10, y + height + 25);


        if (isColliding) {
            app.fill(255, 0, 0); 
            app.text("OUCH!", x, y - 15);
        }
    }


    public boolean isCollidingWith(Person other) {
        boolean isLeftOfOtherRight = this.x < other.x + other.width;
        boolean isRightOfOtherLeft = this.x + this.width > other.x;
        boolean isAboveOtherBottom = this.y < other.y + other.height;
        boolean isBelowOtherTop = this.y + this.height > other.y;

        return isLeftOfOtherRight && isRightOfOtherLeft 
            && isAboveOtherBottom && isBelowOtherTop;
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;
    }
}
