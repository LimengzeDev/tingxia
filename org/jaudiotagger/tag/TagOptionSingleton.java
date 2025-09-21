package org.jaudiotagger.tag;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody;
import org.jaudiotagger.tag.id3.framebody.FrameBodyCOMM;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTIPL;
import org.jaudiotagger.tag.id3.framebody.ID3v24FrameBody;
import org.jaudiotagger.tag.lyrics3.Lyrics3v2Fields;
import org.jaudiotagger.tag.options.PadNumberOption;
import org.jaudiotagger.tag.reference.GenreTypes;
import org.jaudiotagger.tag.reference.ID3V2Version;
import org.jaudiotagger.tag.reference.Languages;

public class TagOptionSingleton {
   private static String DEFAULT = "default";
   private static String defaultOptions = "default";
   private static HashMap<String, TagOptionSingleton> tagOptionTable = new HashMap<>();
   private boolean filenameTagSave;
   private boolean id3v1Save;
   private boolean id3v1SaveAlbum;
   private boolean id3v1SaveArtist;
   private boolean id3v1SaveComment;
   private boolean id3v1SaveGenre;
   private boolean id3v1SaveTitle;
   private boolean id3v1SaveTrack;
   private boolean id3v1SaveYear;
   private byte id3v23DefaultTextEncoding;
   private byte id3v24DefaultTextEncoding;
   private byte id3v24UnicodeTextEncoding;
   private boolean id3v2PaddingCopyTag;
   private boolean id3v2PaddingWillShorten;
   private boolean id3v2Save;
   private ID3V2Version id3v2Version;
   private boolean isAPICDescriptionITunesCompatible;
   private boolean isAndroid;
   private boolean isEncodeUTF16BomAsLittleEndian;
   private boolean isWriteMp3GenresAsText;
   private boolean isWriteMp4GenresAsText;
   private HashMap<Class<? extends ID3v24FrameBody>, LinkedList<String>> keywordMap = new HashMap<>();
   private String language;
   private boolean lyrics3KeepEmptyFieldIfRead;
   private boolean lyrics3Save;
   private boolean lyrics3SaveEmptyField;
   private HashMap<String, Boolean> lyrics3SaveFieldMap = new HashMap<>();
   private int numberMP3SyncFrame;
   private boolean originalSavedAfterAdjustingID3v2Padding;
   private PadNumberOption padNumberTotalLength;
   private boolean padNumbers;
   private HashMap<String, String> parenthesisMap = new HashMap<>();
   private int playerCompatability;
   private boolean removeTrailingTerminatorOnWrite;
   private HashMap<String, String> replaceWordMap = new HashMap<>();
   private boolean resetTextEncodingForExistingFrames;
   private byte timeStampFormat;
   private boolean truncateTextWithoutErrors;
   private boolean unsyncTags;
   private long writeChunkSize;

   private TagOptionSingleton() {
      this.language = "eng";
      this.filenameTagSave = false;
      this.id3v1Save = true;
      this.id3v1SaveAlbum = true;
      this.id3v1SaveArtist = true;
      this.id3v1SaveComment = true;
      this.id3v1SaveGenre = true;
      this.id3v1SaveTitle = true;
      this.id3v1SaveTrack = true;
      this.id3v1SaveYear = true;
      this.id3v2PaddingCopyTag = true;
      this.id3v2PaddingWillShorten = false;
      this.id3v2Save = true;
      this.lyrics3KeepEmptyFieldIfRead = false;
      this.lyrics3Save = true;
      this.lyrics3SaveEmptyField = false;
      this.originalSavedAfterAdjustingID3v2Padding = true;
      this.timeStampFormat = 2;
      this.numberMP3SyncFrame = 3;
      this.unsyncTags = false;
      this.removeTrailingTerminatorOnWrite = true;
      this.id3v23DefaultTextEncoding = 0;
      this.id3v24DefaultTextEncoding = 0;
      this.id3v24UnicodeTextEncoding = 1;
      this.resetTextEncodingForExistingFrames = false;
      this.truncateTextWithoutErrors = false;
      this.padNumbers = false;
      this.padNumberTotalLength = PadNumberOption.PAD_ONE_ZERO;
      this.isAndroid = false;
      this.isAPICDescriptionITunesCompatible = false;
      this.isEncodeUTF16BomAsLittleEndian = true;
      this.playerCompatability = -1;
      this.writeChunkSize = 5000000L;
      this.isWriteMp4GenresAsText = false;
      this.isWriteMp3GenresAsText = false;
      this.id3v2Version = ID3V2Version.ID3_V23;
      this.setToDefault();
   }

