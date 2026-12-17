package org.bukkit.block;

import org.bukkit.Instrument;
import org.bukkit.Note;

public interface NoteBlock extends BlockState {

    public Note getNote();

    public byte getRawNote();

    public void setNote(Note note);

    public void setRawNote(byte note);

    public boolean play();

    public boolean play(byte instrument, byte note);

    public boolean play(Instrument instrument, Note note);
}
