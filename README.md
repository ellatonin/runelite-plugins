# Simple AFK Timer

A [RuneLite](https://runelite.net/) plugin that notifies you once you've gone idle - no keyboard or
mouse input - for a configurable amount of time, with a sidebar infobox that counts down to it.

## Configuration

- **AFK threshold** - how long you have to be idle before you're notified, in seconds.
- **Show countdown infobox** - show a sidebar infobox counting down to the AFK threshold while
  you're idle. Once it reaches zero it switches to showing "AFK" in red and stays up until you
  move the mouse or press a key.
- **Repeat while AFK** - if checked, keep notifying every time another full threshold's worth of
  idle time passes (e.g. every 60s) instead of just once per AFK session. Also restarts the
  countdown infobox each time.
- **Notification** - how to notify you (tray popup, game message, flash, sound, etc.) once the
  threshold is reached. Uses RuneLite's standard notification settings.