   public static TagOptionSingleton getInstance() {
      return getInstance(defaultOptions);
   }

   public static TagOptionSingleton getInstance(String var0) {
      TagOptionSingleton var2 = tagOptionTable.get(var0);
      TagOptionSingleton var1 = var2;
      if (var2 == null) {
         var1 = new TagOptionSingleton();
         tagOptionTable.put(var0, var1);
      }

      return var1;
   }

   public static String getInstanceKey() {
      return defaultOptions;
   }

   public void addKeyword(Class<? extends ID3v24FrameBody> var1, String var2) throws TagException {
      if (AbstractID3v2FrameBody.class.isAssignableFrom(var1)) {
         if (var2 != null && var2.length() > 0) {
            LinkedList var4;
            if (!this.keywordMap.containsKey(var1)) {
               LinkedList var3 = new LinkedList();
               this.keywordMap.put(var1, var3);
               var4 = var3;
            } else {
               var4 = this.keywordMap.get(var1);
            }

            var4.add(var2);
         }
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Invalid class type. Must be AbstractId3v2FrameBody ");
         var5.append(var1);
         throw new TagException(var5.toString());
      }
   }

   public void addParenthesis(String var1, String var2) {
      this.parenthesisMap.put(var1, var2);
   }

   public void addReplaceWord(String var1, String var2) {
      this.replaceWordMap.put(var1, var2);
   }

   public ID3V2Version getID3V2Version() {
      return this.id3v2Version;
   }

   public byte getId3v23DefaultTextEncoding() {
      return this.id3v23DefaultTextEncoding;
   }

   public byte getId3v24DefaultTextEncoding() {
      return this.id3v24DefaultTextEncoding;
   }

   public byte getId3v24UnicodeTextEncoding() {
      return this.id3v24UnicodeTextEncoding;
   }

   public Iterator<Class<? extends ID3v24FrameBody>> getKeywordIterator() {
      return this.keywordMap.keySet().iterator();
   }

   public Iterator<String> getKeywordListIterator(Class<? extends ID3v24FrameBody> var1) {
      return this.keywordMap.get(var1).iterator();
   }

   public String getLanguage() {
      return this.language;
   }

   public boolean getLyrics3SaveField(String var1) {
      return this.lyrics3SaveFieldMap.get(var1);
   }

   public HashMap<String, Boolean> getLyrics3SaveFieldMap() {
      return this.lyrics3SaveFieldMap;
   }

   public String getNewReplaceWord(String var1) {
      return this.replaceWordMap.get(var1);
   }

   public int getNumberMP3SyncFrame() {
      return this.numberMP3SyncFrame;
   }

   public Iterator<String> getOldReplaceWordIterator() {
      return this.replaceWordMap.keySet().iterator();
   }

   public Iterator<String> getOpenParenthesisIterator() {
      return this.parenthesisMap.keySet().iterator();
   }

   public PadNumberOption getPadNumberTotalLength() {
      return this.padNumberTotalLength;
   }

   public int getPlayerCompatability() {
      return this.playerCompatability;
   }

   public byte getTimeStampFormat() {
      return this.timeStampFormat;
   }

   public long getWriteChunkSize() {
      return this.writeChunkSize;
   }

   public boolean isAPICDescriptionITunesCompatible() {
      return this.isAPICDescriptionITunesCompatible;
   }

   public boolean isAndroid() {
      return this.isAndroid;
   }

   public boolean isEncodeUTF16BomAsLittleEndian() {
      return this.isEncodeUTF16BomAsLittleEndian;
   }

   public boolean isFilenameTagSave() {
      return this.filenameTagSave;
   }

   public boolean isId3v1Save() {
      return this.id3v1Save;
   }

   public boolean isId3v1SaveAlbum() {
      return this.id3v1SaveAlbum;
   }

