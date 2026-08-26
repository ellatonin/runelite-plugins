package com.ella.simpleafktimer;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Notification;
import net.runelite.client.config.Range;
import net.runelite.client.config.Units;

@ConfigGroup(SimpleAfkTimerConfig.GROUP)
public interface SimpleAfkTimerConfig extends Config
{
	String GROUP = "simpleafktimer";

	@ConfigItem(
		keyName = "idleThreshold",
		name = "AFK threshold",
		description = "How long the game has to go without input (of the types enabled below) before you're "
			+ "considered AFK.",
		position = 0
	)
	@Range(min = 5, max = 3600)
	@Units(Units.SECONDS)
	default int idleThreshold()
	{
		return 300;
	}

	@ConfigSection(
		name = "Detection",
		description = "Which input types count toward the AFK threshold.",
		position = 1
	)
	String detectionSection = "detectionSection";

	@ConfigItem(
		keyName = "detectKeyboard",
		name = "Detect keyboard",
		description = "Count keyboard input toward the AFK threshold. Disable if mouse movement alone should be "
			+ "enough to keep you from going AFK.",
		position = 2,
		section = detectionSection
	)
	default boolean detectKeyboard()
	{
		return true;
	}

	@ConfigItem(
		keyName = "detectMouse",
		name = "Detect mouse",
		description = "Count mouse input toward the AFK threshold. Disable if keyboard input alone should be "
			+ "enough to keep you from going AFK.",
		position = 3,
		section = detectionSection
	)
	default boolean detectMouse()
	{
		return true;
	}

	@ConfigItem(
		keyName = "detectArrowKeys",
		name = "Detect arrow keys",
		description = "Arrow keys only move the camera, so the game's own keyboard-idle counter ignores them - "
			+ "this plugin tracks them separately and, when enabled, treats an arrow key press as activity that "
			+ "resets the AFK timer. Only applies while keyboard detection above is enabled.",
		position = 4,
		section = detectionSection
	)
	default boolean detectArrowKeys()
	{
		return true;
	}

	@ConfigSection(
		name = "Infobox",
		description = "The countdown infobox shown while you're idle.",
		position = 5
	)
	String infoboxSection = "infoboxSection";

	@ConfigItem(
		keyName = "showInfobox",
		name = "Show countdown infobox",
		description = "Show a sidebar infobox that counts down to the AFK threshold while you're idle.",
		position = 6,
		section = infoboxSection
	)
	default boolean showInfobox()
	{
		return true;
	}

	@ConfigItem(
		keyName = "infoboxDelay",
		name = "Infobox delay",
		description = "How long to stay idle before the countdown infobox appears. 0 shows it as soon as you go "
			+ "idle.",
		position = 7,
		section = infoboxSection
	)
	@Range(min = 0, max = 3600)
	@Units(Units.SECONDS)
	default int infoboxDelay()
	{
		return 5;
	}

	@ConfigSection(
		name = "Repeat",
		description = "Whether and how often to repeat the notification while you stay AFK.",
		position = 8
	)
	String repeatSection = "repeatSection";

	@ConfigItem(
		keyName = "repeatNotification",
		name = "Repeat while AFK",
		description = "If checked, keep notifying on the interval below instead of just once per AFK session. "
			+ "Also restarts the countdown infobox.",
		position = 9,
		section = repeatSection
	)
	default boolean repeatNotification()
	{
		return false;
	}

	@ConfigItem(
		keyName = "repeatInterval",
		name = "Repeat interval",
		description = "How often to repeat the notification after you've been marked AFK, once \"Repeat while "
			+ "AFK\" above is enabled.",
		position = 10,
		section = repeatSection
	)
	@Range(min = 1, max = 3600)
	@Units(Units.SECONDS)
	default int repeatInterval()
	{
		return 60;
	}

	@ConfigItem(
		keyName = "notification",
		name = "Notification",
		description = "How to notify you once the AFK threshold is reached.",
		position = 11
	)
	default Notification notification()
	{
		return Notification.ON;
	}
}
