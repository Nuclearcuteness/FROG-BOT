package p137Q0;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Q0.d */
/* loaded from: classes.dex */
public final class C3623d {

    /* renamed from: a */
    public final Object f13143a;

    /* renamed from: b */
    public final int f13144b;

    /* renamed from: c */
    public final int f13145c;

    /* renamed from: d */
    public final String f13146d;

    public C3623d(Object obj, int i8, int i9, String str) {
        this.f13143a = obj;
        this.f13144b = i8;
        this.f13145c = i9;
        this.f13146d = str;
        if (i8 > i9) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3623d)) {
            return false;
        }
        C3623d c3623d = (C3623d) obj;
        return AbstractC5444k.m9023c(this.f13143a, c3623d.f13143a) && this.f13144b == c3623d.f13144b && this.f13145c == c3623d.f13145c && AbstractC5444k.m9023c(this.f13146d, c3623d.f13146d);
    }

    public final int hashCode() {
        Object obj = this.f13143a;
        return this.f13146d.hashCode() + ((((((obj == null ? 0 : obj.hashCode()) * 31) + this.f13144b) * 31) + this.f13145c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.f13143a);
        sb.append(", start=");
        sb.append(this.f13144b);
        sb.append(", end=");
        sb.append(this.f13145c);
        sb.append(", tag=");
        return AbstractC5147m.m8447r(sb, this.f13146d, ')');
    }

    public C3623d(Object obj, int i8, int i9) {
        this(obj, i8, i9, "");
    }
}
