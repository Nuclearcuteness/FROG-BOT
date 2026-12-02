package p121O0;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6429a;
import p241b7.InterfaceC6430b;

/* renamed from: O0.g */
/* loaded from: classes.dex */
public final class C3219g {

    /* renamed from: d */
    public static final C3219g f11587d = new C3219g(0.0f, new C6429a(0.0f, 0.0f), 0);

    /* renamed from: a */
    public final float f11588a;

    /* renamed from: b */
    public final C6429a f11589b;

    /* renamed from: c */
    public final int f11590c;

    public C3219g(float f8, C6429a c6429a, int i8) {
        this.f11588a = f8;
        this.f11589b = c6429a;
        this.f11590c = i8;
        if (Float.isNaN(f8)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    /* renamed from: a */
    public final InterfaceC6430b m5607a() {
        return this.f11589b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3219g)) {
            return false;
        }
        C3219g c3219g = (C3219g) obj;
        return this.f11588a == c3219g.f11588a && AbstractC5444k.m9023c(this.f11589b, c3219g.f11589b) && this.f11590c == c3219g.f11590c;
    }

    public final int hashCode() {
        return ((this.f11589b.hashCode() + (Float.floatToIntBits(this.f11588a) * 31)) * 31) + this.f11590c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.f11588a);
        sb.append(", range=");
        sb.append(this.f11589b);
        sb.append(", steps=");
        return AbstractC5147m.m8446q(sb, this.f11590c, ')');
    }
}
