public class Barbarian extends Character {

    // Declare Variables
    String role;
    String weapon = "rusty axe";

    int health = 100;
    int attackPower = 35;
    int defense = 20;

    boolean isAlive;

    Barbarian(String username){
        super(username);     
        this.role = "Barbarian";
        isAlive = true;
    }

    @Override
    void introduce(){
        System.out.println(this.username + " has chosen " + this.role + " class!");
        System.out.println(this.role + " comes with a " + this.weapon);
    }

    void axeAttack(){
        System.out.println(this.role + " spins in a circle and does more damage!");
        System.out.println(this.role + " with the spin they do a damage of x2!");
        attackPower = attackPower * 2;
        System.out.println(this.role + " now has " + this.attackPower + " much attack damage!");

    }

    @Override
    void goAttack(){
        System.out.println(this.username + " swings a " + this.weapon + " with " + this.attackPower + " amount of damage.");
    }

    @Override
    void takeDamage(){
        System.out.println(this.username + " takes " + this.damage + " damage!");
        health = defense - damage;
        System.out.println(this.username + " now has " + this.health + " health.");
    }

}
