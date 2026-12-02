package p091K4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: K4.zc */
/* loaded from: classes3.dex */
public final class C2712zc {

    /* renamed from: a */
    public final int f9695a;

    /* renamed from: b */
    public final List f9696b;

    public C2712zc(int i8, List list) {
        this.f9695a = i8;
        this.f9696b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2712zc)) {
            return false;
        }
        C2712zc c2712zc = (C2712zc) obj;
        return this.f9695a == c2712zc.f9695a && AbstractC5444k.m9023c(this.f9696b, c2712zc.f9696b);
    }

    public final int hashCode() {
        return this.f9696b.hashCode() + (this.f9695a * 31);
    }

    public final String toString() {
        return "Episode(number=" + this.f9695a + ", links=" + this.f9696b + ")";
    }
}
