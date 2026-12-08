package components;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.playablecharacter.PlayableCharacter;
import components.playablecharacter.PlayableCharacter1L;
import components.playablecharacter.PlayableCharacterKernel.Trait;

public class PlayableCharacterSecondaryTest {
    @Test
    public void testLevelUp() {
        PlayableCharacter character = new PlayableCharacter1L();
        character.setTrait(Trait.STRENGTH, 3);
        character.setTrait(Trait.INTELLIGENCE, 4);
        character.setTrait(Trait.SPEED, 5);
        character.setLevel(7);
        character.levelUp();
        assertEquals(8, character.level());
        assertEquals(3, character.traitValue(Trait.STRENGTH));
        assertEquals(4, character.traitValue(Trait.INTELLIGENCE));
        assertEquals(5, character.traitValue(Trait.SPEED));
    }

    @Test
    public void testIncreaseTrait() {
        PlayableCharacter character = new PlayableCharacter1L();
        character.setTrait(Trait.STRENGTH, 3);
        character.setTrait(Trait.INTELLIGENCE, 4);
        character.setTrait(Trait.SPEED, 5);
        character.setLevel(7);
        character.increaseTrait(Trait.STRENGTH, 6);
        assertEquals(7, character.level());
        assertEquals(9, character.traitValue(Trait.STRENGTH));
        assertEquals(4, character.traitValue(Trait.INTELLIGENCE));
        assertEquals(5, character.traitValue(Trait.SPEED));
    }

    @Test
    public void testTotalTraitPoints() {
        PlayableCharacter character = new PlayableCharacter1L();
        assertEquals(0L, character.totalTraitPoints());
        character.setTrait(Trait.STRENGTH, 3);
        character.setTrait(Trait.INTELLIGENCE, 4);
        character.setTrait(Trait.SPEED, 5);
        assertEquals(12L, character.totalTraitPoints());
        character.setTrait(Trait.STRENGTH, Integer.MAX_VALUE);
        character.setTrait(Trait.INTELLIGENCE, Integer.MAX_VALUE);
        character.setTrait(Trait.SPEED, Integer.MAX_VALUE);
        assertEquals(6442450941L, character.totalTraitPoints());
    }

    @Test
    public void testToString() {
        PlayableCharacter character = new PlayableCharacter1L();
        character.setTrait(Trait.STRENGTH, 3);
        character.setTrait(Trait.INTELLIGENCE, 4);
        character.setTrait(Trait.SPEED, 5);
        character.setLevel(7);
        assertEquals("Level: 7, Strength: 3, Speed: 5, Intelligence: 4",
                character.toString());
    }

    @Test
    public void testEqualsAndHashCode() {
        PlayableCharacter character = new PlayableCharacter1L();
        PlayableCharacter character2 = new PlayableCharacter1L();
        character.setTrait(Trait.STRENGTH, 3);
        character.setTrait(Trait.INTELLIGENCE, 4);
        character.setTrait(Trait.SPEED, 5);
        character.setLevel(7);
        character2.setTrait(Trait.STRENGTH, 3);
        character2.setTrait(Trait.INTELLIGENCE, 4);
        character2.setTrait(Trait.SPEED, 5);
        character2.setLevel(7);
        assertEquals(true, character.equals(character));
        assertEquals(true, character.equals(character2));
        assertEquals(true, character2.equals(character));
        assertEquals(character.hashCode(), character2.hashCode());
        assertEquals(false, character.equals("character"));
        character2.setLevel(8);
        assertEquals(false, character.equals(character2));
        character2.setLevel(7);
        character2.setTrait(Trait.STRENGTH, 9);
        assertEquals(false, character.equals(character2));
    }
}