public class Character {
    String username;
    String role;
    String weapon = "sword";

    int health = 50;
    int attackPower = 5;
    int damage = 5;
    int defense = 10;
    int weaponHealth = 100;
    int durrability = 0;


    boolean isAlive;

// Default character creation.
// make sure to change these for the other classes
    Character(String username){
        this.username = username;
        this.role = "Default";
        isAlive = true;
    }

    void introduce(){
        System.out.println(this.username + " has chosen " + this.role + " class!");
        System.out.println(this.role + " comes with a rusty " + this.weapon);
    }

    // make sure to change these for the other classes
    void attack(){
        System.out.println(this.username + " has an attack power of: " + this.attackPower);
    }


    void goAttack(){
        System.out.println(this.username + " does " + this.attackPower + " amount of damage.");
        durrability++;
    }

    void setDefense(){
        System.out.println(this.username + " has a defense of: " + this.defense);
    }

    // make sure to change these for the other classes
    void takeDamage(){
        health = health + defense;
        System.out.println(this.username + " takes " + this.damage + " damage!");
        health = health - attackPower;
        System.out.println(this.username + " now has " + this.health + " health.");
    }


    void ifAlive(){
        if(health <= 0){
            System.out.println(this.username + " is now dead.");
            isAlive = false;
        } else {
            System.out.println(this.username + " is alive!");
        }
    }

}
