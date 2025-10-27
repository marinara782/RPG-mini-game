public class Archer extends Character {

    // Declare Variables (weapons)
    String weapon = "Bendy Bow";
    String extraWeapon = "Short Dagger";
    String role;

    // Declare numbers
    int health = 80; 
    int attackPower = 10;
    int weaponDamage = 20;
    int defense = 15;
    int damage = 10;


    Archer(String username){
        super(username);
        this.role = "Archer";
    }

    @Override
    void introduce(){
        System.out.println(this.username + " has chosen " + this.role + " class!");
        System.out.println(this.role + " comes with a " + this.weapon + " as well as a " + this.extraWeapon);
    }


    void archerAttack(){
        System.out.println(this.role + " deals more damage with " + this.weapon + " rather than with just a " + this.extraWeapon);
        durrability = weaponHealth - durrability;
        System.out.println(this.username + " bow now has: " + this.durrability + " much durrability!");
    }


}
