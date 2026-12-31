package com.ella.chatboxescapeblocker.widgets;

import net.runelite.api.gameval.InterfaceID;

public final class MinigameWidgets {
	private MinigameWidgets() {
	}

	public static final ModalWidget[] WIDGETS = {

			// Reward shops
			ModalWidget.of(InterfaceID.BarbassaultRewardShop.BARBASSAULT_REWARDS, "Reward shop - Barbarian Assault"),
			ModalWidget.of(InterfaceID.PestRewardshop.OPTIONS, "Reward shop - Pest Control"),
			ModalWidget.of(InterfaceID.GiantsFoundryRewardShop.LIST, "Reward shop - Giants' Foundry"),
			ModalWidget.of(InterfaceID.NzoneRewards.CONTENTS, "Reward shop - Nightmare Zone"),
			ModalWidget.of(InterfaceID.SoulWarsRewards.CONTENTS, "Reward shop - Soul Wars"),
			ModalWidget.of(InterfaceID.PvpArenaRewards.OPTIONS, "Reward shop - PvP Arena"),
			ModalWidget.of(InterfaceID.SlayerRewards.CONTENTS, "Reward shop - Slayer"),
			ModalWidget.of(InterfaceID.LeagueRewards.CONTENT, "Reward shop - Leagues"),
			ModalWidget.of(InterfaceID.SpeedrunningRewards.CONTENT, "Reward shop - Speedrunning"),
			ModalWidget.of(InterfaceID.TrekRewards.UNIVERSE, "Reward shop - Temple Trekking"),
			ModalWidget.of(InterfaceID.FossilVolcanicShop.UNIVERSE, "Reward shop - Volcanic Mine"),
			ModalWidget.of(InterfaceID.BrRewardShop.UNIVERSE, "Reward shop - Last Man Standing"),
			ModalWidget.of(InterfaceID.OmnishopMain.INFINITY, "Reward shop - Generic"),

			// Non reward shops
			ModalWidget.of(InterfaceID.BrLoadout.UNIVERSE, "Last Man Standing - Loadout"),
			ModalWidget.of(InterfaceID.PvptutUi.UNIVERSE, "Peter Kayer - Challenges"),
			ModalWidget.of(InterfaceID.PvpTut2026SetupInterface.UNIVERSE, "Peter Kayer - Loadout"),
			ModalWidget.of(InterfaceID.BarbassaultPlayerstat.ROOT_MODEL0, "Barbasian Assult - Player Stats"),
			ModalWidget.of(InterfaceID.Target.ROOT_GRAPHIC0, "Ranging Guild - Target"),

	};
}
