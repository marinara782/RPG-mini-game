import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Character character1 = new Character("Peachy782");
        Mage mage1 = new Mage("PeachSoju");
        Barbarian barbarian1 = new Barbarian("Peachy");
        Archer archer1 = new Archer("Strawberry");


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
    goblin.attack();

    while(goblin.health > 0){

    }
        
    }
}
