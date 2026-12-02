package p389s4;

import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;

/* renamed from: s4.h */
/* loaded from: classes.dex */
public final class C10886h {

    /* renamed from: c */
    public static final C10886h f46292c;

    /* renamed from: a */
    public final AbstractC10102f f46293a;

    /* renamed from: b */
    public final AbstractC10102f f46294b;

    static {
        C10880b c10880b = C10880b.f46282j;
        f46292c = new C10886h(c10880b, c10880b);
    }

    public C10886h(AbstractC10102f abstractC10102f, AbstractC10102f abstractC10102f2) {
        this.f46293a = abstractC10102f;
        this.f46294b = abstractC10102f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10886h)) {
            return false;
        }
        C10886h c10886h = (C10886h) obj;
        return AbstractC5444k.m9023c(this.f46293a, c10886h.f46293a) && AbstractC5444k.m9023c(this.f46294b, c10886h.f46294b);
    }

    public final int hashCode() {
        return this.f46294b.hashCode() + (this.f46293a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f46293a + ", height=" + this.f46294b + ')';
    }
}
