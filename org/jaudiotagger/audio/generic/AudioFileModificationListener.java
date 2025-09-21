package org.jaudiotagger.audio.generic;

import java.io.File;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.ModifyVetoException;

public interface AudioFileModificationListener {
   void fileModified(AudioFile var1, File var2) throws ModifyVetoException;

   void fileOperationFinished(File var1);

   void fileWillBeModified(AudioFile var1, boolean var2) throws ModifyVetoException;

   void vetoThrown(AudioFileModificationListener var1, AudioFile var2, ModifyVetoException var3);
}
