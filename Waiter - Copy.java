/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */


public class Waiter extends Staff {

    public Waiter(int id, String name, double salary) {
        super(id, name, salary);
    }

    public void takeOrder() {
        System.out.println(name + " is taking order.");
    }

    public void serveFood() {
        System.out.println(name + " is serving food.");
    }
}