   public boolean isId3v1SaveArtist() {
      return this.id3v1SaveArtist;
   }

   public boolean isId3v1SaveComment() {
      return this.id3v1SaveComment;
   }

   public boolean isId3v1SaveGenre() {
      return this.id3v1SaveGenre;
   }

   public boolean isId3v1SaveTitle() {
      return this.id3v1SaveTitle;
   }

   public boolean isId3v1SaveTrack() {
      return this.id3v1SaveTrack;
   }

   public boolean isId3v1SaveYear() {
      return this.id3v1SaveYear;
   }

   public boolean isId3v2PaddingCopyTag() {
      return this.id3v2PaddingCopyTag;
   }

   public boolean isId3v2PaddingWillShorten() {
      return this.id3v2PaddingWillShorten;
   }

   public boolean isId3v2Save() {
      return this.id3v2Save;
   }

   public boolean isLyrics3KeepEmptyFieldIfRead() {
      return this.lyrics3KeepEmptyFieldIfRead;
   }

   public boolean isLyrics3Save() {
      return this.lyrics3Save;
   }

   public boolean isLyrics3SaveEmptyField() {
      return this.lyrics3SaveEmptyField;
   }

   public boolean isOpenParenthesis(String var1) {
      return this.parenthesisMap.containsKey(var1);
   }

   public boolean isOriginalSavedAfterAdjustingID3v2Padding() {
      return this.originalSavedAfterAdjustingID3v2Padding;
   }

   public boolean isPadNumbers() {
      return this.padNumbers;
   }

   public boolean isRemoveTrailingTerminatorOnWrite() {
      return this.removeTrailingTerminatorOnWrite;
   }

   public boolean isResetTextEncodingForExistingFrames() {
      return this.resetTextEncodingForExistingFrames;
   }

   public boolean isTruncateTextWithoutErrors() {
      return this.truncateTextWithoutErrors;
   }

   public boolean isUnsyncTags() {
      return this.unsyncTags;
   }

   public boolean isWriteMp3GenresAsText() {
      return this.isWriteMp3GenresAsText;
   }

   public boolean isWriteMp4GenresAsText() {
      return this.isWriteMp4GenresAsText;
   }

   public void setAPICDescriptionITunesCompatible(boolean var1) {
      this.isAPICDescriptionITunesCompatible = var1;
   }

   public void setAndroid(boolean var1) {
      this.isAndroid = var1;
   }

   public void setEncodeUTF16BomAsLittleEndian(boolean var1) {
      this.isEncodeUTF16BomAsLittleEndian = var1;
   }

   public void setFilenameTagSave(boolean var1) {
      this.filenameTagSave = var1;
   }

   public void setID3V2Version(ID3V2Version var1) {
      this.id3v2Version = var1;
   }

   public void setId3v1Save(boolean var1) {
      this.id3v1Save = var1;
   }

   public void setId3v1SaveAlbum(boolean var1) {
      this.id3v1SaveAlbum = var1;
   }

   public void setId3v1SaveArtist(boolean var1) {
      this.id3v1SaveArtist = var1;
   }

   public void setId3v1SaveComment(boolean var1) {
      this.id3v1SaveComment = var1;
   }

   public void setId3v1SaveGenre(boolean var1) {
      this.id3v1SaveGenre = var1;
   }

   public void setId3v1SaveTitle(boolean var1) {
      this.id3v1SaveTitle = var1;
   }

   public void setId3v1SaveTrack(boolean var1) {
      this.id3v1SaveTrack = var1;
   }

   public void setId3v1SaveYear(boolean var1) {
      this.id3v1SaveYear = var1;
   }

   public void setId3v23DefaultTextEncoding(byte var1) {
      if (var1 == 0 || var1 == 1) {
         this.id3v23DefaultTextEncoding = var1;
      }
   }

   public void setId3v24DefaultTextEncoding(byte var1) {
      if (var1 == 0 || var1 == 1 || var1 == 2 || var1 == 3) {
         this.id3v24DefaultTextEncoding = var1;
      }
   }

   public void setId3v24UnicodeTextEncoding(byte var1) {
      if (var1 == 1 || var1 == 2 || var1 == 3) {
         this.id3v24UnicodeTextEncoding = var1;
      }
   }

