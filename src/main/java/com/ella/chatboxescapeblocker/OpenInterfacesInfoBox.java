package com.ella.chatboxescapeblocker;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.Collections;
import java.util.List;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.ui.overlay.infobox.InfoBox;

/**
 * Shows the count of currently-open modal interface widgets, with their
 * names in the tooltip, while the "Print open interfaces" config option is
 * ticked.
 */
public class OpenInterfacesInfoBox extends InfoBox {
	private List<String> openWidgetNames = Collections.emptyList();

	public OpenInterfacesInfoBox(BufferedImage image, Plugin plugin) {
		super(image, plugin);
	}

	public void update(List<String> openWidgetNames) {
		this.openWidgetNames = openWidgetNames;
		setTooltip(openWidgetNames.isEmpty() ? "No open interfaces" : String.join("</br>", openWidgetNames));
	}

	@Override
	public String getText() {
		return String.valueOf(openWidgetNames.size());
	}

	@Override
	public Color getTextColor() {
		return Color.WHITE;
	}
}
