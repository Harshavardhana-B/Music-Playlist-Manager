# Music Playlist Manager

A Java console-based music playlist application using a manually implemented Doubly Linked List and JLayer for MP3 playback.

## Features
- Add songs
- Delete songs
- Display playlist
- Search songs
- Play MP3 music
- Stop music
- Multithreaded playback

## Technologies
- Java 21
- Doubly Linked List
- Multithreading
- JLayer 1.0.1

## Project Structure
```text
Music Playlist Manager/
├── lib/
│   └── jlayer-1.0.1.jar
├── songs/
├── Main.java
├── Song.java
├── Playlist.java
└── MusicPlayer.java
```

## Commands

### Configure Java (if required)
```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

### Compile
```powershell
javac -cp ".;lib\jlayer-1.0.1.jar" Main.java Song.java Playlist.java MusicPlayer.java
```

### Run
```powershell
java -cp ".;lib\jlayer-1.0.1.jar" Main
```