   public void setId3v2PaddingCopyTag(boolean var1) {
      this.id3v2PaddingCopyTag = var1;
   }

   public void setId3v2PaddingWillShorten(boolean var1) {
      this.id3v2PaddingWillShorten = var1;
   }

   public void setId3v2Save(boolean var1) {
      this.id3v2Save = var1;
   }

   public void setInstanceKey(String var1) {
      defaultOptions = var1;
   }

   public void setLanguage(String var1) {
      if (Languages.getInstanceOf().getIdToValueMap().containsKey(var1)) {
         this.language = var1;
      }
   }

   public void setLyrics3KeepEmptyFieldIfRead(boolean var1) {
      this.lyrics3KeepEmptyFieldIfRead = var1;
   }

   public void setLyrics3Save(boolean var1) {
      this.lyrics3Save = var1;
   }

   public void setLyrics3SaveEmptyField(boolean var1) {
      this.lyrics3SaveEmptyField = var1;
   }

   public void setLyrics3SaveField(String var1, boolean var2) {
      this.lyrics3SaveFieldMap.put(var1, var2);
   }

   public void setNumberMP3SyncFrame(int var1) {
      this.numberMP3SyncFrame = var1;
   }

   public void setOriginalSavedAfterAdjustingID3v2Padding(boolean var1) {
      this.originalSavedAfterAdjustingID3v2Padding = var1;
   }

   public void setPadNumberTotalLength(PadNumberOption var1) {
      this.padNumberTotalLength = var1;
   }

   public void setPadNumbers(boolean var1) {
      this.padNumbers = var1;
   }

   public void setPlayerCompatability(int var1) {
      this.playerCompatability = var1;
   }

   public void setRemoveTrailingTerminatorOnWrite(boolean var1) {
      this.removeTrailingTerminatorOnWrite = var1;
   }

   public void setResetTextEncodingForExistingFrames(boolean var1) {
      this.resetTextEncodingForExistingFrames = var1;
   }

