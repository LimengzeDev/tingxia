package org.jaudiotagger.audio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;
import org.jaudiotagger.audio.aiff.AiffFileReader;
import org.jaudiotagger.audio.asf.AsfFileReader;
import org.jaudiotagger.audio.asf.AsfFileWriter;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.audio.exceptions.ReadOnlyFileException;
import org.jaudiotagger.audio.flac.FlacFileReader;
import org.jaudiotagger.audio.flac.FlacFileWriter;
import org.jaudiotagger.audio.generic.AudioFileModificationListener;
import org.jaudiotagger.audio.generic.AudioFileReader;
import org.jaudiotagger.audio.generic.AudioFileWriter;
import org.jaudiotagger.audio.generic.ModificationHandler;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp3.MP3FileReader;
import org.jaudiotagger.audio.mp3.MP3FileWriter;
import org.jaudiotagger.audio.mp4.Mp4FileReader;
import org.jaudiotagger.audio.mp4.Mp4FileWriter;
import org.jaudiotagger.audio.ogg.OggFileReader;
import org.jaudiotagger.audio.ogg.OggFileWriter;
import org.jaudiotagger.audio.real.RealFileReader;
import org.jaudiotagger.audio.wav.WavFileReader;
import org.jaudiotagger.audio.wav.WavFileWriter;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.TagException;

public class AudioFileIO {
   private static AudioFileIO defaultInstance;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio");
   private final ModificationHandler modificationHandler;
   private Map<String, AudioFileReader> readers = new HashMap<>();
   private Map<String, AudioFileWriter> writers = new HashMap<>();

   public AudioFileIO() {
      this.modificationHandler = new ModificationHandler();
      this.prepareReadersAndWriters();
   }

   public static void delete(AudioFile var0) throws CannotReadException, CannotWriteException {
      getDefaultAudioFileIO().deleteTag(var0);
   }

   public static AudioFileIO getDefaultAudioFileIO() {
      if (defaultInstance == null) {
         defaultInstance = new AudioFileIO();
      }

      return defaultInstance;
   }

   private void prepareReadersAndWriters() {
      this.readers.put(SupportedFileFormat.OGG.getFilesuffix(), new OggFileReader());
      this.readers.put(SupportedFileFormat.FLAC.getFilesuffix(), new FlacFileReader());
      this.readers.put(SupportedFileFormat.MP3.getFilesuffix(), new MP3FileReader());
      this.readers.put(SupportedFileFormat.MP4.getFilesuffix(), new Mp4FileReader());
      this.readers.put(SupportedFileFormat.M4A.getFilesuffix(), new Mp4FileReader());
      this.readers.put(SupportedFileFormat.M4P.getFilesuffix(), new Mp4FileReader());
      this.readers.put(SupportedFileFormat.M4B.getFilesuffix(), new Mp4FileReader());
      this.readers.put(SupportedFileFormat.WAV.getFilesuffix(), new WavFileReader());
      this.readers.put(SupportedFileFormat.WMA.getFilesuffix(), new AsfFileReader());
      this.readers.put(SupportedFileFormat.AIF.getFilesuffix(), new AiffFileReader());
      RealFileReader var1 = new RealFileReader();
      this.readers.put(SupportedFileFormat.RA.getFilesuffix(), var1);
      this.readers.put(SupportedFileFormat.RM.getFilesuffix(), var1);
      this.writers.put(SupportedFileFormat.OGG.getFilesuffix(), new OggFileWriter());
      this.writers.put(SupportedFileFormat.FLAC.getFilesuffix(), new FlacFileWriter());
      this.writers.put(SupportedFileFormat.MP3.getFilesuffix(), new MP3FileWriter());
      this.writers.put(SupportedFileFormat.MP4.getFilesuffix(), new Mp4FileWriter());
      this.writers.put(SupportedFileFormat.M4A.getFilesuffix(), new Mp4FileWriter());
      this.writers.put(SupportedFileFormat.M4P.getFilesuffix(), new Mp4FileWriter());
      this.writers.put(SupportedFileFormat.M4B.getFilesuffix(), new Mp4FileWriter());
      this.writers.put(SupportedFileFormat.WAV.getFilesuffix(), new WavFileWriter());
      this.writers.put(SupportedFileFormat.WMA.getFilesuffix(), new AsfFileWriter());
      this.writers.values().iterator();
      Iterator var2 = this.writers.values().iterator();

      while (var2.hasNext()) {
         ((AudioFileWriter)var2.next()).setAudioFileModificationListener(this.modificationHandler);
      }
   }

   public static AudioFile read(File var0) throws CannotReadException, IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      return getDefaultAudioFileIO().readFile(var0);
   }

   public static void write(AudioFile var0) throws CannotWriteException {
      getDefaultAudioFileIO().writeFile(var0);
   }

   public void addAudioFileModificationListener(AudioFileModificationListener var1) {
      this.modificationHandler.addAudioFileModificationListener(var1);
   }

   public void checkFileExists(File var1) throws FileNotFoundException {
      Logger var3 = logger;
      StringBuilder var2 = new StringBuilder();
      var2.append("Reading file:path");
      var2.append(var1.getPath());
      var2.append(":abs:");
      var2.append(var1.getAbsolutePath());
      var3.config(var2.toString());
      if (!var1.exists()) {
         Logger var4 = logger;
         StringBuilder var5 = new StringBuilder();
         var5.append("Unable to find:");
         var5.append(var1.getPath());
         var4.severe(var5.toString());
         throw new FileNotFoundException(ErrorMessage.UNABLE_TO_FIND_FILE.getMsg(var1.getPath()));
      }
   }

   public void deleteTag(AudioFile var1) throws CannotReadException, CannotWriteException {
      String var3 = Utils.getExtension(var1.getFile());
      Object var2 = this.writers.get(var3);
      if (var2 != null) {
         ((AudioFileWriter)var2).delete(var1);
      } else {
         throw new CannotWriteException(ErrorMessage.NO_DELETER_FOR_THIS_FORMAT.getMsg(var3));
      }
   }

   public AudioFile readFile(File var1) throws CannotReadException, IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      this.checkFileExists(var1);
      String var2 = Utils.getExtension(var1);
      AudioFileReader var3 = this.readers.get(var2);
      if (var3 != null) {
         return var3.read(var1);
      } else {
         throw new CannotReadException(ErrorMessage.NO_READER_FOR_THIS_FORMAT.getMsg(var2));
      }
   }

   public void removeAudioFileModificationListener(AudioFileModificationListener var1) {
      this.modificationHandler.removeAudioFileModificationListener(var1);
   }

   public void writeFile(AudioFile var1) throws CannotWriteException {
      String var2 = Utils.getExtension(var1.getFile());
      AudioFileWriter var3 = this.writers.get(var2);
      if (var3 != null) {
         var3.write(var1);
      } else {
         throw new CannotWriteException(ErrorMessage.NO_WRITER_FOR_THIS_FORMAT.getMsg(var2));
      }
   }
}
