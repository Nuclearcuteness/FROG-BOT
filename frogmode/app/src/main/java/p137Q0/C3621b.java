package p137Q0;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Q0.b */
/* loaded from: classes3.dex */
public final class C3621b {

    /* renamed from: a */
    public final Object f13134a;

    /* renamed from: b */
    public final int f13135b;

    /* renamed from: c */
    public int f13136c;

    /* renamed from: d */
    public final String f13137d;

    public /* synthetic */ C3621b(Object obj, int i8, int i9, int i10) {
        this(obj, i8, (i10 & 4) != 0 ? Integer.MIN_VALUE : i9, "");
    }

    /* renamed from: a */
    public final C3623d m6737a(int i8) {
        int i9 = this.f13136c;
        if (i9 != Integer.MIN_VALUE) {
            i8 = i9;
        }
        if (i8 == Integer.MIN_VALUE) {
            throw new IllegalStateException("Item.end should be set first");
        }
        return new C3623d(this.f13134a, this.f13135b, i8, this.f13137d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3621b)) {
            return false;
        }
        C3621b c3621b = (C3621b) obj;
        return AbstractC5444k.m9023c(this.f13134a, c3621b.f13134a) && this.f13135b == c3621b.f13135b && this.f13136c == c3621b.f13136c && AbstractC5444k.m9023c(this.f13137d, c3621b.f13137d);
    }

    public final int hashCode() {
        Object obj = this.f13134a;
        return this.f13137d.hashCode() + ((((((obj == null ? 0 : obj.hashCode()) * 31) + this.f13135b) * 31) + this.f13136c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.f13134a);
        sb.append(", start=");
        sb.append(this.f13135b);
        sb.append(", end=");
        sb.append(this.f13136c);
        sb.append(", tag=");
        return AbstractC5147m.m8447r(sb, this.f13137d, ')');
    }

    public C3621b(Object obj, int i8, int i9, String str) {
        this.f13134a = obj;
        this.f13135b = i8;
        this.f13136c = i9;
        this.f13137d = str;
    }
}
