package p039E4;

import java.util.ArrayList;
import p195W6.AbstractC5444k;

/* renamed from: E4.e */
/* loaded from: classes3.dex */
public final class C0831e {

    /* renamed from: a */
    public final int f2981a;

    /* renamed from: b */
    public final ArrayList f2982b;

    /* renamed from: c */
    public final C0830d0 f2983c;

    public C0831e(int i8, ArrayList arrayList, C0830d0 c0830d0) {
        this.f2981a = i8;
        this.f2982b = arrayList;
        this.f2983c = c0830d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0831e)) {
            return false;
        }
        C0831e c0831e = (C0831e) obj;
        return this.f2981a == c0831e.f2981a && this.f2982b.equals(c0831e.f2982b) && AbstractC5444k.m9023c(this.f2983c, c0831e.f2983c);
    }

    public final int hashCode() {
        int hashCode = (this.f2982b.hashCode() + (this.f2981a * 31)) * 31;
        C0830d0 c0830d0 = this.f2983c;
        return hashCode + (c0830d0 == null ? 0 : c0830d0.hashCode());
    }

    public final String toString() {
        return "Write(anilistId=" + this.f2981a + ", lists=" + this.f2982b + ", existing=" + this.f2983c + ")";
    }
}
