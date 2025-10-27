public class Goblin {
    String username;
    String role;
    String weapon = "Short Dagger";

    int health = 75;
    int defense = 10;
    int attackPower = 10;
    int weaponHealth = 100;
    int durrability = 0;
    
    Goblin(String username){
        this.username = "Goblin";
        this.role = "Goblin";
    }

    void introduce(){
        System.out.println("Oh no! a " + this.role + " has come to kill your party!");
        System.out.println(this.username + " whips out their " + this.weapon + " and threatens you!");
    }

    void attack(){
        System.out.println(this.username + " goes to attack!");
        durrability++;
        weaponHealth = weaponHealth - durrability;
    }

    void takeDamage(){
        System.out.println(this.username + " take damage!");
    }
}
