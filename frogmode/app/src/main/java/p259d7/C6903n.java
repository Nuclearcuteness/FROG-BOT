package p259d7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p041E6.C0900B;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: d7.n */
/* loaded from: classes3.dex */
public final class C6903n implements Iterator, InterfaceC2717d, InterfaceC5668a {

    /* renamed from: m */
    public int f27708m;

    /* renamed from: n */
    public Object f27709n;

    /* renamed from: o */
    public Iterator f27710o;

    /* renamed from: p */
    public InterfaceC2717d f27711p;

    /* renamed from: a */
    public final RuntimeException m12195a() {
        int i8 = this.f27708m;
        if (i8 == 4) {
            return new NoSuchElementException();
        }
        if (i8 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f27708m);
    }

    /* renamed from: c */
    public final void m12196c(InterfaceC2717d interfaceC2717d) {
        this.f27711p = interfaceC2717d;
    }

    /* renamed from: d */
    public final void m12197d(Object obj, AbstractC3102h abstractC3102h) {
        this.f27709n = obj;
        this.f27708m = 3;
        this.f27711p = abstractC3102h;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        return C2724k.f9706m;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i8 = this.f27708m;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 == 2 || i8 == 3) {
                        return true;
                    }
                    if (i8 == 4) {
                        return false;
                    }
                    throw m12195a();
                }
                Iterator it = this.f27710o;
                AbstractC5444k.m9025e(it);
                if (it.hasNext()) {
                    this.f27708m = 2;
                    return true;
                }
                this.f27710o = null;
            }
            this.f27708m = 5;
            InterfaceC2717d interfaceC2717d = this.f27711p;
            AbstractC5444k.m9025e(interfaceC2717d);
            this.f27711p = null;
            interfaceC2717d.mo623k(C0900B.f3255a);
        }
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: k */
    public final void mo623k(Object obj) {
        AbstractC4759u.m7881Y(obj);
        this.f27708m = 4;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i8 = this.f27708m;
        if (i8 == 0 || i8 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i8 == 2) {
            this.f27708m = 1;
            Iterator it = this.f27710o;
            AbstractC5444k.m9025e(it);
            return it.next();
        }
        if (i8 != 3) {
            throw m12195a();
        }
        this.f27708m = 0;
        Object obj = this.f27709n;
        this.f27709n = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
