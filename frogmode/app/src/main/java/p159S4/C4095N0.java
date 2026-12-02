package p159S4;

import com.anilili.data.model.EpisodeItem;
import p008B.AbstractC0203L;
import p125O4.C3419n0;
import p195W6.AbstractC5444k;

/* renamed from: S4.N0 */
/* loaded from: classes.dex */
public final class C4095N0 {

    /* renamed from: a */
    public final EpisodeItem f15014a;

    /* renamed from: b */
    public final String f15015b;

    /* renamed from: c */
    public final C3419n0 f15016c;

    public C4095N0(EpisodeItem episodeItem, String str, C3419n0 c3419n0) {
        AbstractC5444k.m9028h(episodeItem, "episode");
        AbstractC5444k.m9028h(str, "downloadId");
        this.f15014a = episodeItem;
        this.f15015b = str;
        this.f15016c = c3419n0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4095N0)) {
            return false;
        }
        C4095N0 c4095n0 = (C4095N0) obj;
        return AbstractC5444k.m9023c(this.f15014a, c4095n0.f15014a) && AbstractC5444k.m9023c(this.f15015b, c4095n0.f15015b) && AbstractC5444k.m9023c(this.f15016c, c4095n0.f15016c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f15014a.hashCode() * 31, 31, this.f15015b);
        C3419n0 c3419n0 = this.f15016c;
        return m503d + (c3419n0 == null ? 0 : c3419n0.hashCode());
    }

    public final String toString() {
        return "EpisodeDownloadTarget(episode=" + this.f15014a + ", downloadId=" + this.f15015b + ", state=" + this.f15016c + ")";
    }
}
