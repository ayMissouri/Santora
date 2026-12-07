<div align="center">

<img src="shared/common/src/main/resources/assets/santora/icon.png" width="112" alt="Santora icon" />

# Santora

**A proper music player for Minecraft's own soundtrack.**

Browse every track as albums, by artist, or by update. Queue it, shuffle it, crossfade it,
and keep it playing wherever you go.

<br />

![Minecraft 1.21 – 26.4](https://img.shields.io/badge/Minecraft-1.21%20%E2%80%93%2026.4-4C9F70?style=flat-square)
![Loader: Fabric](https://img.shields.io/badge/Loader-Fabric-DBB668?style=flat-square)
![Side: Client](https://img.shields.io/badge/Side-Client--only-4C9BE3?style=flat-square)
![Java 21 | 25](https://img.shields.io/badge/Java-21%20%7C%2025-E3A44C?style=flat-square)
[![License: MIT](https://img.shields.io/badge/License-MIT-A970FF?style=flat-square)](LICENSE)

<br />

<img src="screenshots/location.png" width="840" alt="Santora album browser" />

</div>

---

## Features

- **The whole soundtrack, organized**: browse by album, artist, or Minecraft update, or just search.
- **Queue & playlists**: build a lineup, drag to reorder, save your own playlists, favorite what you love.
- **Smooth playback**: crossfade tracks into each other, tune fade length, add a delay between songs.
- **Now Playing HUD**: a draggable overlay that shows the current track anywhere on screen.
- **Listen together**: start a party, share a code, and everyone hears the same music in sync. Mark it public and anyone on your server can find it.
- **Make it yours**: pick a background and accent color, and dial the menu's opacity to see the game through it.
- **Works everywhere**: keeps playing across dimensions, deaths, and world swaps.

---

## Browse the soundtrack

Minecraft's soundtrack has grown huge. Santora lays the whole thing out four different ways so you
can always find what you're after.

<table>
  <tr>
    <td width="50%"><img src="screenshots/search.png" alt="Search every song" /></td>
    <td width="50%"><img src="screenshots/artist.png" alt="Browse by artist" /></td>
  </tr>
  <tr>
    <td align="center"><b>Search</b>: type to filter across every song instantly</td>
    <td align="center"><b>Artists</b>: Browse by the artists that created the songs</td>
  </tr>
  <tr>
    <td width="50%"><img src="screenshots/update.png" alt="Browse by update" /></td>
    <td width="50%"><img src="screenshots/playlists.png" alt="Custom playlists" /></td>
  </tr>
  <tr>
    <td align="center"><b>Updates</b>: grouped by which update the songs release with</td>
    <td align="center"><b>Playlists</b>: Favorites plus any custom playlists you want</td>
  </tr>
</table>

---

## Queue it up

Line up what plays next, drag tracks to reorder them and favorite the ones you love

<div align="center">
  <img src="screenshots/queue.png" width="760" alt="The play queue" />
</div>

---

## Listen together

Start a party and everyone hears the **same music, in sync**. Anyone can add tracks to the
shared queue and set their own volume, while the host stays in charge of skipping and pausing.
As the host you can make it so only you can add tracks to the queue too.

Open **Party**, hit **Host party**, and share the code. Friends paste it into **Join** and
they're listening along, on any server or world.

Tick **Public** before you host and the party also shows up under the **Public** tab for everyone playing on the same server, so people can join without needing the code.

<div align="center">
  <img src="screenshots/listening_party.png" width="720" alt="The Party tab" />
</div>

You can join your friends parties using a code. Everyone can add songs to the queue, but only the host can skip or pause.

<img src="screenshots/listening_party1.png" width="100%" alt="Host view beside a follower's view" />

<img src="screenshots/listening_party2.png" width="100%" alt="Two players listening to the same track in sync" />

<img src="screenshots/listening_party3.png" width="100%" alt="Party available to everyone when set to public" />

---

## Now Playing HUD

Turn on the overlay to keep the current track on screen while you play. Album art, title, artist, and a live progress bar. Drag it anywhere you like and it stays put.

<table>
  <tr>
    <td><img src="screenshots/now_playing.png" alt="Now Playing HUD" /></td>
    <td><img src="screenshots/now_playing2.png" alt="Now Playing HUD in the world" /></td>
  </tr>
</table>

---

## Make it yours

Set a background and accent color, then slide the opacity down to let the world show through the menu. The whole UI recolors to match.

<table>
  <tr>
    <td width="50%"><img src="screenshots/menu_look1.png" alt="Theme colors" /></td>
    <td width="50%"><img src="screenshots/menu_look2.png" alt="See-through menu" /></td>
  </tr>
  <tr>
    <td align="center">Background, accent, and HUD colors</td>
    <td align="center">Menu opacity turned down to 30%</td>
  </tr>
</table>

---

## Playback

Crossfade every track into the next, set how long the blend lasts, add a gap between songs, and
control Santora's volume independently of the rest of the game.

<div align="center">
  <img src="screenshots/playback_settings.png" width="720" alt="Playback settings" />
</div>

---

## Install

1. Install **Fabric Loader** for your Minecraft version.
2. Install **[Fabric API](https://modrinth.com/mod/fabric-api)**.
3. Download the latest release and drop it into your mods folder.
4. Launch the game and press **M**, or press the **♪** button in the top right corner to open the player.

From then on Santora checks the [releases page](https://github.com/ayMissouri/Santora/releases/latest)
when the game starts and shows a toast if a newer version is out. Turn it off under
**Settings → About** if you'd rather it didn't.

---

## Build it yourself

```bash
./gradlew buildAll          # every version
./gradlew :v26_4:build      # 26.4
./gradlew :v26_3:build      # 26.3
./gradlew :v26_2:build      # 26.2
./gradlew :v26_1:build      # 26.1
./gradlew :v1_21_11:build   # 1.21.11
./gradlew :v1_21_9:build    # 1.21.9 - 1.21.10
./gradlew :v1_21_6:build    # 1.21.6 - 1.21.8
./gradlew :v1_21_2:build    # 1.21.2 - 1.21.5
./gradlew :v1_21:build      # 1.21 - 1.21.1
```

Santora works with **1.21.x** as well as **26.1** through **26.4**.

| Download | Works on |
| --- | --- |
| `santora-mc1.21` | 1.21, 1.21.1 |
| `santora-mc1.21.2` | 1.21.2, 1.21.3, 1.21.4, 1.21.5 |
| `santora-mc1.21.6` | 1.21.6, 1.21.7, 1.21.8 |
| `santora-mc1.21.9` | 1.21.9, 1.21.10 |
| `santora-mc1.21.11` | 1.21.11 |
| `santora-mc26.1` | 26.1, 26.1.1, 26.1.2 |
| `santora-mc26.2` | 26.2 |
| `santora-mc26.3` | 26.3 |
| `santora-mc26.4` | 26.4 (rc-1 onwards) |

---


## License

Released under the [MIT License](LICENSE).
