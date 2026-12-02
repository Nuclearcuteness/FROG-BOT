package p234b0;

import p050F6.C1150s;

/* renamed from: b0.s */
/* loaded from: classes3.dex */
public final class C6298s extends AbstractC6295p {

    /* renamed from: p */
    public final C1150s f25473p;

    public C6298s(C1150s c1150s) {
        this.f25473p = c1150s;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i8 = this.f25471o;
        this.f25471o = i8 + 2;
        Object[] objArr = this.f25469m;
        return new C6281b(this.f25473p, objArr[i8], objArr[i8 + 1]);
    }
}
