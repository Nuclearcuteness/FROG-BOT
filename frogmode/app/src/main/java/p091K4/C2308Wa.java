package p091K4;

import com.anilili.data.model.SubtitleItem;
import p195W6.AbstractC5444k;

/* renamed from: K4.Wa */
/* loaded from: classes3.dex */
public final class C2308Wa {

    /* renamed from: a */
    public final SubtitleItem f8358a;

    /* renamed from: b */
    public final boolean f8359b;

    public C2308Wa(SubtitleItem subtitleItem, boolean z8) {
        this.f8358a = subtitleItem;
        this.f8359b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2308Wa)) {
            return false;
        }
        C2308Wa c2308Wa = (C2308Wa) obj;
        return AbstractC5444k.m9023c(this.f8358a, c2308Wa.f8358a) && this.f8359b == c2308Wa.f8359b;
    }

    public final int hashCode() {
        return (this.f8358a.hashCode() * 31) + (this.f8359b ? 1231 : 1237);
    }

    public final String toString() {
        return "FlixSubtitle(item=" + this.f8358a + ", isDefault=" + this.f8359b + ")";
    }
}
