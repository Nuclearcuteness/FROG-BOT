package p050F6;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import p204X6.InterfaceC5668a;
import p234b0.AbstractC6295p;
import p234b0.C6284e;
import p234b0.C6285f;
import p234b0.C6298s;
import p408v0.AbstractC11419I;
import p408v0.C11417G;

/* renamed from: F6.s */
/* loaded from: classes3.dex */
public final class C1150s implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ int f3954m = 1;

    /* renamed from: n */
    public final Object f3955n;

    public C1150s(Enumeration enumeration) {
        this.f3955n = enumeration;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3954m) {
            case 0:
                return ((Enumeration) this.f3955n).hasMoreElements();
            case 1:
                return ((C6285f) this.f3955n).f25447o;
            default:
                return ((Iterator) this.f3955n).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3954m) {
            case 0:
                return ((Enumeration) this.f3955n).nextElement();
            case 1:
                return (Map.Entry) ((C6285f) this.f3955n).next();
            default:
                return (AbstractC11419I) ((Iterator) this.f3955n).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3954m) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                ((C6285f) this.f3955n).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1150s(C6284e c6284e) {
        AbstractC6295p[] abstractC6295pArr = new AbstractC6295p[8];
        for (int i8 = 0; i8 < 8; i8++) {
            abstractC6295pArr[i8] = new C6298s(this);
        }
        this.f3955n = new C6285f(c6284e, abstractC6295pArr);
    }

    public C1150s(C11417G c11417g) {
        this.f3955n = c11417g.f48459v.iterator();
    }
}
