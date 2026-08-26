package com.ella.simpleafktimer;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class SimpleAfkTimerPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(SimpleAfkTimerPlugin.class);
		RuneLite.main(args);
	}
}
