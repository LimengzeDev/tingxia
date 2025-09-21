package org.jaudiotagger.logging;

import java.text.MessageFormat;

public enum ErrorMessage {
   ADDITIONAL_MOOV_ATOM_AT_END_OF_MP4,
   ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD,
   ARTWORK_CANNOT_BE_RETRIEVED_WITH_THIS_METHOD,
   ASF_FILE_HEADER_MISSING,
   ASF_FILE_HEADER_SIZE_DOES_NOT_MATCH_FILE_SIZE,
   ASF_HEADER_MISSING,
   ATOM_LENGTH_LARGER_THAN_DATA,
   DO_NOT_KNOW_HOW_TO_CREATE_THIS_ATOM_TYPE,
   FLAC_CONTAINS_ID3TAG,
   FLAC_NO_BLOCKTYPE,
   FLAC_NO_FLAC_HEADER_FOUND,
   GENERAL_DELETE_FAILED,
   GENERAL_DELETE_FAILED_BECAUSE_FILE_IS_TOO_SMALL,
   GENERAL_DELETE_FAILED_FILE_LOCKED,
   GENERAL_INVALID_NULL_ARGUMENT,
   GENERAL_READ,
   GENERAL_READ_FAILED_DO_NOT_HAVE_PERMISSION_TO_READ_FILE,
   GENERAL_READ_FAILED_FILE_TOO_SMALL,
   GENERAL_READ_FAILED_UNABLE_TO_CLOSE_RANDOM_ACCESS_FILE,
   GENERAL_UNIDENITIFED_IMAGE_FORMAT,
   GENERAL_WRITE_FAILED,
   GENERAL_WRITE_FAILED_BECAUSE,
   GENERAL_WRITE_FAILED_BECAUSE_FILE_IS_TOO_SMALL,
   GENERAL_WRITE_FAILED_BECAUSE_FILE_NOT_FOUND,
   GENERAL_WRITE_FAILED_FILE_LOCKED,
   GENERAL_WRITE_FAILED_NEW_FILE_DOESNT_EXIST,
   GENERAL_WRITE_FAILED_TO_CREATE_TEMPORARY_FILE_IN_FOLDER,
   GENERAL_WRITE_FAILED_TO_DELETE_ORIGINAL_FILE,
   GENERAL_WRITE_FAILED_TO_DELETE_TEMPORARY_FILE,
   GENERAL_WRITE_FAILED_TO_MODIFY_TEMPORARY_FILE_IN_FOLDER,
   GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING,
   GENERAL_WRITE_FAILED_TO_RENAME_ORIGINAL_BACKUP_TO_ORIGINAL,
   GENERAL_WRITE_FAILED_TO_RENAME_ORIGINAL_FILE_TO_BACKUP,
   GENERAL_WRITE_FAILED_TO_RENAME_TO_ORIGINAL_FILE,
   GENERAL_WRITE_PROBLEM_CLOSING_FILE_HANDLE,
   GENERAL_WRITE_WARNING_UNABLE_TO_DELETE_BACKUP_FILE,
   GENERIC_NOT_SUPPORTED,
   ID3_EXTENDED_HEADER_SIZE_INVALID,
   ID3_EXTENDED_HEADER_SIZE_TOO_SMALL,
   ID3_INVALID_OR_UNKNOWN_FLAG_SET,
   ID3_TAG_COMPRESSED,
   ID3_TAG_CRC,
   ID3_TAG_CRC_FLAG_SET_INCORRECTLY,
   ID3_TAG_CRC_SIZE,
   ID3_TAG_EXPERIMENTAL,
   ID3_TAG_EXTENDED,
   ID3_TAG_FOOTER,
   ID3_TAG_PADDING_SIZE,
   ID3_TAG_UNSYNCHRONIZED,
   ID3_UNABLE_TO_DECOMPRESS_FRAME,
   ID_TAG_SIZE,
   INVALID_FIELD_FOR_ID3V1TAG,
   MP3_FRAME_IS_COMPRESSED,
   MP3_FRAME_IS_DATA_LENGTH_INDICATOR,
   MP3_FRAME_IS_ENCRYPTED,
   MP3_FRAME_IS_GROUPED,
   MP3_FRAME_IS_UNSYNCHRONISED,
   MP3_ID3TAG_LENGTH_INCORRECT,
   MP3_PICTURE_TYPE_INVALID,
   MP3_RECALCULATED_POSSIBLE_START_OF_MP3_AUDIO,
   MP3_RECALCULATED_START_OF_MP3_AUDIO,
   MP3_REFERENCE_KEY_INVALID,
   MP3_START_OF_AUDIO_CONFIRMED,
   MP3_UNABLE_TO_ADJUST_PADDING,
   MP3_UNABLE_TO_ENCODE_URL,
   MP3_URL_SAVED_ENCODED,
   MP4_CANNOT_FIND_AUDIO,
   MP4_CHANGES_TO_FILE_FAILED,
   MP4_CHANGES_TO_FILE_FAILED_CANNOT_FIND_AUDIO,
   MP4_CHANGES_TO_FILE_FAILED_DATA_CORRUPT,
   MP4_CHANGES_TO_FILE_FAILED_INCORRECT_OFFSETS,
   MP4_CHANGES_TO_FILE_FAILED_NO_DATA,
   MP4_CHANGES_TO_FILE_FAILED_NO_TAG_DATA,
   MP4_FILE_CONTAINS_MULTIPLE_DATA_ATOMS,
   MP4_FILE_HAS_NO_METADATA,
   MP4_FILE_IS_VIDEO,
   MP4_FILE_META_ATOM_CHILD_DATA_NOT_NULL,
   MP4_FILE_NOT_AUDIO,
   MP4_FILE_NOT_CONTAINER,
   MP4_GENRE_OUT_OF_RANGE,
   MP4_IMAGE_FORMAT_IS_NOT_TO_EXPECTED_TYPE,
   MP4_NO_GENREID_FOR_GENRE,
   MP4_REVERSE_DNS_FIELD_HAS_NO_DATA,
   MP4_UNABLE_READ_REVERSE_DNS_FIELD,
   MP4_UNABLE_TO_FIND_NEXT_ATOM_BECAUSE_IDENTIFIER_IS_INVALID,
   MP4_UNABLE_TO_FIND_NEXT_ATOM_BECAUSE_LENGTH_IS_INVALID,
   MP4_UNABLE_TO_PRIME_FILE_FOR_WRITE_SAFETLY,
   NOT_STANDARD_MP$_GENRE,
   NO_AUDIO_HEADER_FOUND,
   NO_DELETER_FOR_THIS_FORMAT,
   NO_PERMISSIONS_TO_WRITE_TO_FILE,
   NO_READER_FOR_THIS_FORMAT,
   NO_WRITER_FOR_THIS_FORMAT,
   NULL_PADDING_FOUND_AT_END_OF_MP4,
   OGG_CONTAINS_ID3TAG,
   OGG_HEADER_CANNOT_BE_FOUND,
   OGG_VORBIS_NO_FRAMING_BIT,
   OGG_VORBIS_NO_SETUP_BLOCK,
   OGG_VORBIS_NO_VORBIS_HEADER_FOUND,
   UNABLE_TO_FIND_FILE,
   VORBIS_COMMENT_LENGTH_LARGE_THAN_HEADER,
   VORBIS_COMMENT_LENGTH_TOO_LARGE,
   WMA_INVALID_FIELD_NAME,
   WMA_INVALID_GUID_USE,
   WMA_INVALID_LANGUAGE_USE,
   WMA_INVALID_STREAM_REFERNCE,
   WMA_LENGTH_OF_DATA_IS_TOO_LARGE,
   WMA_LENGTH_OF_LANGUAGE_IS_TOO_LARGE,
   WMA_LENGTH_OF_STRING_IS_TOO_LARGE,
   WMA_ONLY_STRING_IN_CD;

