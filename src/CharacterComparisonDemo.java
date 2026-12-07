import components.playablecharacter.PlayableCharacter;
import components.playablecharacter.PlayableCharacter1L;
import components.playablecharacter.PlayableCharacterKernel.Trait;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

public class CharacterComparisonDemo {
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        PlayableCharacter warrior = new PlayableCharacter1L();
        PlayableCharacter wizard = new PlayableCharacter1L();
        warrior.setTrait(Trait.STRENGTH, 10);
        warrior.setTrait(Trait.INTELLIGENCE, 1);
        warrior.setTrait(Trait.SPEED, 5);
        wizard.setTrait(Trait.STRENGTH, 3);
        wizard.setTrait(Trait.INTELLIGENCE, 15);
        wizard.setTrait(Trait.SPEED, 5);
        out.println("Warrior: " + warrior);
        out.println("Wizard: " + wizard);
        if (warrior.traitValue(Trait.STRENGTH) > wizard
                .traitValue(Trait.STRENGTH)) {
            out.println("Choose the warrior in hand to hand combat");
        } else if (warrior.traitValue(Trait.STRENGTH) < wizard
                .traitValue(Trait.STRENGTH)) {
            out.println("Choose the wizard in hand to hand combat");
        } else {
            out.println("Both characters are equally strong");
        }

        if (warrior.traitValue(Trait.INTELLIGENCE) > wizard
                .traitValue(Trait.INTELLIGENCE)) {
            out.println("Choose the warrior to use higher level spells");
        } else if (warrior.traitValue(Trait.INTELLIGENCE) < wizard
                .traitValue(Trait.INTELLIGENCE)) {
            out.println("Choose the wizard to use higher level spells");
        } else {
            out.println("Both characters are equally smart");
        }

        if (warrior.traitValue(Trait.SPEED) > wizard.traitValue(Trait.SPEED)) {
            out.println("Choose the warrior to move quickly");
        } else if (warrior.traitValue(Trait.SPEED) < wizard
                .traitValue(Trait.SPEED)) {
            out.println("Choose the wizard to move quickly");
        } else {
            out.println("Both characters move equally quickly");
        }
        out.close();
    }
}
