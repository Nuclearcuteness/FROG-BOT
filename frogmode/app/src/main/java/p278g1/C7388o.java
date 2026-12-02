package p278g1;

import p407v.AbstractC11375i;

/* renamed from: g1.o */
/* loaded from: classes3.dex */
public final class C7388o {

    /* renamed from: a */
    public final boolean f30275a;

    /* renamed from: b */
    public final boolean f30276b;

    /* renamed from: c */
    public final int f30277c;

    /* renamed from: d */
    public final boolean f30278d;

    /* renamed from: e */
    public final boolean f30279e;

    public C7388o(boolean z8, boolean z9, boolean z10, boolean z11) {
        this.f30275a = z8;
        this.f30276b = z9;
        this.f30277c = 1;
        this.f30278d = z10;
        this.f30279e = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7388o)) {
            return false;
        }
        C7388o c7388o = (C7388o) obj;
        return this.f30275a == c7388o.f30275a && this.f30276b == c7388o.f30276b && this.f30277c == c7388o.f30277c && this.f30278d == c7388o.f30278d && this.f30279e == c7388o.f30279e;
    }

    public final int hashCode() {
        return ((((AbstractC11375i.m18602c(this.f30277c) + ((((this.f30275a ? 1231 : 1237) * 31) + (this.f30276b ? 1231 : 1237)) * 31)) * 31) + (this.f30278d ? 1231 : 1237)) * 31) + (this.f30279e ? 1231 : 1237);
    }

    public /* synthetic */ C7388o(int i8, boolean z8) {
        this((i8 & 1) != 0 ? true : z8, (i8 & 2) != 0, false, false);
    }

    public C7388o(int i8) {
        this(true, true, (i8 & 4) != 0, true);
    }
}
