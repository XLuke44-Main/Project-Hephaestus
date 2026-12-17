package org.bukkit;

import java.util.HashMap;
import java.util.Map;

public class Note {

    public enum Tone {
        F((byte) -0x1, true),
        G((byte) 0x1, true),
        A((byte) 0x3, true),
        B((byte) 0x5, false),
        C((byte) 0x6, true),
        D((byte) 0x8, true),
        E((byte) 0xA, false);

        private final boolean sharpable;
        private final byte id;
        private static final Map<Byte, Note.Tone> tones = new HashMap<Byte, Note.Tone>();

        public static final byte TONES_COUNT;

        private Tone(byte id, boolean sharpable) {
            this.id = id;
            this.sharpable = sharpable;
        }

        public byte getId() {
            return getId(false);
        }

        public byte getId(boolean sharped) {
            byte tempId = (byte) (sharped && sharpable ? id + 1 : id);

            while (tempId < 0) {
                tempId += TONES_COUNT;
            }
            return (byte) (tempId % TONES_COUNT);
        }

        public boolean isSharpable() {
            return sharpable;
        }

        public boolean isSharped(byte id) {
            if (id == getId(false)) {
                return false;
            } else if (id == getId(true)) {
                return true;
            } else {

                throw new IllegalArgumentException("The id isn't matching to the tone.");
            }
        }

        public static Tone getToneById(byte id) {
            return tones.get(id);
        }

        static {
            byte lowest = F.id;
            byte highest = F.id;
            for (Tone tone : Tone.values()) {
                byte id = tone.id;
                tones.put(id, tone);
                if (id < lowest) {
                    lowest = id;
                }
                if (tone.isSharpable()) {
                    id++;
                    tones.put(id, tone);
                }
                if (id > highest) {
                    highest = id;
                }
            }

            TONES_COUNT = (byte) (highest - lowest + 1);
            tones.put((byte) (TONES_COUNT - 1), F);
        }
    }

    private final byte note;

    public Note(byte note) {
        if (note < 0 || note > 24) {
            throw new IllegalArgumentException("The note value has to be between 0 and 24.");
        }
        this.note = note;
    }

    public Note(byte octave, Tone note, boolean sharped) {
        if (sharped && !note.isSharpable()) {
            throw new IllegalArgumentException("This tone could not be sharped.");
        }
        if (octave < 0 || octave > 2 || (octave == 2 && !(note == Tone.F && sharped))) {
            throw new IllegalArgumentException("Tone and octave have to be between F#0 and F#2");
        }
        this.note = (byte) (octave * Tone.TONES_COUNT + note.getId(sharped));
    }

    public byte getId() {
        return note;
    }

    public int getOctave() {
        return note / Tone.TONES_COUNT;
    }

    private byte getToneByte() {
        return (byte) (note % Tone.TONES_COUNT);
    }

    public Tone getTone() {
        return Tone.getToneById(getToneByte());
    }

    public boolean isSharped() {
        byte note = getToneByte();
        return Tone.getToneById(note).isSharped(note);
    }

}
