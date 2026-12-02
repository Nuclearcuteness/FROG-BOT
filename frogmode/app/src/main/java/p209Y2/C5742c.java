package p209Y2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p072I2.C1726K;
import p148R2.C3752a;
import p172U1.C4667S;
import p172U1.InterfaceC4666Q;
import p181V1.AbstractC4881d;
import p194W5.C5429g;
import p199X1.C5615E;
import p199X1.C5642y;

/* renamed from: Y2.c */
/* loaded from: classes3.dex */
public final class C5742c extends AbstractC4881d {

    /* renamed from: l */
    public final C5642y f22751l = new C5642y();

    /* renamed from: m */
    public final C1726K f22752m = new C1726K();

    /* renamed from: n */
    public C5615E f22753n;

    @Override // p181V1.AbstractC4881d
    /* renamed from: n */
    public final C4667S mo7211n(C3752a c3752a, ByteBuffer byteBuffer) {
        AbstractC5741b c5743d;
        long j8;
        C5615E c5615e = this.f22753n;
        if (c5615e == null || c3752a.f13565v != c5615e.m9252e()) {
            C5615E c5615e2 = new C5615E(c3752a.f27788s);
            this.f22753n = c5615e2;
            c5615e2.m9248a(c3752a.f27788s - c3752a.f13565v);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        C5642y c5642y = this.f22751l;
        c5642y.m9406L(limit, array);
        C1726K c1726k = this.f22752m;
        c1726k.m3782o(limit, array);
        c1726k.m3787t(39);
        long m3776i = (c1726k.m3776i(1) << 32) | c1726k.m3776i(32);
        c1726k.m3787t(20);
        int m3776i2 = c1726k.m3776i(12);
        int m3776i3 = c1726k.m3776i(8);
        c5642y.m9409O(14);
        if (m3776i3 == 0) {
            c5743d = new C5743d();
        } else if (m3776i3 == 255) {
            long m9398D = c5642y.m9398D();
            int i8 = m3776i2 - 4;
            c5642y.m9418l(new byte[i8], 0, i8);
            c5743d = new C5740a(0, m9398D, m3776i);
        } else if (m3776i3 == 4) {
            int m9396B = c5642y.m9396B();
            ArrayList arrayList = new ArrayList(m9396B);
            for (int i9 = 0; i9 < m9396B; i9++) {
                c5642y.m9398D();
                boolean z8 = (c5642y.m9396B() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z8) {
                    int m9396B2 = c5642y.m9396B();
                    boolean z9 = (m9396B2 & 64) != 0;
                    boolean z10 = (m9396B2 & 32) != 0;
                    if (z9) {
                        c5642y.m9398D();
                    }
                    if (!z9) {
                        int m9396B3 = c5642y.m9396B();
                        ArrayList arrayList3 = new ArrayList(m9396B3);
                        for (int i10 = 0; i10 < m9396B3; i10++) {
                            c5642y.m9396B();
                            c5642y.m9398D();
                            arrayList3.add(new C5429g(4));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z10) {
                        c5642y.m9396B();
                        c5642y.m9398D();
                    }
                    c5642y.m9402H();
                    c5642y.m9396B();
                    c5642y.m9396B();
                }
                C5429g c5429g = new C5429g(5);
                Collections.unmodifiableList(arrayList2);
                arrayList.add(c5429g);
            }
            c5743d = new C5743d();
            Collections.unmodifiableList(arrayList);
        } else if (m3776i3 == 5) {
            C5615E c5615e3 = this.f22753n;
            c5642y.m9398D();
            boolean z11 = (c5642y.m9396B() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z11) {
                j8 = -9223372036854775807L;
            } else {
                int m9396B4 = c5642y.m9396B();
                boolean z12 = (m9396B4 & 64) != 0;
                boolean z13 = (32 & m9396B4) != 0;
                boolean z14 = (m9396B4 & 16) != 0;
                long m9546d = (!z12 || z14) ? -9223372036854775807L : C5740a.m9546d(m3776i, c5642y);
                if (!z12) {
                    int m9396B5 = c5642y.m9396B();
                    ArrayList arrayList4 = new ArrayList(m9396B5);
                    for (int i11 = 0; i11 < m9396B5; i11++) {
                        c5642y.m9396B();
                        c5615e3.m9249b(!z14 ? C5740a.m9546d(m3776i, c5642y) : -9223372036854775807L);
                        arrayList4.add(new C5429g(3));
                    }
                    list = arrayList4;
                }
                if (z13) {
                    c5642y.m9396B();
                    c5642y.m9398D();
                }
                c5642y.m9402H();
                c5642y.m9396B();
                c5642y.m9396B();
                j8 = m9546d;
            }
            c5743d = new C5740a(j8, c5615e3.m9249b(j8), list);
        } else if (m3776i3 != 6) {
            c5743d = null;
        } else {
            C5615E c5615e4 = this.f22753n;
            long m9546d2 = C5740a.m9546d(m3776i, c5642y);
            c5743d = new C5740a(2, m9546d2, c5615e4.m9249b(m9546d2));
        }
        return c5743d == null ? new C4667S(new InterfaceC4666Q[0]) : new C4667S(c5743d);
    }
}
