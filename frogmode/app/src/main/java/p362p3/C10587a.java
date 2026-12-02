package p362p3;

import java.util.List;
import p072I2.AbstractC1730b;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p199X1.C5642y;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: p3.a */
/* loaded from: classes3.dex */
public final class C10587a implements InterfaceC1743o {

    /* renamed from: a */
    public final C10588b f44978a = new C10588b("audio/ac3");

    /* renamed from: b */
    public final C5642y f44979b = new C5642y(2786);

    /* renamed from: c */
    public boolean f44980c;

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        this.f44980c = false;
        this.f44978a.mo17108a();
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0036, code lost:
    
        r5.f6226r = 0;
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003e, code lost:
    
        if ((r4 - r3) < 8192) goto L12;
     */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        C1740l c1740l;
        int m3798h;
        C5642y c5642y = new C5642y(10);
        int i8 = 0;
        while (true) {
            c1740l = (C1740l) interfaceC1744p;
            c1740l.mo1735F(c5642y.f22535a, 0, 10, false);
            c5642y.m9408N(0);
            if (c5642y.m9399E() != 4801587) {
                break;
            }
            c5642y.m9409O(3);
            int m9395A = c5642y.m9395A();
            i8 += m9395A + 10;
            c1740l.m3819a(m9395A, false);
        }
        c1740l.f6226r = 0;
        c1740l.m3819a(i8, false);
        int i9 = i8;
        loop1: while (true) {
            int i10 = 0;
            while (true) {
                c1740l.mo1735F(c5642y.f22535a, 0, 6, false);
                c5642y.m9408N(0);
                if (c5642y.m9402H() != 2935) {
                    break;
                }
                i10++;
                if (i10 >= 4) {
                    return true;
                }
                byte[] bArr = c5642y.f22535a;
                if (bArr.length < 6) {
                    m3798h = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    m3798h = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b8 = bArr[4];
                    m3798h = AbstractC1730b.m3798h((b8 & 192) >> 6, b8 & 63);
                }
                if (m3798h == -1) {
                    break loop1;
                }
                c1740l.m3819a(m3798h - 6, false);
            }
            c1740l.m3819a(i9, false);
        }
        return false;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f44978a.mo17112f(interfaceC1745q, new C10585F(0, 1));
        interfaceC1745q.mo243i();
        interfaceC1745q.mo239K(new C1748t(-9223372036854775807L));
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        C5642y c5642y = this.f44979b;
        int mo343N = ((C1740l) interfaceC1744p).mo343N(c5642y.f22535a, 0, 2786);
        if (mo343N == -1) {
            return -1;
        }
        c5642y.m9408N(0);
        c5642y.m9407M(mo343N);
        boolean z8 = this.f44980c;
        C10588b c10588b = this.f44978a;
        if (!z8) {
            c10588b.f44995o = 0L;
            this.f44980c = true;
        }
        c10588b.mo17109c(c5642y);
        return 0;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
