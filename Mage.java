public class Mage extends Character{

    String role;
    String weapon = "wand";

    int health = 50;
    int attackPower = 15;
    int damage = 10;
    int defense = 10;
    int mana = 50;

    boolean isAlive;

    Mage(String username){
        super(username);
        this.role = "Mage";
        isAlive = true;
    }

    // Damage boost
    void damageBoost(){
        if(health <= 25){
            System.out.println(this.role + " has a damage boost of x2!");
            attackPower = attackPower * 2;
            System.out.println("Your attack damage is now: " + this.attackPower);
        } else {
            System.out.println(this.role + " has a hidden skill.");
        }
        
    }

    @Override
    void introduce(){
        System.out.println(this.username + " has chosen " + this.role + " class!");
        System.out.println(this.role + " comes with a mid " + this.weapon);
        System.out.println("With the " + this.role + " class they have " + this.mana + " mana to begin with!");

    }

    @Override
    void attack(){
        System.out.println(this.username + " has an attack power of: " + this.attackPower);
    }

    @Override
    void goAttack(){
        System.out.println(this.username + " casts " + this.attackPower + " amount of damage.");
        mana = mana - attackPower;
        System.out.println(this.username + " has " + this.mana + " mana left.");
    }

    void manaLeft(){
        if(mana <= 0){
            System.out.print(this.username + " does not have enough mana! Switching to hand combat!");
        } else {
            System.out.print(this.username + " has " + this.mana + " much mana left!");
        }
    }


    @Override
    void takeDamage(){
        System.out.println(this.username + " takes " + this.damage + " damage!");
        health = defense - damage;
        System.out.println(this.username + " now has " + this.health + " health.");
    }
}
