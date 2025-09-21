package com.google.android.exoplayer2.mediacodec;

import java.util.List;

public interface MediaCodecSelector {
   MediaCodecSelector DEFAULT = MediaCodecSelector$$ExternalSyntheticLambda0.INSTANCE;

   List<MediaCodecInfo> getDecoderInfos(String var1, boolean var2, boolean var3) throws MediaCodecUtil.DecoderQueryException;
}
