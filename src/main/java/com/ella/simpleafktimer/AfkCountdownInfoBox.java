package com.ella.simpleafktimer;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.ui.overlay.infobox.Timer;

/**
 * A {@link Timer} that, instead of the base class's default behaviour of culling (removing) itself
 * once it counts down past zero, switches to showing "AFK" in red and stays visible - the plugin
 * removes it itself once the player is no longer idle.
 */
class AfkCountdownInfoBox extends Timer
{
	AfkCountdownInfoBox(long period, ChronoUnit unit, BufferedImage image, Plugin plugin)
	{
		super(period, unit, image, plugin);
	}

	private boolean isExpired()
	{
		Duration timeLeft = Duration.between(Instant.now(), getEndTime());
		return timeLeft.isZero() || timeLeft.isNegative();
	}

	@Override
	public String getText()
	{
		return isExpired() ? "AFK" : super.getText();
	}

	@Override
	public Color getTextColor()
	{
		return isExpired() ? Color.RED.brighter() : super.getTextColor();
	}

	@Override
	public boolean render()
	{
		return true;
	}

	@Override
	public boolean cull()
	{
		return false;
	}
}
