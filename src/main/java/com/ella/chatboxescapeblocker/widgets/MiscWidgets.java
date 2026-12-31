package com.ella.chatboxescapeblocker.widgets;

import net.runelite.api.gameval.InterfaceID;

/**
 * Makeover, scrolls/books, Fossil Island, sailing, hunter, and other
 * miscellaneous interfaces.
 */
public final class MiscWidgets {
	private MiscWidgets() {
	}

	public static final ModalWidget[] WIDGETS = {

			// Character appearance/makeover interface
			ModalWidget.of(InterfaceID.Makeover.INFINITY, "Character makeover screen"),
			ModalWidget.of(InterfaceID.MakeoverMage.FRAME, "Make-over Mage interface"),

			ModalWidget.of(InterfaceID.Fairyrings.ROOT_RECT0, "Fairy ring teleport interface"),
			ModalWidget.of(InterfaceID.Longscroll.UNIVERSE, "Long scroll reading interface"),
			ModalWidget.of(InterfaceID.Xpreward.UNIVERSE, "XP reward lamp interface"),
			ModalWidget.of(InterfaceID.SailingMenu.UNIVERSE, "Charter ship destination menu"),
			ModalWidget.of(InterfaceID.ItemTransmog.UNIVERSE, "Item transmog (cosmetic override) interface"),
			ModalWidget.of(InterfaceID.SlayerTaskChoice.INFINITY, "Slayer task choice screen"),
			ModalWidget.of(InterfaceID.RunePouch.UNIVERSE, "Rune pouch contents"),
			ModalWidget.of(InterfaceID.Bookofscrolls.UNIVERSE, "Book of scrolls"),
			ModalWidget.of(InterfaceID.GravestoneRetrieval.UNIVERSE, "Gravestone item retrieval screen"),
			ModalWidget.of(InterfaceID.GryphonBoss.UNIVERSE, "Shellbane Gryphon boss stats screen"),
			ModalWidget.of(InterfaceID.Patchy.UNIVERSE, "Patchy (parrot) interface"),
			ModalWidget.of(InterfaceID.Note.UNIVERSE, "Note reading interface"),
			ModalWidget.of(InterfaceID.PrifRecipes.UNIVERSE, "Prifddinas recipe/creation interface"),
			ModalWidget.of(InterfaceID.NtkScores.ROOT_MODEL0, "Pyramid Plunder score screen"),
			ModalWidget.of(InterfaceID.Book.UNIVERSE, "Book reading interface"),
			ModalWidget.of(InterfaceID.IndexedBook.UNIVERSE, "Indexed Book reading interface"),
			ModalWidget.of(InterfaceID.Messagescroll2.ROOT_MODEL1, "Message scroll reading interface"),
			ModalWidget.of(InterfaceID.Glidermap.UNIVERSE, "Gnome glider destination map"),
			ModalWidget.of(InterfaceID.Letterscroll.ROOT_MODEL0, "Letter/scroll reading interface"),

			// Fossil island/varrock museum
			ModalWidget.of(InterfaceID.VmDigsite.ROOT_GRAPHIC1, "Varrock Museum display case"),
			ModalWidget.of(InterfaceID.MessagescrollHandwriting.ROOT_MODEL0, "Fossil cleaning note scroll"),
			ModalWidget.of(InterfaceID.FossilMushtrees.UNIVERSE, "Fossil Island mushroom tree interface"),
			ModalWidget.of(InterfaceID.FarmingTools.UNIVERSE, "Farming tool leprechaun interface"),
			ModalWidget.of(InterfaceID.FossilUnderwaterTraining.UNIVERSE,
					"Fossil Island underwater training interface"),

			// Sailing
			ModalWidget.of(InterfaceID.SailingLog.INFINITY, "Sailing - Captain's Log"),
			ModalWidget.of(InterfaceID.SailingBoatCargohold.UNIVERSE, "Sailing - Boat cargo hold"),
			ModalWidget.of(InterfaceID.SailingCustomisation.INFINITY, "Sailing - Boat customisation menu"),
			ModalWidget.of(InterfaceID.SailingBoatSelection.INFINITY, "Sailing - Boat selection menu"),
			ModalWidget.of(InterfaceID.SailingCrew.INFINITY, "Sailing - Crew management menu"),
			ModalWidget.of(InterfaceID.PortTaskBoard.INFINITY, "Sailing - Port task board"),

			// Hunter stuff
			ModalWidget.of(InterfaceID.HuntsmansKit.UNIVERSE, "Huntsman's kit interface"),

			// Warnings (basically none tested)
			ModalWidget.of(InterfaceID.CwsDoomsayer.CLOSE_BUTTON, "Warning - Config (Doomsayer)"),
			ModalWidget.of(InterfaceID.CwsWarning1.CWS_CLOSE, "Warning - Unknown (1)"),
			ModalWidget.of(InterfaceID.CwsWarning2.CWS_CLOSE, "Warning - Unknown (2)"),
			ModalWidget.of(InterfaceID.CwsWarning3.CWS_CLOSE, "Warning - Unknown (3)"),
			ModalWidget.of(InterfaceID.CwsWarning4.CWS_CLOSE, "Warning - Unknown (4)"),
			ModalWidget.of(InterfaceID.CwsWarning5.CWS_CLOSE, "Warning - Unknown (5)"),
			ModalWidget.of(InterfaceID.CwsWarning6.CWS_CLOSE, "Warning - Unknown (6)"),
			// 7 doesn't exist
			ModalWidget.of(InterfaceID.CwsWarning8.CWS_CLOSE, "Warning - Unknown (8)"),
			ModalWidget.of(InterfaceID.CwsWarning9.CWS_CLOSE, "Warning - Unknown (9)"),
			ModalWidget.of(InterfaceID.CwsWarning10.CWS_CLOSE, "Warning - Shantay Pass"),
			ModalWidget.of(InterfaceID.CwsWarning11.CWS_CLOSE, "Warning - Unknown (11)"),
			ModalWidget.of(InterfaceID.CwsWarning12.CWS_CLOSE, "Warning - Unknown (12)"),
			ModalWidget.of(InterfaceID.CwsWarning13.CWS_CLOSE, "Warning - Unknown (13)"),
			ModalWidget.of(InterfaceID.CwsWarning14.CWS_CLOSE, "Warning - Unknown (14)"),
			ModalWidget.of(InterfaceID.CwsWarning15.CWS_CLOSE, "Warning - Unknown (15)"),
			ModalWidget.of(InterfaceID.CwsWarning16.CWS_CLOSE, "Warning - Lumbridge Cellar"),
			ModalWidget.of(InterfaceID.CwsWarning17.CWS_CLOSE, "Warning - Unknown (17)"),
			ModalWidget.of(InterfaceID.CwsWarning18.CWS_CLOSE, "Warning - Unknown (18)"),
			ModalWidget.of(InterfaceID.CwsWarning19.CWS_CLOSE, "Warning - Unknown (19)"),
			ModalWidget.of(InterfaceID.CwsWarning20.CWS_CLOSE, "Warning - Mort Myre Swamp"),
			ModalWidget.of(InterfaceID.CwsWarning21.CWS_CLOSE, "Warning - Unknown (21)"),
			ModalWidget.of(InterfaceID.CwsWarning22.CWS_CLOSE, "Warning - Unknown (22)"),
			ModalWidget.of(InterfaceID.CwsWarning23.CWS_CLOSE, "Warning - Unknown (23)"),
			ModalWidget.of(InterfaceID.CwsWarning24.CWS_CLOSE, "Warning - Death Plateau"),
			ModalWidget.of(InterfaceID.CwsWarning25.CWS_CLOSE, "Warning - Unknown (25)"),

			// Otto's grotto "My Notes"
			ModalWidget.of(InterfaceID.BrutFoundDoc.ROOT_MODEL0, "My Notes (collection log)"),

			// Currently glitched/escape doesn't close
			// InterfaceID.DisplaynameMenu.INFINITE
			// InterfaceID.Smithing.UNIVERSE
			// InterfaceID.CraftingGold.UNIVERS
	};
}
