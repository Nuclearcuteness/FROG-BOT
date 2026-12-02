package p125O4;

import com.anilili.data.model.SubtitleItem;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: O4.H2 */
/* loaded from: classes3.dex */
public final class C3281H2 {

    /* renamed from: a */
    public final SubtitleItem f11822a;

    /* renamed from: b */
    public final SubtitleItem f11823b;

    public C3281H2(SubtitleItem subtitleItem, SubtitleItem subtitleItem2) {
        AbstractC5444k.m9028h(subtitleItem, "signs");
        AbstractC5444k.m9028h(subtitleItem2, "dialogue");
        this.f11822a = subtitleItem;
        this.f11823b = subtitleItem2;
    }

    /* renamed from: a */
    public final SubtitleItem m5854a() {
        return this.f11823b;
    }

    /* renamed from: b */
    public final String m5855b() {
        return AbstractC5147m.m8442m(this.f11823b.getLabel(), " + signs");
    }

    /* renamed from: c */
    public final SubtitleItem m5856c() {
        return this.f11822a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3281H2)) {
            return false;
        }
        C3281H2 c3281h2 = (C3281H2) obj;
        return AbstractC5444k.m9023c(this.f11822a, c3281h2.f11822a) && AbstractC5444k.m9023c(this.f11823b, c3281h2.f11823b);
    }

    public final int hashCode() {
        return this.f11823b.hashCode() + (this.f11822a.hashCode() * 31);
    }

    public final String toString() {
        return "SignsPairing(signs=" + this.f11822a + ", dialogue=" + this.f11823b + ")";
    }
}
