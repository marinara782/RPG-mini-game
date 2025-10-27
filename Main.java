import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        Character character1 = new Character("Peachy782");
        Mage mage1 = new Mage("PeachSoju");
        Barbarian barbarian1 = new Barbarian("Peachy");
        Archer archer1 = new Archer("Strawberry");

        String answer;



        Character[] numCharacters = {character1, mage1, barbarian1, archer1};

        Character randomCharacter = numCharacters[random.nextInt(numCharacters.length)];
        
    for(int i = 0; i < numCharacters.length; i++){
        System.out.println("***********");
        numCharacters[i].introduce();
    }

    // Battle Scenario
    System.out.println("***********");
    Goblin goblin = new Goblin("");
    goblin.introduce();

    // Goblin Attack Scenario
    goblin.attack();
        System.out.println(randomCharacter + " got attacked by the goblin and lost health!");

        if(randomCharacter == character1){
            character1.health = character1.health - goblin.attackPower;
            System.out.println("Oh no! " + character1.username + " lost " + goblin.attackPower + " amount of health!");
        } else if(randomCharacter == mage1){
            mage1.health = mage1.health - goblin.attackPower;
            System.out.println("Oh no! " + mage1.username + " lost " + goblin.attackPower + " amount of health!");
        } else if(randomCharacter == barbarian1){
            barbarian1.health = barbarian1.health - goblin.attackPower;
            System.out.println("Oh no! " + barbarian1.username + " lost " + goblin.attackPower + " amount of health!");
        } else if(randomCharacter == archer1){
            archer1.health = archer1.health - goblin.attackPower;
            System.out.println("Oh no! " + archer1.username + " lost " + goblin.attackPower + " amount of health!");
        }

    System.out.println("Would you like to attack? (yes/no): ");
    answer = scanner.nextLine().toLowerCase();

    // Player Attack
    while(answer.equals("yes")){
            if(answer.equals("yes")){
            System.out.println(randomCharacter + " goes to attack!");
                if(randomCharacter == character1){
                    System.out.println(character1.username + " goes to attack the goblin!");
                    character1.goAttack();
                    goblin.health = goblin.health - character1.attackPower;
                    System.out.println("The goblin now has " + goblin.health);
                    System.out.println("Would you like to attack? (yes/no): ");
                    answer = scanner.nextLine().toLowerCase();
                } else if(randomCharacter == mage1){
                    System.out.println(mage1.username + " goes to attack the goblin!");
                    mage1.goAttack();
                    goblin.health = goblin.health - mage1.attackPower;
                    System.out.println("The goblin now has " + goblin.health);
                    System.out.println("Would you like to attack? (yes/no): ");
                    answer = scanner.nextLine().toLowerCase();
                } else if(randomCharacter == barbarian1){
                    System.out.println(barbarian1.username + " goes to attack the goblin!");
                    barbarian1.goAttack();
                    goblin.health = goblin.health - barbarian1.attackPower;
                    System.out.println("The goblin now has " + goblin.health);
                    System.out.println("Would you like to attack? (yes/no): ");
                    answer = scanner.nextLine().toLowerCase();
                } else if(randomCharacter == archer1){
                    System.out.println(archer1.username + " goes to attack the goblin!");
                    archer1.goAttack();
                    goblin.health = goblin.health - archer1.attackPower;
                    System.out.println("The goblin now has " + goblin.health);
                    System.out.println("Would you like to attack? (yes/no): ");
                    answer = scanner.nextLine().toLowerCase();
        }
    } else if (answer.equals("no")) {
        if(randomCharacter == character1){
            character1.health = character1.health - goblin.attackPower;
            System.out.println("Oh no! " + character1.username + " lost " + goblin.attackPower + " amount of health!");
        } else if(randomCharacter == mage1){
            mage1.health = mage1.health - goblin.attackPower;
            System.out.println("Oh no! " + mage1.username + " lost " + goblin.attackPower + " amount of health!");
        } else if(randomCharacter == barbarian1){
            barbarian1.health = barbarian1.health - goblin.attackPower;
            System.out.println("Oh no! " + barbarian1.username + " lost " + goblin.attackPower + " amount of health!");
        } else if(randomCharacter == archer1){
            archer1.health = archer1.health - goblin.attackPower;
            System.out.println("Oh no! " + archer1.username + " lost " + goblin.attackPower + " amount of health!");
        }
    } else {
        System.out.println("Invalid answer.");
        continue;
    }
    }

    scanner.close();
        
    }
}

