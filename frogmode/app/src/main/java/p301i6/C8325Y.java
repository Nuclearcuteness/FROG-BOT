package p301i6;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p292h6.InterfaceC7619e;
import p407v.AbstractC11375i;

/* renamed from: i6.Y */
/* loaded from: classes3.dex */
public final class C8325Y extends AbstractC8303B0 {

    /* renamed from: m */
    public int f35916m;

    /* renamed from: n */
    public Object f35917n;

    /* renamed from: o */
    public final /* synthetic */ int f35918o;

    /* renamed from: p */
    public final Iterator f35919p;

    /* renamed from: q */
    public final /* synthetic */ Object f35920q;

    public C8325Y() {
        this.f35916m = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        int i8 = this.f35916m;
        if (i8 == 4) {
            throw new IllegalStateException();
        }
        int m18602c = AbstractC11375i.m18602c(i8);
        if (m18602c == 0) {
            return true;
        }
        if (m18602c == 2) {
            return false;
        }
        this.f35916m = 4;
        switch (this.f35918o) {
            case 0:
                do {
                    Iterator it = this.f35919p;
                    if (!it.hasNext()) {
                        this.f35916m = 3;
                        next = null;
                        break;
                    } else {
                        next = it.next();
                    }
                } while (!((InterfaceC7619e) this.f35920q).apply(next));
            default:
                do {
                    Iterator it2 = this.f35919p;
                    if (!it2.hasNext()) {
                        this.f35916m = 3;
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                    }
                } while (!((C8370v0) this.f35920q).f36021n.contains(next));
        }
        this.f35917n = next;
        if (this.f35916m == 3) {
            return false;
        }
        this.f35916m = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f35916m = 2;
        Object obj = this.f35917n;
        this.f35917n = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8325Y(Iterator it, InterfaceC7619e interfaceC7619e) {
        this();
        this.f35918o = 0;
        this.f35919p = it;
        this.f35920q = interfaceC7619e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8325Y(C8370v0 c8370v0) {
        this();
        this.f35918o = 1;
        this.f35920q = c8370v0;
        this.f35919p = c8370v0.f36020m.iterator();
    }
}