   public void setTimeStampFormat(byte var1) {
      if (var1 == 1 || var1 == 2) {
         this.timeStampFormat = var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void setToDefault() {
      this.keywordMap = new HashMap<>();
      this.filenameTagSave = false;
      this.id3v1Save = true;
      this.id3v1SaveAlbum = true;
      this.id3v1SaveArtist = true;
      this.id3v1SaveComment = true;
      this.id3v1SaveGenre = true;
      this.id3v1SaveTitle = true;
      this.id3v1SaveTrack = true;
      this.id3v1SaveYear = true;
      this.id3v2PaddingCopyTag = true;
      this.id3v2PaddingWillShorten = false;
      this.id3v2Save = true;
      this.language = "eng";
      this.lyrics3KeepEmptyFieldIfRead = false;
      this.lyrics3Save = true;
      this.lyrics3SaveEmptyField = false;
      this.lyrics3SaveFieldMap = new HashMap<>();
      this.numberMP3SyncFrame = 3;
      this.parenthesisMap = new HashMap<>();
      this.replaceWordMap = new HashMap<>();
      this.timeStampFormat = 2;
      this.unsyncTags = false;
      this.removeTrailingTerminatorOnWrite = true;
      this.id3v23DefaultTextEncoding = 0;
      this.id3v24DefaultTextEncoding = 0;
      this.id3v24UnicodeTextEncoding = 1;
      this.resetTextEncodingForExistingFrames = false;
      this.truncateTextWithoutErrors = false;
      this.padNumbers = false;
      this.isAPICDescriptionITunesCompatible = false;
      this.isAndroid = false;
      this.isEncodeUTF16BomAsLittleEndian = true;
      this.writeChunkSize = 5000000L;
      this.isWriteMp4GenresAsText = false;
      this.padNumberTotalLength = PadNumberOption.PAD_ONE_ZERO;
      this.id3v2Version = ID3V2Version.ID3_V23;

      for (String var1 : Lyrics3v2Fields.getInstanceOf().getIdToValueMap().keySet()) {
         this.lyrics3SaveFieldMap.put(var1, true);
      }

      label28: {
         TagException var10000;
         label27: {
            Iterator var5;
            try {
               this.addKeyword(FrameBodyCOMM.class, "ultimix");
               this.addKeyword(FrameBodyCOMM.class, "dance");
               this.addKeyword(FrameBodyCOMM.class, "mix");
               this.addKeyword(FrameBodyCOMM.class, "remix");
               this.addKeyword(FrameBodyCOMM.class, "rmx");
               this.addKeyword(FrameBodyCOMM.class, "live");
               this.addKeyword(FrameBodyCOMM.class, "cover");
               this.addKeyword(FrameBodyCOMM.class, "soundtrack");
               this.addKeyword(FrameBodyCOMM.class, "version");
               this.addKeyword(FrameBodyCOMM.class, "acoustic");
               this.addKeyword(FrameBodyCOMM.class, "original");
               this.addKeyword(FrameBodyCOMM.class, "cd");
               this.addKeyword(FrameBodyCOMM.class, "extended");
               this.addKeyword(FrameBodyCOMM.class, "vocal");
               this.addKeyword(FrameBodyCOMM.class, "unplugged");
               this.addKeyword(FrameBodyCOMM.class, "acapella");
               this.addKeyword(FrameBodyCOMM.class, "edit");
               this.addKeyword(FrameBodyCOMM.class, "radio");
               this.addKeyword(FrameBodyCOMM.class, "original");
               this.addKeyword(FrameBodyCOMM.class, "album");
               this.addKeyword(FrameBodyCOMM.class, "studio");
               this.addKeyword(FrameBodyCOMM.class, "instrumental");
               this.addKeyword(FrameBodyCOMM.class, "unedited");
               this.addKeyword(FrameBodyCOMM.class, "karoke");
               this.addKeyword(FrameBodyCOMM.class, "quality");
               this.addKeyword(FrameBodyCOMM.class, "uncensored");
               this.addKeyword(FrameBodyCOMM.class, "clean");
               this.addKeyword(FrameBodyCOMM.class, "dirty");
               this.addKeyword(FrameBodyTIPL.class, "f.");
               this.addKeyword(FrameBodyTIPL.class, "feat");
               this.addKeyword(FrameBodyTIPL.class, "feat.");
               this.addKeyword(FrameBodyTIPL.class, "featuring");
               this.addKeyword(FrameBodyTIPL.class, "ftng");
               this.addKeyword(FrameBodyTIPL.class, "ftng.");
               this.addKeyword(FrameBodyTIPL.class, "ft.");
               this.addKeyword(FrameBodyTIPL.class, "ft");
               var5 = GenreTypes.getInstanceOf().getValueToIdMap().keySet().iterator();
            } catch (TagException var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label27;
            }

            while (true) {
               try {
                  if (!var5.hasNext()) {
                     break label28;
                  }

                  this.addKeyword(FrameBodyCOMM.class, (String)var5.next());
               } catch (TagException var3) {
                  var10000 = var3;
                  boolean var7 = false;
                  break;
               }
            }
         }

         TagException var6 = var10000;
         throw new RuntimeException(var6);
      }

      this.addReplaceWord("v.", "vs.");
      this.addReplaceWord("vs.", "vs.");
      this.addReplaceWord("versus", "vs.");
      this.addReplaceWord("f.", "feat.");
      this.addReplaceWord("feat", "feat.");
      this.addReplaceWord("featuring", "feat.");
      this.addReplaceWord("ftng.", "feat.");
      this.addReplaceWord("ftng", "feat.");
      this.addReplaceWord("ft.", "feat.");
      this.addReplaceWord("ft", "feat.");
      this.getKeywordListIterator(FrameBodyTIPL.class);
      this.addParenthesis("(", ")");
      this.addParenthesis("[", "]");
      this.addParenthesis("{", "}");
      this.addParenthesis("<", ">");
   }

   public void setTruncateTextWithoutErrors(boolean var1) {
      this.truncateTextWithoutErrors = var1;
   }

   public void setUnsyncTags(boolean var1) {
      this.unsyncTags = var1;
   }

   public void setWriteChunkSize(long var1) {
      this.writeChunkSize = var1;
   }

   public void setWriteMp3GenresAsText(boolean var1) {
      this.isWriteMp3GenresAsText = var1;
   }

   public void setWriteMp4GenresAsText(boolean var1) {
      this.isWriteMp4GenresAsText = var1;
   }
}
