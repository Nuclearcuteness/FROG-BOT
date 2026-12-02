package p320k5;

import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import p125O4.AbstractC3265D2;
import p195W6.AbstractC5444k;

/* renamed from: k5.R6 */
/* loaded from: classes3.dex */
public final class C9153R6 {
    /* renamed from: a */
    public static C9162S6 m15286a(String str, String str2) {
        AbstractC5444k.m9028h(str, "url");
        return new C9162S6("photo", str, (String) null, AbstractC3265D2.m5781L(str2, "FrogMode", null, 12), 0L, (Long) null, (String) null, (String) null, 0L, (String) null, (String) null, 2036);
    }

    /* renamed from: b */
    public static C9162S6 m15287b(SubtitleItem subtitleItem) {
        AbstractC5444k.m9028h(subtitleItem, "sub");
        String url = subtitleItem.getUrl();
        String mimeType = subtitleItem.getMimeType();
        if (mimeType == null) {
            mimeType = "";
        }
        return new C9162S6("subtitle", url, mimeType, AbstractC3265D2.m5781L(subtitleItem.getReferer(), "FrogMode", subtitleItem.getHeaders(), 8), 0L, (Long) null, subtitleItem.getLanguage(), subtitleItem.getLabel(), 0L, (String) null, (String) null, 1840);
    }

    /* renamed from: c */
    public static C9162S6 m15288c(StreamItem streamItem) {
        AbstractC5444k.m9028h(streamItem, "stream");
        String url = streamItem.getUrl();
        String type = streamItem.getType();
        Map m5781L = AbstractC3265D2.m5781L(streamItem.getReferer(), "FrogMode", streamItem.getHeaders(), 8);
        long clipStartMs = streamItem.getClipStartMs();
        Long clipEndMs = streamItem.getClipEndMs();
        String audio = streamItem.getAudio();
        if (audio == null) {
            audio = "";
        }
        return new C9162S6("video", url, type, m5781L, clipStartMs, clipEndMs, audio, (String) null, 0L, (String) null, (String) null, 1920);
    }

    public final KSerializer serializer() {
        return C9145Q6.INSTANCE;
    }
}
