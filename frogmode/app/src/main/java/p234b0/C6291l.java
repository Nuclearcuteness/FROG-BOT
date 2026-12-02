package p234b0;

import java.util.Iterator;
import p050F6.AbstractC1142k;
import p214Z.InterfaceC5781b;

/* renamed from: b0.l */
/* loaded from: classes3.dex */
public final class C6291l extends AbstractC1142k implements InterfaceC5781b {

    /* renamed from: m */
    public final C6282c f25462m;

    public C6291l(C6282c c6282c) {
        this.f25462m = c6282c;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        C6282c c6282c = this.f25462m;
        c6282c.getClass();
        return c6282c.f25444n;
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f25462m.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        C6282c c6282c = this.f25462m;
        AbstractC6295p[] abstractC6295pArr = new AbstractC6295p[8];
        for (int i8 = 0; i8 < 8; i8++) {
            abstractC6295pArr[i8] = new C6297r(0);
        }
        return new C6292m(c6282c.f25443m, abstractC6295pArr);
    }
}
