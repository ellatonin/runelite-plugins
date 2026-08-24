package com.ella.infoboxinventorycount;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class InfoboxInventoryCountPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(InfoboxInventoryCountPlugin.class);
		RuneLite.main(args);
	}
}