   private static final ErrorMessage[] $VALUES;
   String msg;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ErrorMessage var109 = new ErrorMessage("File {0} being read");
      GENERAL_READ = var109;
      ErrorMessage var23 = new ErrorMessage("This file does not appear to be an Mp4  file");
      MP4_FILE_NOT_CONTAINER = var23;
      ErrorMessage var71 = new ErrorMessage("This file does not appear to be an Mp4 Audio file, could be corrupted or video ");
      MP4_FILE_NOT_AUDIO = var71;
      ErrorMessage var24 = new ErrorMessage("This file appears to be an Mp4 Video file, video files are not supported ");
      MP4_FILE_IS_VIDEO = var24;
      ErrorMessage var47 = new ErrorMessage("Unable to safetly check consistency in Mp4 file so cancelling save");
      MP4_UNABLE_TO_PRIME_FILE_FOR_WRITE_SAFETLY = var47;
      ErrorMessage var63 = new ErrorMessage("File contains multiple data atoms");
      MP4_FILE_CONTAINS_MULTIPLE_DATA_ATOMS = var63;
      ErrorMessage var9 = new ErrorMessage("Unable to make changes to Mp4 file");
      MP4_CHANGES_TO_FILE_FAILED = var9;
      ErrorMessage var8 = new ErrorMessage("Unable to make changes to Mp4 file, no data was written");
      MP4_CHANGES_TO_FILE_FAILED_NO_DATA = var8;
      ErrorMessage var44 = new ErrorMessage("Unable to make changes to Mp4 file, invalid data length has been written");
      MP4_CHANGES_TO_FILE_FAILED_DATA_CORRUPT = var44;
      ErrorMessage var75 = new ErrorMessage("Unable to make changes to Mp4 file, no tag data has been written");
      MP4_CHANGES_TO_FILE_FAILED_NO_TAG_DATA = var75;
      ErrorMessage var0 = new ErrorMessage("Unable to make changes to Mp4 file, incorrect offsets written difference was {0}");
      MP4_CHANGES_TO_FILE_FAILED_INCORRECT_OFFSETS = var0;
      ErrorMessage var76 = new ErrorMessage("Unable to make changes to Mp4 file, unable to determine start of audio");
      MP4_CHANGES_TO_FILE_FAILED_CANNOT_FIND_AUDIO = var76;
      ErrorMessage var17 = new ErrorMessage("Flac Header not found, not a flac file");
      FLAC_NO_FLAC_HEADER_FOUND = var17;
      ErrorMessage var72 = new ErrorMessage("Cannot find vorbis setup parentHeader");
      OGG_VORBIS_NO_VORBIS_HEADER_FOUND = var72;
      ErrorMessage var14 = new ErrorMessage("Reverse dns field:{0} has no data");
      MP4_REVERSE_DNS_FIELD_HAS_NO_DATA = var14;
      ErrorMessage var21 = new ErrorMessage("Unable to create reverse dns field because of exception:{0} adding as binary data instead");
      MP4_UNABLE_READ_REVERSE_DNS_FIELD = var21;
      ErrorMessage var80 = new ErrorMessage("The OGG Stream is not valid, Vorbis tag valid framing bit is wrong {0} ");
      OGG_VORBIS_NO_FRAMING_BIT = var80;
      ErrorMessage var37 = new ErrorMessage("Cannot make changes to file {0}");
      GENERAL_WRITE_FAILED = var37;
      ErrorMessage var85 = new ErrorMessage("Cannot make changes to file {0} because it is being used by another application");
      GENERAL_WRITE_FAILED_FILE_LOCKED = var85;
      ErrorMessage var54 = new ErrorMessage("Cannot make changes to file {0} because too small to be an audio file");
      GENERAL_WRITE_FAILED_BECAUSE_FILE_IS_TOO_SMALL = var54;
      ErrorMessage var94 = new ErrorMessage(
         "Cannot make changes to file {0} because unable to delete the original file ready for updating from temporary file {1}"
      );
      GENERAL_WRITE_FAILED_TO_DELETE_ORIGINAL_FILE = var94;
      ErrorMessage var18 = new ErrorMessage("Cannot make changes to file {0} because unable to rename from temporary file {1}");
      GENERAL_WRITE_FAILED_TO_RENAME_TO_ORIGINAL_FILE = var18;
      ErrorMessage var49 = new ErrorMessage("Cannot make changes to file {0} because unable to rename the original file to {1}");
      GENERAL_WRITE_FAILED_TO_RENAME_ORIGINAL_FILE_TO_BACKUP = var49;
      ErrorMessage var91 = new ErrorMessage("Unable to rename backup {0} back to file {1}");
      GENERAL_WRITE_FAILED_TO_RENAME_ORIGINAL_BACKUP_TO_ORIGINAL = var91;
      ErrorMessage var10 = new ErrorMessage("New file {0} does not appear to exist");
      GENERAL_WRITE_FAILED_NEW_FILE_DOESNT_EXIST = var10;
      ErrorMessage var59 = new ErrorMessage("Cannot make changes to file {0} because {1}");
      GENERAL_WRITE_FAILED_BECAUSE = var59;
      ErrorMessage var51 = new ErrorMessage("Cannot make changes to file {0} because the file cannot be found");
      GENERAL_WRITE_FAILED_BECAUSE_FILE_NOT_FOUND = var51;
      ErrorMessage var35 = new ErrorMessage("Unable to delete the backup file {0}");
      GENERAL_WRITE_WARNING_UNABLE_TO_DELETE_BACKUP_FILE = var35;
      ErrorMessage var12 = new ErrorMessage("Problem closing file handles for file {0} because {1}");
      GENERAL_WRITE_PROBLEM_CLOSING_FILE_HANDLE = var12;
      ErrorMessage var29 = new ErrorMessage("Cannot delete file {0}");
      GENERAL_DELETE_FAILED = var29;
      ErrorMessage var68 = new ErrorMessage("Cannot delete file {0} because it is being used by another application");
      GENERAL_DELETE_FAILED_FILE_LOCKED = var68;
      ErrorMessage var105 = new ErrorMessage("Cannot write to file {0} because too small to be an audio file");
      GENERAL_DELETE_FAILED_BECAUSE_FILE_IS_TOO_SMALL = var105;
      ErrorMessage var55 = new ErrorMessage(" {0}:Checking further because the ID3 Tag ends at {1} but the mp3 audio doesnt start until {2}");
      MP3_ID3TAG_LENGTH_INCORRECT = var55;
      ErrorMessage var99 = new ErrorMessage("{0}: Recalculated possible start of the audio to be at {1}");
      MP3_RECALCULATED_POSSIBLE_START_OF_MP3_AUDIO = var99;
      ErrorMessage var92 = new ErrorMessage("{0}: Recalculated the start of the audio to be at {1}");
      MP3_RECALCULATED_START_OF_MP3_AUDIO = var92;
      ErrorMessage var89 = new ErrorMessage("{0}: Confirmed audio starts at {1} whether searching from start or from end of ID3 tag");
      MP3_START_OF_AUDIO_CONFIRMED = var89;
      ErrorMessage var82 = new ErrorMessage("Url:{0} saved in encoded form as {1}");
      MP3_URL_SAVED_ENCODED = var82;
      ErrorMessage var79 = new ErrorMessage("Unable to save url:{0} because cannot encode all characters setting to blank instead");
      MP3_UNABLE_TO_ENCODE_URL = var79;
      ErrorMessage var52 = new ErrorMessage("Unable to find next atom because identifier is invalid {0}");
      MP4_UNABLE_TO_FIND_NEXT_ATOM_BECAUSE_IDENTIFIER_IS_INVALID = var52;
      ErrorMessage var64 = new ErrorMessage("Unable to find next atom {0} because length is invalid {1}");
      MP4_UNABLE_TO_FIND_NEXT_ATOM_BECAUSE_LENGTH_IS_INVALID = var64;
      ErrorMessage var100 = new ErrorMessage("Argument cannot be null");
      GENERAL_INVALID_NULL_ARGUMENT = var100;
      ErrorMessage var25 = new ErrorMessage("No genre id could be found for this genre atom with data length {0}");
      MP4_NO_GENREID_FOR_GENRE = var25;
      ErrorMessage var27 = new ErrorMessage("Genre Id {0} does not map to a valid genre");
      MP4_GENRE_OUT_OF_RANGE = var27;
      ErrorMessage var6 = new ErrorMessage("Picture Type is set to invalid value:{0}");
      MP3_PICTURE_TYPE_INVALID = var6;
      ErrorMessage var32 = new ErrorMessage("{0}:No key could be found with the value of:{1}");
      MP3_REFERENCE_KEY_INVALID = var32;
      ErrorMessage var101 = new ErrorMessage("Problem adjusting padding in large file, expecting to write:{0} only wrote:{1}");
      MP3_UNABLE_TO_ADJUST_PADDING = var101;
      ErrorMessage var40 = new ErrorMessage("Unable to delete the temporary file {0}");
      GENERAL_WRITE_FAILED_TO_DELETE_TEMPORARY_FILE = var40;
      ErrorMessage var1 = new ErrorMessage("Cannot modify {0} because do not have permissions to create files in the folder {1}");
      GENERAL_WRITE_FAILED_TO_CREATE_TEMPORARY_FILE_IN_FOLDER = var1;
      ErrorMessage var103 = new ErrorMessage("Cannot modify {0} because do not have permissions to modify files in the folder {1}");
      GENERAL_WRITE_FAILED_TO_MODIFY_TEMPORARY_FILE_IN_FOLDER = var103;
      ErrorMessage var11 = new ErrorMessage("Cannot modify {0} because do not have permissions to modify file");
      GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING = var11;
      ErrorMessage var33 = new ErrorMessage("Null Padding found at end of file starting at offset {0}");
      NULL_PADDING_FOUND_AT_END_OF_MP4 = var33;
      ErrorMessage var60 = new ErrorMessage("Could not find the Ogg Setup block");
      OGG_VORBIS_NO_SETUP_BLOCK = var60;
      ErrorMessage var48 = new ErrorMessage("OggS Header could not be found, not an ogg stream {0}");
      OGG_HEADER_CANNOT_BE_FOUND = var48;
      ErrorMessage var98 = new ErrorMessage("Unable to close random access file: {0}");
      GENERAL_READ_FAILED_UNABLE_TO_CLOSE_RANDOM_ACCESS_FILE = var98;
      ErrorMessage var5 = new ErrorMessage("Unable to read file because it is too small to be valid audio file: {0}");
      GENERAL_READ_FAILED_FILE_TOO_SMALL = var5;
      ErrorMessage var88 = new ErrorMessage("Unable to read file do not have permission to read: {0}");
      GENERAL_READ_FAILED_DO_NOT_HAVE_PERMISSION_TO_READ_FILE = var88;
      ErrorMessage var93 = new ErrorMessage("For file {0} the File header size is {1} but different to actual file size of {2}");
      ASF_FILE_HEADER_SIZE_DOES_NOT_MATCH_FILE_SIZE = var93;
      ErrorMessage var96 = new ErrorMessage("For file {0} the File Header missing. Invalid ASF/WMA file.");
      ASF_FILE_HEADER_MISSING = var96;
      ErrorMessage var58 = new ErrorMessage("For file {0} the Asf Header missing. Invalid ASF/WMA file.");
      ASF_HEADER_MISSING = var58;
      ErrorMessage var56 = new ErrorMessage("Cannot safetly identify the format of this image setting to default type of Png");
      GENERAL_UNIDENITIFED_IMAGE_FORMAT = var56;
      ErrorMessage var15 = new ErrorMessage("ImageFormat for cover art atom is not set to a known image format, instead set to {0}");
      MP4_IMAGE_FORMAT_IS_NOT_TO_EXPECTED_TYPE = var15;
      ErrorMessage var38 = new ErrorMessage("Filename {0}:{1} is compressed");
      MP3_FRAME_IS_COMPRESSED = var38;
      ErrorMessage var22 = new ErrorMessage("Filename {0}:{1} is encrypted");
      MP3_FRAME_IS_ENCRYPTED = var22;
      ErrorMessage var67 = new ErrorMessage("Filename {0}:{1} is grouped");
      MP3_FRAME_IS_GROUPED = var67;
      ErrorMessage var42 = new ErrorMessage("Filename {0}:{1} is unsynchronised");
      MP3_FRAME_IS_UNSYNCHRONISED = var42;
      ErrorMessage var26 = new ErrorMessage("Filename {0}:{1} has a data length indicator");
      MP3_FRAME_IS_DATA_LENGTH_INDICATOR = var26;
      ErrorMessage var20 = new ErrorMessage("This file does not currently contain any metadata");
      MP4_FILE_HAS_NO_METADATA = var20;
      ErrorMessage var50 = new ErrorMessage("Expect data in meta box to be null");
      MP4_FILE_META_ATOM_CHILD_DATA_NOT_NULL = var50;
      ErrorMessage var34 = new ErrorMessage("The field name {0} is not allowed for {1}");
      WMA_INVALID_FIELD_NAME = var34;
      ErrorMessage var106 = new ErrorMessage("The use of language {0} ist not allowed for {1} (only {2} allowed)");
      WMA_INVALID_LANGUAGE_USE = var106;
      ErrorMessage var45 = new ErrorMessage("The stream number {0} is invalid. Only {1} allowed for {2}.");
      WMA_INVALID_STREAM_REFERNCE = var45;
      ErrorMessage var69 = new ErrorMessage("The use of GUID ist not allowed for {0}");
      WMA_INVALID_GUID_USE = var69;
      ErrorMessage var30 = new ErrorMessage("Trying to create field with {0} bytes of data but the maximum data allowed in WMA files is {1} for {2}.");
      WMA_LENGTH_OF_DATA_IS_TOO_LARGE = var30;
      ErrorMessage var28 = new ErrorMessage("Trying to create language entry, but UTF-16LE representation is {0} and exceeds maximum allowed of 255.");
      WMA_LENGTH_OF_LANGUAGE_IS_TOO_LARGE = var28;
      ErrorMessage var19 = new ErrorMessage("Trying to create field but UTF-16LE representation is {0} and exceeds maximum allowed of 65535.");
      WMA_LENGTH_OF_STRING_IS_TOO_LARGE = var19;
      ErrorMessage var4 = new ErrorMessage("Only Strings are allowed in content description objects");
      WMA_ONLY_STRING_IN_CD = var4;
      ErrorMessage var57 = new ErrorMessage("{0} Invalid Extended Header Size of {0} assuming no extended header after all");
      ID3_EXTENDED_HEADER_SIZE_INVALID = var57;
      ErrorMessage var46 = new ErrorMessage("{0} Invalid Extended Header Size of {0} is too smal to be valid");
      ID3_EXTENDED_HEADER_SIZE_TOO_SMALL = var46;
      ErrorMessage var16 = new ErrorMessage("{0} Invalid or unknown bit flag 0x{1} set in ID3 tag header");
      ID3_INVALID_OR_UNKNOWN_FLAG_SET = var16;
      ErrorMessage var83 = new ErrorMessage("{0} the ID3 Tag is unsynchronized");
      ID3_TAG_UNSYNCHRONIZED = var83;
      ErrorMessage var41 = new ErrorMessage("{0} the ID3 Tag is experimental");
      ID3_TAG_EXPERIMENTAL = var41;
      ErrorMessage var107 = new ErrorMessage("{0} the ID3 Tag is has a footer");
      ID3_TAG_FOOTER = var107;
      ErrorMessage var102 = new ErrorMessage("{0} the ID3 Tag is extended");
      ID3_TAG_EXTENDED = var102;
      ErrorMessage var108 = new ErrorMessage("{0} the ID3 Tag has crc check");
      ID3_TAG_CRC = var108;
      ErrorMessage var31 = new ErrorMessage("{0} the ID3 Tag is compressed");
      ID3_TAG_COMPRESSED = var31;
      ErrorMessage var95 = new ErrorMessage("{0} According to Extended Header the ID3 Tag has crc32 of {1}");
      ID3_TAG_CRC_SIZE = var95;
      ErrorMessage var65 = new ErrorMessage("{0} According to Extended Header the ID3 Tag has padding size of {1}");
      ID3_TAG_PADDING_SIZE = var65;
      ErrorMessage var73 = new ErrorMessage("{0} Tag size is {1} according to header (does not include header size, add 10)");
      ID_TAG_SIZE = var73;
      ErrorMessage var86 = new ErrorMessage("{0} CRC Data flag not set correctly.");
      ID3_TAG_CRC_FLAG_SET_INCORRECTLY = var86;
      ErrorMessage var7 = new ErrorMessage("Unable to determine start of audio in file");
      MP4_CANNOT_FIND_AUDIO = var7;
      ErrorMessage var61 = new ErrorMessage("Comment field length is very large {0} , assuming comment is corrupt");
      VORBIS_COMMENT_LENGTH_TOO_LARGE = var61;
      ErrorMessage var78 = new ErrorMessage("Comment field length {0} is larger than total comment header {1} ");
      VORBIS_COMMENT_LENGTH_LARGE_THAN_HEADER = var78;
      ErrorMessage var74 = new ErrorMessage("Cover Art cannot be created using this method");
      ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD = var74;
      ErrorMessage var2 = new ErrorMessage("Cover Art cannot be retrieved using this method");
      ARTWORK_CANNOT_BE_RETRIEVED_WITH_THIS_METHOD = var2;
      ErrorMessage var81 = new ErrorMessage("Not implemented for this format");
      GENERIC_NOT_SUPPORTED = var81;
      ErrorMessage var66 = new ErrorMessage("Unable to decompress frame {0} in file {1} because {2}");
      ID3_UNABLE_TO_DECOMPRESS_FRAME = var66;
      ErrorMessage var62 = new ErrorMessage("No Writer associated with this extension:{0}");
      NO_WRITER_FOR_THIS_FORMAT = var62;
      ErrorMessage var13 = new ErrorMessage("No Reader associated with this extension:{0}");
      NO_READER_FOR_THIS_FORMAT = var13;
      ErrorMessage var43 = new ErrorMessage("No Deleter associated with this extension:{0}");
      NO_DELETER_FOR_THIS_FORMAT = var43;
      ErrorMessage var97 = new ErrorMessage("Unable to find:{0}");
      UNABLE_TO_FIND_FILE = var97;
      ErrorMessage var70 = new ErrorMessage("Unable to write to:{0}");
      NO_PERMISSIONS_TO_WRITE_TO_FILE = var70;
      ErrorMessage var3 = new ErrorMessage("DO not know how to create this atom type {0}");
      DO_NOT_KNOW_HOW_TO_CREATE_THIS_ATOM_TYPE = var3;
      ErrorMessage var36 = new ErrorMessage("Ogg File contains invalid ID3 Tag, skipping ID3 Tag of length:{0}");
      OGG_CONTAINS_ID3TAG = var36;
      ErrorMessage var90 = new ErrorMessage("Flac File contains invalid ID3 Tag, skipping ID3 Tag of length:{0}");
      FLAC_CONTAINS_ID3TAG = var90;
      ErrorMessage var87 = new ErrorMessage("Additional moov atom found at end of file starting at offset {0}");
      ADDITIONAL_MOOV_ATOM_AT_END_OF_MP4 = var87;
      ErrorMessage var39 = new ErrorMessage("The atom {0} states its data length to be {1} but there are only {2} bytes remaining in the file");
      ATOM_LENGTH_LARGER_THAN_DATA = var39;
      ErrorMessage var53 = new ErrorMessage("Invalid field {0} for ID3v1 tag");
      INVALID_FIELD_FOR_ID3V1TAG = var53;
      ErrorMessage var77 = new ErrorMessage("No audio header found within {0}");
      NO_AUDIO_HEADER_FOUND = var77;
      ErrorMessage var84 = new ErrorMessage("This is not a standard genre value, use custom genre field instead");
      NOT_STANDARD_MP$_GENRE = var84;
      ErrorMessage var104 = new ErrorMessage("Flac file has invalid block type {0}");
      FLAC_NO_BLOCKTYPE = var104;
      $VALUES = new ErrorMessage[]{
         var109,
         var23,
         var71,
         var24,
         var47,
         var63,
         var9,
         var8,
         var44,
         var75,
         var0,
         var76,
         var17,
         var72,
         var14,
         var21,
         var80,
         var37,
         var85,
         var54,
         var94,
         var18,
         var49,
         var91,
         var10,
         var59,
         var51,
         var35,
         var12,
         var29,
         var68,
         var105,
         var55,
         var99,
         var92,
         var89,
         var82,
         var79,
         var52,
         var64,
         var100,
         var25,
         var27,
         var6,
         var32,
         var101,
         var40,
         var1,
         var103,
         var11,
         var33,
         var60,
         var48,
         var98,
         var5,
         var88,
         var93,
         var96,
         var58,
         var56,
         var15,
         var38,
         var22,
         var67,
         var42,
         var26,
         var20,
         var50,
         var34,
         var106,
         var45,
         var69,
         var30,
         var28,
         var19,
         var4,
         var57,
         var46,
         var16,
         var83,
         var41,
         var107,
         var102,
         var108,
         var31,
         var95,
         var65,
         var73,
         var86,
         var7,
         var61,
         var78,
         var74,
         var2,
         var81,
         var66,
         var62,
         var13,
         var43,
         var97,
         var70,
         var3,
         var36,
         var90,
         var87,
         var39,
         var53,
         var77,
         var84,
         var104
      };
   }

   private ErrorMessage(String var3) {
      this.msg = var3;
   }

   public String getMsg() {
      return this.msg;
   }

   public String getMsg(Object... var1) {
      return MessageFormat.format(this.getMsg(), var1);
   }
}
