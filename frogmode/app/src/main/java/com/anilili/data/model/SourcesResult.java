package com.anilili.data.model;

import java.util.ArrayList;
import java.util.List;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* loaded from: classes3.dex */
public final class SourcesResult {
    public static final int $stable = 8;
    private final String download;
    private final SkipTimes skip;
    private final List<StreamItem> streams;
    private final long subtitleOffsetMs;
    private final List<SubtitleItem> subtitles;

    public SourcesResult(List<StreamItem> list, List<SubtitleItem> list2, SkipTimes skipTimes, String str, long j8) {
        AbstractC5444k.m9028h(list, "streams");
        AbstractC5444k.m9028h(list2, "subtitles");
        this.streams = list;
        this.subtitles = list2;
        this.skip = skipTimes;
        this.download = str;
        this.subtitleOffsetMs = j8;
    }

    public static /* synthetic */ SourcesResult copy$default(SourcesResult sourcesResult, List list, List list2, SkipTimes skipTimes, String str, long j8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = sourcesResult.streams;
        }
        if ((i8 & 2) != 0) {
            list2 = sourcesResult.subtitles;
        }
        if ((i8 & 4) != 0) {
            skipTimes = sourcesResult.skip;
        }
        if ((i8 & 8) != 0) {
            str = sourcesResult.download;
        }
        if ((i8 & 16) != 0) {
            j8 = sourcesResult.subtitleOffsetMs;
        }
        long j9 = j8;
        return sourcesResult.copy(list, list2, skipTimes, str, j9);
    }

    public final List<StreamItem> component1() {
        return this.streams;
    }

    public final List<SubtitleItem> component2() {
        return this.subtitles;
    }

    public final SkipTimes component3() {
        return this.skip;
    }

    public final String component4() {
        return this.download;
    }

    public final long component5() {
        return this.subtitleOffsetMs;
    }

    public final SourcesResult copy(List<StreamItem> list, List<SubtitleItem> list2, SkipTimes skipTimes, String str, long j8) {
        AbstractC5444k.m9028h(list, "streams");
        AbstractC5444k.m9028h(list2, "subtitles");
        return new SourcesResult(list, list2, skipTimes, str, j8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SourcesResult)) {
            return false;
        }
        SourcesResult sourcesResult = (SourcesResult) obj;
        return AbstractC5444k.m9023c(this.streams, sourcesResult.streams) && AbstractC5444k.m9023c(this.subtitles, sourcesResult.subtitles) && AbstractC5444k.m9023c(this.skip, sourcesResult.skip) && AbstractC5444k.m9023c(this.download, sourcesResult.download) && this.subtitleOffsetMs == sourcesResult.subtitleOffsetMs;
    }

    public final String getDownload() {
        return this.download;
    }

    public final List<StreamItem> getEmbedStreams() {
        List<StreamItem> list = this.streams;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((StreamItem) obj).isEmbed()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<StreamItem> getHlsStreams() {
        List<StreamItem> list = this.streams;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((StreamItem) obj).isHls()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final SkipTimes getSkip() {
        return this.skip;
    }

    public final List<StreamItem> getStreams() {
        return this.streams;
    }

    public final long getSubtitleOffsetMs() {
        return this.subtitleOffsetMs;
    }

    public final List<SubtitleItem> getSubtitles() {
        return this.subtitles;
    }

    public int hashCode() {
        int m16462p = AbstractC10303E.m16462p(this.streams.hashCode() * 31, 31, this.subtitles);
        SkipTimes skipTimes = this.skip;
        int hashCode = (m16462p + (skipTimes == null ? 0 : skipTimes.hashCode())) * 31;
        String str = this.download;
        int hashCode2 = str != null ? str.hashCode() : 0;
        long j8 = this.subtitleOffsetMs;
        return ((hashCode + hashCode2) * 31) + ((int) (j8 ^ (j8 >>> 32)));
    }

    public String toString() {
        List<StreamItem> list = this.streams;
        List<SubtitleItem> list2 = this.subtitles;
        SkipTimes skipTimes = this.skip;
        String str = this.download;
        long j8 = this.subtitleOffsetMs;
        StringBuilder sb = new StringBuilder("SourcesResult(streams=");
        sb.append(list);
        sb.append(", subtitles=");
        sb.append(list2);
        sb.append(", skip=");
        sb.append(skipTimes);
        sb.append(", download=");
        sb.append(str);
        sb.append(", subtitleOffsetMs=");
        return AbstractC4069E1.m7230p(j8, ")", sb);
    }

    public /* synthetic */ SourcesResult(List list, List list2, SkipTimes skipTimes, String str, long j8, int i8, AbstractC5439f abstractC5439f) {
        this(list, list2, skipTimes, str, (i8 & 16) != 0 ? 0L : j8);
    }
}
