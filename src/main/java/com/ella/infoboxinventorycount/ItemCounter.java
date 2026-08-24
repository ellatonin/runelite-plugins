package com.ella.infoboxinventorycount;

import java.awt.image.BufferedImage;
import lombok.Getter;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.ui.overlay.infobox.Counter;

class ItemCounter extends Counter
{
	@Getter
	private final int itemId;

	@Getter
	private final String itemName;

	ItemCounter(BufferedImage image, Plugin plugin, int itemId, String itemName, int count)
	{
		super(image, plugin, count);
		this.itemId = itemId;
		this.itemName = itemName;
	}
}
