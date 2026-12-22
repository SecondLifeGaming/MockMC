package io.papermc.paper.datacomponent.item.consumable;

import org.bukkit.Sound;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockmc.mockmc.MockMCExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SuppressWarnings("UnstableApiUsage")
@ExtendWith(MockMCExtension.class)
class ConsumableTypesBridgeMockTest
{

	private final ConsumableTypesBridgeMock bridge = new ConsumableTypesBridgeMock();

	@Test
	void givenClearAllStatusEffects()
	{
		ConsumeEffect.ClearAllStatusEffects actual = bridge.clearAllStatusEffects();
		assertNotNull(actual);
	}

	@Test
	void givenPlaySound()
	{
		Sound sound = Sound.AMBIENT_CAVE;

		ConsumeEffect.PlaySound actual = bridge.playSoundEffect(sound);
		assertNotNull(actual);
		assertEquals(sound, actual.sound());
	}

	@Test
	void givenTeleportRandomly()
	{
		float diameter = 20;
		ConsumeEffect.TeleportRandomly actual = bridge.teleportRandomlyEffect(diameter, true);
		assertNotNull(actual);
		assertEquals(diameter, actual.diameter());
		assertTrue(actual.directionalParticles());
	}

}
