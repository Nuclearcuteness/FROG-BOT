package p009B0;

import java.util.concurrent.CancellationException;
import p035E.C0699p;
import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p206Y.C5707d;
import p241b7.C6434f;
import p293h7.InterfaceC7689k;
import p384s.C10833m;
import p432y.C12010h;

/* renamed from: B0.i */
/* loaded from: classes.dex */
public class C0292i {

    /* renamed from: a */
    public final C5707d f952a;

    public C0292i(int i8) {
        switch (i8) {
            case 1:
                this.f952a = new C5707d(new C0699p[16]);
                break;
            case 2:
                this.f952a = new C5707d(new C12010h[16]);
                break;
            default:
                this.f952a = new C5707d(new C0291h[16]);
                break;
        }
    }

    /* renamed from: a */
    public boolean mo679a(C10833m c10833m, InterfaceC1041r interfaceC1041r, C0287d c0287d, boolean z8) {
        C5707d c5707d = this.f952a;
        int i8 = c5707d.f22632o;
        if (i8 <= 0) {
            return false;
        }
        Object[] objArr = c5707d.f22630m;
        int i9 = 0;
        boolean z9 = false;
        do {
            z9 = ((C0291h) objArr[i9]).mo679a(c10833m, interfaceC1041r, c0287d, z8) || z9;
            i9++;
        } while (i9 < i8);
        return z9;
    }

    /* renamed from: b */
    public void m685b(CancellationException cancellationException) {
        C5707d c5707d = this.f952a;
        int i8 = c5707d.f22632o;
        InterfaceC7689k[] interfaceC7689kArr = new InterfaceC7689k[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC7689kArr[i9] = ((C12010h) c5707d.f22630m[i9]).f50699b;
        }
        for (int i10 = 0; i10 < i8; i10++) {
            interfaceC7689kArr[i10].mo13292o(cancellationException);
        }
        if (!c5707d.m9511k()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    /* renamed from: c */
    public void mo680c(C0287d c0287d) {
        C5707d c5707d = this.f952a;
        int i8 = c5707d.f22632o;
        while (true) {
            i8--;
            if (-1 >= i8) {
                return;
            }
            if (((C0291h) c5707d.f22630m[i8]).f945c.m1019i()) {
                c5707d.m9514n(i8);
            }
        }
    }

    /* renamed from: d */
    public void m686d() {
        int i8 = 0;
        while (true) {
            C5707d c5707d = this.f952a;
            if (i8 >= c5707d.f22632o) {
                return;
            }
            C0291h c0291h = (C0291h) c5707d.f22630m[i8];
            if (c0291h.f944b.f31637y) {
                i8++;
                c0291h.m686d();
            } else {
                c0291h.m681f();
                c5707d.m9514n(i8);
            }
        }
    }

    /* renamed from: e */
    public void m687e() {
        C5707d c5707d = this.f952a;
        int i8 = 0;
        int i9 = new C6434f(0, c5707d.f22632o - 1, 1).f25936n;
        if (i9 >= 0) {
            while (true) {
                ((C12010h) c5707d.f22630m[i8]).f50699b.mo623k(C0900B.f3255a);
                if (i8 == i9) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        c5707d.m9507g();
    }
}
