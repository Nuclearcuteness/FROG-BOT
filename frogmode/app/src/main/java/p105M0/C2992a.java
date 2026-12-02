package p105M0;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p408v0.C11428g;

/* renamed from: M0.a */
/* loaded from: classes3.dex */
public final class C2992a {

    /* renamed from: a */
    public final C11428g f10819a;

    /* renamed from: b */
    public final int f10820b;

    public C2992a(C11428g c11428g, int i8) {
        this.f10819a = c11428g;
        this.f10820b = i8;
    }

    /* renamed from: a */
    public final int m5280a() {
        return this.f10820b;
    }

    /* renamed from: b */
    public final C11428g m5281b() {
        return this.f10819a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2992a)) {
            return false;
        }
        C2992a c2992a = (C2992a) obj;
        return AbstractC5444k.m9023c(this.f10819a, c2992a.f10819a) && this.f10820b == c2992a.f10820b;
    }

    public final int hashCode() {
        return (this.f10819a.hashCode() * 31) + this.f10820b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.f10819a);
        sb.append(", configFlags=");
        return AbstractC5147m.m8446q(sb, this.f10820b, ')');
    }
}
