package p029D2;

import p172U1.C4711s;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8304C;

/* renamed from: D2.k */
/* loaded from: classes3.dex */
public final class C0570k implements Comparable {

    /* renamed from: m */
    public final boolean f2007m;

    /* renamed from: n */
    public final boolean f2008n;

    public C0570k(int i8, C4711s c4711s) {
        this.f2007m = (c4711s.f18555e & 1) != 0;
        this.f2008n = AbstractC7166j.m12516j(i8, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0570k c0570k = (C0570k) obj;
        return AbstractC8304C.f35887a.mo13892d(this.f2008n, c0570k.f2008n).mo13892d(this.f2007m, c0570k.f2007m).mo13894f();
    }
}
