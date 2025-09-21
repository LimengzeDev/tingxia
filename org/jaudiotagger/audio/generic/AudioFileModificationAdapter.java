package org.jaudiotagger.audio.generic;

import java.io.File;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.ModifyVetoException;

public class AudioFileModificationAdapter implements AudioFileModificationListener {
   @Override
   public void fileModified(AudioFile var1, File var2) throws ModifyVetoException {
   }

   @Override
   public void fileOperationFinished(File var1) {
   }

   @Override
   public void fileWillBeModified(AudioFile var1, boolean var2) throws ModifyVetoException {
   }

   @Override
   public void vetoThrown(AudioFileModificationListener var1, AudioFile var2, ModifyVetoException var3) {
   }
}
