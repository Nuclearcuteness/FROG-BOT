package p121O0;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: O0.d */
/* loaded from: classes.dex */
public final class C3216d {

    /* renamed from: a */
    public final String f11585a;

    /* renamed from: b */
    public final InterfaceC5040a f11586b;

    public C3216d(String str, InterfaceC5040a interfaceC5040a) {
        this.f11585a = str;
        this.f11586b = interfaceC5040a;
    }

    /* renamed from: a */
    public final String m5606a() {
        return this.f11585a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3216d)) {
            return false;
        }
        C3216d c3216d = (C3216d) obj;
        return AbstractC5444k.m9023c(this.f11585a, c3216d.f11585a) && this.f11586b == c3216d.f11586b;
    }

    public final int hashCode() {
        return this.f11586b.hashCode() + (this.f11585a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomAccessibilityAction(label=" + this.f11585a + ", action=" + this.f11586b + ')';
    }
}
