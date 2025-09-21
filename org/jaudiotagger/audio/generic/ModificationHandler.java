package org.jaudiotagger.audio.generic;

import java.io.File;
import java.util.Iterator;
import java.util.Vector;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.ModifyVetoException;

public class ModificationHandler implements AudioFileModificationListener {
   private Vector<AudioFileModificationListener> listeners = new Vector<>();

   public void addAudioFileModificationListener(AudioFileModificationListener var1) {
      if (!this.listeners.contains(var1)) {
         this.listeners.add(var1);
      }
   }

   @Override
   public void fileModified(AudioFile var1, File var2) throws ModifyVetoException {
      for (AudioFileModificationListener var3 : this.listeners) {
         try {
            var3.fileModified(var1, var2);
         } catch (ModifyVetoException var5) {
            this.vetoThrown(var3, var1, var5);
            throw var5;
         }
      }
   }

   @Override
   public void fileOperationFinished(File var1) {
      Iterator var2 = this.listeners.iterator();

      while (var2.hasNext()) {
         ((AudioFileModificationListener)var2.next()).fileOperationFinished(var1);
      }
   }

   @Override
   public void fileWillBeModified(AudioFile var1, boolean var2) throws ModifyVetoException {
      for (AudioFileModificationListener var3 : this.listeners) {
         try {
            var3.fileWillBeModified(var1, var2);
         } catch (ModifyVetoException var5) {
            this.vetoThrown(var3, var1, var5);
            throw var5;
         }
      }
   }

   public void removeAudioFileModificationListener(AudioFileModificationListener var1) {
      if (this.listeners.contains(var1)) {
         this.listeners.remove(var1);
      }
   }

   @Override
   public void vetoThrown(AudioFileModificationListener var1, AudioFile var2, ModifyVetoException var3) {
      Iterator var4 = this.listeners.iterator();

      while (var4.hasNext()) {
         ((AudioFileModificationListener)var4.next()).vetoThrown(var1, var2, var3);
      }
   }
}
