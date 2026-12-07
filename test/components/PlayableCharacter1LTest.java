package components;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

import org.junit.Test;

import components.playablecharacter.PlayableCharacter;
import components.playablecharacter.PlayableCharacter1L;
import components.playablecharacter.PlayableCharacterKernel.Trait;

public class PlayableCharacter1LTest {

    @Test
    public void testConstructorDefaults() {
        PlayableCharacter character = new PlayableCharacter1L();
        assertEquals(1, character.level());
        assertEquals(0, character.traitValue(Trait.STRENGTH));
        assertEquals(0, character.traitValue(Trait.SPEED));
        assertEquals(0, character.traitValue(Trait.INTELLIGENCE));
    }

    @Test
    public void testSetLevel() {
        PlayableCharacter character = new PlayableCharacter1L();
        character.setTrait(Trait.STRENGTH, 3);
        character.setTrait(Trait.INTELLIGENCE, 4);
        character.setTrait(Trait.SPEED, 5);
        character.setLevel(7);
        assertEquals(7, character.level());
        assertEquals(3, character.traitValue(Trait.STRENGTH));
        assertEquals(4, character.traitValue(Trait.INTELLIGENCE));
        assertEquals(5, character.traitValue(Trait.SPEED));
    }

    @Test
    public void testSetTrait() {
        PlayableCharacter character = new PlayableCharacter1L();
        character.setTrait(Trait.STRENGTH, 3);
        character.setTrait(Trait.INTELLIGENCE, 4);
        character.setTrait(Trait.SPEED, 5);
        character.setLevel(7);
        character.setTrait(Trait.STRENGTH, 6);
        assertEquals(7, character.level());
        assertEquals(6, character.traitValue(Trait.STRENGTH));
        assertEquals(4, character.traitValue(Trait.INTELLIGENCE));
        assertEquals(5, character.traitValue(Trait.SPEED));
    }

    @Test
    public void testClear() {
        PlayableCharacter character = new PlayableCharacter1L();
        character.setTrait(Trait.STRENGTH, 3);
        character.setTrait(Trait.INTELLIGENCE, 4);
        character.setTrait(Trait.SPEED, 5);
        character.setLevel(7);
        character.clear();
        assertEquals(1, character.level());
        assertEquals(0, character.traitValue(Trait.STRENGTH));
        assertEquals(0, character.traitValue(Trait.INTELLIGENCE));
        assertEquals(0, character.traitValue(Trait.SPEED));
    }

    @Test
    public void testNewInstance() {
        PlayableCharacter character = new PlayableCharacter1L();
        character.setTrait(Trait.STRENGTH, 3);
        character.setLevel(7);
        PlayableCharacter character2 = character.newInstance();
        assertEquals(1, character2.level());
        assertEquals(0, character2.traitValue(Trait.STRENGTH));
        assertEquals(0, character2.traitValue(Trait.INTELLIGENCE));
        assertEquals(0, character2.traitValue(Trait.SPEED));
        assertEquals(7, character.level());
        assertEquals(3, character.traitValue(Trait.STRENGTH));
        assertNotSame(character, character2);
    }

    @Test
    public void testTransferFrom() {
        PlayableCharacter character = new PlayableCharacter1L();
        PlayableCharacter character2 = new PlayableCharacter1L();
        character.setLevel(2);
        character.setTrait(Trait.STRENGTH, 9);
        character2.setTrait(Trait.STRENGTH, 3);
        character2.setTrait(Trait.INTELLIGENCE, 4);
        character2.setTrait(Trait.SPEED, 5);
        character2.setLevel(7);
        character.transferFrom(character2);
        assertEquals(7, character.level());
        assertEquals(3, character.traitValue(Trait.STRENGTH));
        assertEquals(4, character.traitValue(Trait.INTELLIGENCE));
        assertEquals(5, character.traitValue(Trait.SPEED));
        assertEquals(1, character2.level());
        assertEquals(0, character2.traitValue(Trait.STRENGTH));
        assertEquals(0, character2.traitValue(Trait.INTELLIGENCE));
        assertEquals(0, character2.traitValue(Trait.SPEED));
    }

}
