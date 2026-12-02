package p301i6;

import java.util.Iterator;

/* renamed from: i6.G */
/* loaded from: classes3.dex */
public final class C8308G extends AbstractC8309H {

    /* renamed from: m */
    public final /* synthetic */ Iterable[] f35893m;

    public C8308G(Iterable[] iterableArr) {
        this.f35893m = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C8307F c8307f = new C8307F(this, this.f35893m.length);
        C8328a0 c8328a0 = new C8328a0();
        c8328a0.f35926n = C8326Z.f35921p;
        c8328a0.f35927o = c8307f;
        return c8328a0;
    }
}
