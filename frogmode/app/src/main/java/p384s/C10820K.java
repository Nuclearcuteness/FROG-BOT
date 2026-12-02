package p384s;

import p050F6.AbstractC1124F;

/* renamed from: s.K */
/* loaded from: classes.dex */
public final class C10820K extends AbstractC1124F {

    /* renamed from: m */
    public int f46031m;

    /* renamed from: n */
    public final /* synthetic */ C10818I f46032n;

    public C10820K(C10818I c10818i) {
        this.f46032n = c10818i;
    }

    @Override // p050F6.AbstractC1124F
    /* renamed from: a */
    public final int mo2221a() {
        int i8 = this.f46031m;
        this.f46031m = i8 + 1;
        return this.f46032n.m17379d(i8);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46031m < this.f46032n.m17381f();
    }
}
