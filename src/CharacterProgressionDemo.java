import components.playablecharacter.PlayableCharacter;
import components.playablecharacter.PlayableCharacter1L;
import components.playablecharacter.PlayableCharacterKernel.Trait;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

public class CharacterProgressionDemo {
    public static void main(String[] args) {
        PlayableCharacter character = new PlayableCharacter1L();
        SimpleWriter out = new SimpleWriter1L();
        out.print("Starting character: ");
        out.println(character);
        character.levelUp();
        character.increaseTrait(Trait.STRENGTH, 1);
        character.increaseTrait(Trait.INTELLIGENCE, 2);
        character.increaseTrait(Trait.SPEED, 3);
        out.print("After training: ");
        out.println(character);
        out.println("Total trait points: " + character.totalTraitPoints());
        out.close();
    }
}
