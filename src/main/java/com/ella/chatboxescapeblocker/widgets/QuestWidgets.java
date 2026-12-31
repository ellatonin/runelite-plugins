package com.ella.chatboxescapeblocker.widgets;

import net.runelite.api.gameval.InterfaceID;

public final class QuestWidgets {
	private QuestWidgets() {
	}

	public static final ModalWidget[] WIDGETS = {

			// Quest journal / list
			ModalWidget.of(InterfaceID.QuestjournalOverview.INFINITY, "Quest journal overview tab"),
			ModalWidget.of(InterfaceID.Questjournal.INFINITY, "Quest journal"),
			ModalWidget.of(InterfaceID.Journalscroll.UNIVERSE, "Quest journal scroll"),

			// Completion / feedback
			ModalWidget.of(InterfaceID.Questscroll.UNIVERSE, "Quest completion scroll"),
			ModalWidget.of(InterfaceID.QuestscrollSpeedrun.UNIVERSE, "Quest speedrunning completion scroll"),
			ModalWidget.of(InterfaceID.QuestRating.UNIVERSE, "Quest difficulty rating interface"),

			// The Digsite/Museum Stuff
			ModalWidget.of(InterfaceID.QipDigsiteCertLv1.EXAMNAME, "Digsite - Level 1 cert"),
			ModalWidget.of(InterfaceID.QipDigsiteCertLv2.EXAMNAME, "Digsite - Level 2 cert"),
			ModalWidget.of(InterfaceID.QipDigsiteCertLv3.EXAMNAME, "Digsite - Level 3 cert"),
			ModalWidget.of(InterfaceID.VmDigsite.ROOT_GRAPHIC1, "Varrock Museum display case"),
			ModalWidget.of(InterfaceID.VmTimeline.ROOT_GRAPHIC1, "Varrock Museum display case upstairs"),

			// Fairy Tale
			ModalWidget.of(InterfaceID.FairySymptoms.ROOT_MODEL0, "Fairytale 1 - Symptoms list"),
			ModalWidget.of(InterfaceID.Fairy2CertificateBroken.ROOT_MODEL0, "Fairytale 2 - Nuff's certificate"),
			ModalWidget.of(InterfaceID.Fairy2Message.ROOT_MODEL0, "Fairytale 2 - Nuff's certificate (study)"),
			ModalWidget.of(InterfaceID.Fairy2RunetempleSign.ROOT_MODEL0, "Fairytale 2 - Cosmic Altar sign"),

			// Shilo Village
			ModalWidget.of(InterfaceID.Messagescroll.ROOT_MODEL0, "Shilo Village - Crumpled Scroll"),
			ModalWidget.of(InterfaceID.MessagescrollHandwriting.ROOT_MODEL0, "Shilo Village - Tattered Scroll"),

			// One off quest interfaces
			ModalWidget.of(InterfaceID.FortisMuseum.UNIVERSE, "Ethically Acquired Antiquities - Museum"),
			ModalWidget.of(InterfaceID.TheFeudSafe.FEUD_SAFE, "The Feud - Safe"),
			ModalWidget.of(InterfaceID.ElemMagicpressPipes.BACKGROUNDM, "Elemental Workshop 2 - Pipe Puzzle"),
			ModalWidget.of(InterfaceID.PriestperilGravemonument.UNIVERSE, "Prist in Peril - Monument"),
			ModalWidget.of(InterfaceID.TribalDoor.UNIVERSE, "Tribal Totem - KURT door"),
			ModalWidget.of(InterfaceID.Stoneplaque.UNIVERSE, "Garden of Death - Tablets"),
			ModalWidget.of(InterfaceID.MmMessage.ROOT_MODEL0, "Monkey Madness - Story exposition(?)"),
			ModalWidget.of(InterfaceID.AhoyIslandmap.ROOT_RECT0, "Ghost Ahoy - Map"),
			ModalWidget.of(InterfaceID.AhoyRunedraw.ROOT_MODEL0, "Ghost Ahoy - Rune draw"),
			ModalWidget.of(InterfaceID.AnmaRgb.ROOT_GRAPHIC2, "Animal Magentism - Reasearch notes"),
			ModalWidget.of(InterfaceID.RegicideStill.ROOT_GRAPHIC0, "Regicide - Coal Tar Fractional still"),
			ModalWidget.of(InterfaceID.KingsLetterV2.KING_LETTER, "Regicide - Kings letter/MEP1 - Mourner Letter"),
			ModalWidget.of(InterfaceID.MourningGun.CENTRE, "MEP1 - Sheep gun"),
			ModalWidget.of(InterfaceID.MourningDeathaltarList.UNIVERSE, "MEP2 - Item List"),

	};
}
