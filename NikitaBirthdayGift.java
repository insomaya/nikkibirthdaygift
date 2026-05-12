import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.ImageIcon;
import javax.sound.sampled.*;
import java.io.File;
import java.awt.Image;

public class BirthdayGift {
    public static void main(String[] args) {
        // Makes the windows look modern
        try { 
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); 
        } catch (Exception e) {}

        String title = "System Access: Birthday.exe";

        // --- CHAPTER 0: IDENTITY VERIFICATION ---
        boolean nameVerified = false;
        while (!nameVerified) {
            String nameInput = JOptionPane.showInputDialog(null, 
                "Please enter your full name:", 
                "Identity Verification", JOptionPane.QUESTION_MESSAGE);

            if (nameInput == null) System.exit(0);

            if (nameInput.trim().equalsIgnoreCase("Nikita Riznyk")) {
                nameVerified = true;
                JOptionPane.showMessageDialog(null, "Identity Confirmed: Welcome, Nikita.", "Access Granted", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "User not recognized. Access Denied.", "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }

        // --- CHAPTER 1: THE COORDINATE SECURITY GATE ---
        String password = "";
        int attempts = 0;
        boolean accessGranted = false;

        while (!accessGranted) {
            password = JOptionPane.showInputDialog(null, 
                "Attempt " + (attempts + 1) + ": Please enter the secret coordinates to proceed :", 
                "Security Check", JOptionPane.QUESTION_MESSAGE);

            if (password == null) System.exit(0);

            if (password.equals("53.38079929388395, -1.487514786551031") || password.equals("53.38081, -1.48744")) {
                accessGranted = true;
            } else {
                attempts++;
                if (attempts >= 5) {
                    JOptionPane.showMessageDialog(null, "Multiple security breaches detected.\nMessage your girlfriend for help.", "SYSTEM LOCK", JOptionPane.ERROR_MESSAGE);
                } else if (attempts >= 3) {
                    int wantHint = JOptionPane.showConfirmDialog(null, "Having trouble? Would you like a hint?", "System Hint", JOptionPane.YES_NO_OPTION);
                    if (wantHint == JOptionPane.YES_OPTION) {
                        String hintAnswer = JOptionPane.showInputDialog(null, "Hint: At what event did we meet?");
                        if (hintAnswer != null) {
                            hintAnswer = hintAnswer.toLowerCase();
                            if (hintAnswer.contains("poptarts") || hintAnswer.contains("uni")) {
                                JOptionPane.showMessageDialog(null, "Close! Think... 'Coordinates'.");
                            }
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect coordinates. Try again.");
                }
            }
        }

        JOptionPane.showMessageDialog(null, "Location Match: Found. ❤️", title, JOptionPane.INFORMATION_MESSAGE);

        // --- CHAPTER 2: THE HEARTFELT OPENING ---
        String[] intro = {
            "Hi my love.", "I hope you are well.", "I've thought a lot about what to get you...",
            "So... instead of buying you something...", "I built you something.",
            "Anyways, here's your birthday present.", "(Turn your volume up! 🔊)"
        };
        for (String s : intro) JOptionPane.showMessageDialog(null, s, "For You", JOptionPane.PLAIN_MESSAGE);

        // --- CHAPTER 3: THE SONG (Music and Photo start here!) ---
        playMusic("C:\\Users\\Maya\\OneDrive\\Desktop\\JavaProject\\src\\dreams_tonite_recording.wav");
        
        // Load and Scale the Photo
        ImageIcon originalIcon = new ImageIcon("C:\\Users\\Maya\\OneDrive\\Desktop\\JavaProject\\src\\birthdayphoto.jpeg");
        Image scaledImg = originalIcon.getImage().getScaledInstance(100, -1, Image.SCALE_SMOOTH);
        ImageIcon lyricsIcon = new ImageIcon(scaledImg);

        String[] lyrics = {
            "🎶 Rode here on the bus...", "🎶 Now you're one of us...", "🎶 It was magic hour.",
            "🎶 Counting motorbikes...", "🎶 On the turnpike...", "🎶 One of Eisenhower's.",
            "🎶 Live your life on a merry-go-round...", "🎶 Who starts a fire just to let it go out?",
            "🎶 If I saw you on the street...", "🎶 Would I have you in my dreams tonight?",
            "🎶 If I saw you on the street...", "🎶 Would I have you in my dreams tonight? Tonight."
        };

        for (String lyric : lyrics) {
            JOptionPane.showMessageDialog(null, lyric, "Now Playing: Dreams Tonite", JOptionPane.PLAIN_MESSAGE, lyricsIcon);
        }

        // --- CHAPTER 4: THE MUSICAL REVEAL ---
        String[] musicReveal = {
            "I hope you loved it as much as I love you.", "By the way, if you couldn't tell...",
            "I recorded that music!", "I spent a few days learning it on the guitar.",
            "Then I recorded a few chords on an electric piano.", "And then designed a drum beat on music software.",
            "Added it all together and we have this (kind of) masterpiece.",
            "I have to say, creating the code was a lot easier than learning the music!",
            "But for you, I would do anything.", "You make me a smarter woman.",
            "You make me more creative.", "You make me better in every way imaginable."
        };
        for (String s : musicReveal) JOptionPane.showMessageDialog(null, s, title, JOptionPane.PLAIN_MESSAGE);

        // --- CHAPTER 5: THE CIRCLE OF LOVE ---
        String[] communityIntro = {
            "You are a wonderful son, a loyal brother, and an incredible boyfriend.",
            "But you are also the kind of friend people are lucky to find once in a lifetime.",
            "I reached out to the people who know you best...",
            "...and here is what your friends have to say to you:"
        };
        for (String s : communityIntro) JOptionPane.showMessageDialog(null, s, "The People Who Love You", JOptionPane.PLAIN_MESSAGE);

        String[] friendQuotes = {
            "\"Finlay: From our first meeting outside the IC until now,\nyou have been one of my closest friends at uni, one you can talk to\nabout literally anything. Happy birthday mate.\"",
            
            "\"Kieren: Happy Birthday Nikki, finally 21 at long last.\nThree years of friendship have gone by fast.\nI lucked out sitting next to you. Happy birthday!\"",
            
            "\"Lucas: Happy birthday bro! Have a smashing day!\nIt has been a full decade of friendship!\"",
            
            "\"Jobie: Happy birthday bro! I hope you experience San Andreas\nand Cyberpunk in the near future!\"",
            
            "\"Ted: Happy birthday Nikki, welcome to the big 21!\nI'm sure we'll have many adventures for years to come!\"",
            
            "\"Matt: I will always remember the twats podcast idea.\nThat might not have taken off but we are still twats!\""
        };

        for (String quote : friendQuotes) {
            JOptionPane.showMessageDialog(null, quote, "Friendship ❤️", JOptionPane.INFORMATION_MESSAGE);
        }

        // --- CHAPTER 6: THE FINAL SIGN-OFF ---
        JOptionPane.showMessageDialog(null, "See? Everyone agrees.", title, JOptionPane.PLAIN_MESSAGE);
        JOptionPane.showMessageDialog(null, "You don't even have to try; you just are who you are", title, JOptionPane.PLAIN_MESSAGE);
        JOptionPane.showMessageDialog(null, "and that is enough to change my whole world.", title, JOptionPane.PLAIN_MESSAGE);
        JOptionPane.showMessageDialog(null, "Happy Birthday Nikita, I love you! ❤️", title, JOptionPane.PLAIN_MESSAGE);

        try { Thread.sleep(3000); } catch (InterruptedException e) {}
        System.exit(0);
    }

    public static void playMusic(String filePath) {
        new Thread(() -> {
            try {
                File musicPath = new File(filePath);
                if (musicPath.exists()) {
                    AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath.getAbsoluteFile());
                    Clip clip = AudioSystem.getClip();
                    clip.open(audioInput);
                    clip.start();
                } else {
                    System.out.println("Can't find the audio file: " + filePath);
                }
            } catch (Exception ex) {
                System.out.println("Error playing audio: " + ex.getMessage());
            }
        }).start();
    }
}