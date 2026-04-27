/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */



public class Chef extends Staff {
    private final String dress;
    private final String cookingSkill;

    public Chef(int id, String name, double salary, String dress, String cookingSkill) {
        super(id, name, salary);
        this.dress = dress;
        this.cookingSkill = cookingSkill;
    }

    public void prepareFood() {
        System.out.println(name + " is preparing food.");
    }
}