package p350o0;

import p244c1.AbstractC6456k;

/* renamed from: o0.b */
/* loaded from: classes.dex */
public final class C10332b {

    /* renamed from: a */
    public float f44129a;

    /* renamed from: b */
    public float f44130b;

    /* renamed from: c */
    public float f44131c;

    /* renamed from: d */
    public float f44132d;

    /* renamed from: a */
    public final void m16526a(float f8, float f9, float f10, float f11) {
        this.f44129a = Math.max(f8, this.f44129a);
        this.f44130b = Math.max(f9, this.f44130b);
        this.f44131c = Math.min(f10, this.f44131c);
        this.f44132d = Math.min(f11, this.f44132d);
    }

    /* renamed from: b */
    public final boolean m16527b() {
        return this.f44129a >= this.f44131c || this.f44130b >= this.f44132d;
    }

    public final String toString() {
        return "MutableRect(" + AbstractC6456k.m11115D(this.f44129a) + ", " + AbstractC6456k.m11115D(this.f44130b) + ", " + AbstractC6456k.m11115D(this.f44131c) + ", " + AbstractC6456k.m11115D(this.f44132d) + ')';
    }
}
