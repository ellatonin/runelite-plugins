package com.ella.chatboxescapeblocker.widgets;

import net.runelite.api.gameval.InterfaceID;

public final class RaidWidgets {
	private RaidWidgets() {
	}

	public static final ModalWidget[] WIDGETS = {

			// Chambers of Xeric
			ModalWidget.of(InterfaceID.RaidsLobbyPartylist.UNIVERSE, "COX - Recruiting board"),
			ModalWidget.of(InterfaceID.RaidsLobbyPartydetails.UNIVERSE, "COX - Party details"),
			ModalWidget.of(InterfaceID.RaidsChallenge.UNIVERSE, "COX - Challenge Mode scoreboard"),
			ModalWidget.of(InterfaceID.RaidsStoragePrivate.UNIVERSE, "COX - Private storage"),
			ModalWidget.of(InterfaceID.RaidsStorageShared.UNIVERSE, "COX - Shared storage"),
			ModalWidget.of(InterfaceID.RaidsRewards.CONTENT, "COX - Rewards chest"),

			// Theatre of Blood
			ModalWidget.of(InterfaceID.TobPartylist.UNIVERSE, "TOB - party list"),
			ModalWidget.of(InterfaceID.TobPartydetails.UNIVERSE, "TOB - party details"),
			ModalWidget.of(InterfaceID.TobChests.CONTENT, "TOB - reward chest"),
			ModalWidget.of(InterfaceID.TobMidwayStores.UNIVERSE, "TOB - midway storage"),
			ModalWidget.of(InterfaceID.TobInfoboard.UNIVERSE, "TOB - information board"),

			// Tombs of Amascut
			ModalWidget.of(InterfaceID.ToaPartylist.UNIVERSE, "TOA - party list"),
			ModalWidget.of(InterfaceID.ToaPartydetails.UNIVERSE, "TOA - party details"),
			ModalWidget.of(InterfaceID.ToaMidraidlootBag.ITEMS, "TOA - mid-raid loot bag"),
			ModalWidget.of(InterfaceID.ToaChests.CONTENT, "TOA - reward chest"),
			ModalWidget.of(InterfaceID.ToaScoreboard.UNIVERSE, "TOA - Scoreboard"),

			// Fraccin
			ModalWidget.of(InterfaceID.TfaPartylist.UNIVERSE, "TFA - Grouping Board"),
			ModalWidget.of(InterfaceID.TfaPartydetails.UNIVERSE, "TFA - Party details"),
			ModalWidget.of(InterfaceID.TfaChests.UNIVERSE, "TFA - Rewards chest"),
			ModalWidget.of(InterfaceID.TfaStats.INFINITY, "TFA - Stats"),
	};
}
