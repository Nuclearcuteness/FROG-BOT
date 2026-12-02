package p235b1;

import p395t2.AbstractC10980c;

/* renamed from: b1.p */
/* loaded from: classes.dex */
public final class C6314p {

    /* renamed from: c */
    public static final C6314p f25503c = new C6314p(2, false);

    /* renamed from: d */
    public static final C6314p f25504d = new C6314p(1, true);

    /* renamed from: a */
    public final int f25505a;

    /* renamed from: b */
    public final boolean f25506b;

    public C6314p(int i8, boolean z8) {
        this.f25505a = i8;
        this.f25506b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6314p)) {
            return false;
        }
        C6314p c6314p = (C6314p) obj;
        return this.f25505a == c6314p.f25505a && this.f25506b == c6314p.f25506b;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f25506b) + (this.f25505a * 31);
    }

    public final String toString() {
        return equals(f25503c) ? "TextMotion.Static" : equals(f25504d) ? "TextMotion.Animated" : "Invalid";
    }
}
