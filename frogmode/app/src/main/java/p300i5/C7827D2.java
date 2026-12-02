package p300i5;

import com.anilili.data.model.StreamItem;
import java.util.ArrayList;
import p125O4.C3389h0;
import p195W6.AbstractC5444k;

/* renamed from: i5.D2 */
/* loaded from: classes3.dex */
public final class C7827D2 {

    /* renamed from: a */
    public final StreamItem f32076a;

    /* renamed from: b */
    public final ArrayList f32077b;

    /* renamed from: c */
    public final C3389h0 f32078c;

    public C7827D2(StreamItem streamItem, ArrayList arrayList, C3389h0 c3389h0) {
        AbstractC5444k.m9028h(c3389h0, "metadata");
        this.f32076a = streamItem;
        this.f32077b = arrayList;
        this.f32078c = c3389h0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7827D2)) {
            return false;
        }
        C7827D2 c7827d2 = (C7827D2) obj;
        return this.f32076a.equals(c7827d2.f32076a) && this.f32077b.equals(c7827d2.f32077b) && AbstractC5444k.m9023c(this.f32078c, c7827d2.f32078c);
    }

    public final int hashCode() {
        return this.f32078c.hashCode() + ((this.f32077b.hashCode() + (this.f32076a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlayableEpisode(stream=" + this.f32076a + ", subtitles=" + this.f32077b + ", metadata=" + this.f32078c + ")";
    }
}
