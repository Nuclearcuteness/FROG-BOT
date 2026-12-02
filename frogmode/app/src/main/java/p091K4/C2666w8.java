package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: K4.w8 */
/* loaded from: classes3.dex */
public final class C2666w8 {
    public static final C2652v8 Companion = new C2652v8();

    /* renamed from: a */
    public final int f9540a;

    /* renamed from: b */
    public final String f9541b;

    /* renamed from: c */
    public final Integer f9542c;

    public /* synthetic */ C2666w8(int i8, int i9, String str, Integer num) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, C2638u8.INSTANCE.getDescriptor());
            throw null;
        }
        this.f9540a = i9;
        if ((i8 & 2) == 0) {
            this.f9541b = "";
        } else {
            this.f9541b = str;
        }
        if ((i8 & 4) == 0) {
            this.f9542c = null;
        } else {
            this.f9542c = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2666w8)) {
            return false;
        }
        C2666w8 c2666w8 = (C2666w8) obj;
        return this.f9540a == c2666w8.f9540a && AbstractC5444k.m9023c(this.f9541b, c2666w8.f9541b) && AbstractC5444k.m9023c(this.f9542c, c2666w8.f9542c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f9540a * 31, 31, this.f9541b);
        Integer num = this.f9542c;
        return m503d + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "MalAnimeNode(id=" + this.f9540a + ", title=" + this.f9541b + ", numEpisodes=" + this.f9542c + ")";
    }
}
