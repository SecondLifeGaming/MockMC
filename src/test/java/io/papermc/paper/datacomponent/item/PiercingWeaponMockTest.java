package io.papermc.paper.datacomponent.item;

import org.bukkit.Sound;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockmc.mockmc.MockMCExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SuppressWarnings("UnstableApiUsage")
@ExtendWith(MockMCExtension.class)
class PiercingWeaponMockTest
{

	@Test
	void givenSimpleCreation()
	{
		Sound hitSound = Sound.ENTITY_PLAYER_ATTACK_STRONG;
		Sound sound = Sound.ENTITY_PLAYER_ATTACK_SWEEP;

		PiercingWeapon piercing = PiercingWeapon.piercingWeapon().dealsKnockback(true).dismounts(false)
				.hitSound(hitSound).sound(sound).build();

		assertTrue(piercing.dealsKnockback());
		assertFalse(piercing.dismounts());
		assertEquals(hitSound, piercing.hitSound());
		assertEquals(sound, piercing.sound());
	}

}
