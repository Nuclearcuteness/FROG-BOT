package p344n2;

import java.util.ArrayList;
import java.util.Iterator;
import p003A2.C0052V;
import p003A2.InterfaceC0088p0;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p241b7.AbstractC6437i;
import p262e2.C6939f;
import p403u3.C11272S;

/* renamed from: n2.m */
/* loaded from: classes3.dex */
public final class C10283m implements InterfaceC0088p0 {

    /* renamed from: m */
    public final int f43859m;

    /* renamed from: n */
    public final C10287q f43860n;

    /* renamed from: o */
    public int f43861o = -1;

    public C10283m(C10287q c10287q, int i8) {
        this.f43860n = c10287q;
        this.f43859m = i8;
    }

    /* renamed from: a */
    public final void m16400a() {
        AbstractC3489c.m6489z(this.f43861o == -1);
        C10287q c10287q = this.f43860n;
        c10287q.m16413c();
        c10287q.f43896W.getClass();
        int[] iArr = c10287q.f43896W;
        int i8 = this.f43859m;
        int i9 = iArr[i8];
        if (i9 == -1) {
            if (c10287q.f43895V.contains(c10287q.f43894U.m43a(i8))) {
                i9 = -3;
            }
            i9 = -2;
        } else {
            boolean[] zArr = c10287q.f43899Z;
            if (!zArr[i9]) {
                zArr[i9] = true;
            }
            i9 = -2;
        }
        this.f43861o = i9;
    }

    /* renamed from: b */
    public final boolean m16401b() {
        int i8 = this.f43861o;
        return (i8 == -1 || i8 == -3 || i8 == -2) ? false : true;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: c */
    public final void mo177c() {
        int i8 = this.f43861o;
        C10287q c10287q = this.f43860n;
        if (i8 == -2) {
            c10287q.m16413c();
            throw new C0052V(AbstractC5147m.m8443n("Unable to bind a sample queue to TrackGroup with MIME type ", c10287q.f43894U.m43a(this.f43859m).f18452d[0].f18564n, "."));
        }
        if (i8 == -1) {
            c10287q.m16409G();
        } else if (i8 != -3) {
            c10287q.m16409G();
            c10287q.f43881H[i8].m318z();
        }
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: e */
    public final boolean mo178e() {
        if (this.f43861o == -3) {
            return true;
        }
        if (!m16401b()) {
            return false;
        }
        int i8 = this.f43861o;
        C10287q c10287q = this.f43860n;
        return !c10287q.m16407E() && c10287q.f43881H[i8].m316x(c10287q.f43905f0);
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: i */
    public final int mo179i(C11272S c11272s, C6939f c6939f, int i8) {
        C4711s c4711s;
        if (this.f43861o == -3) {
            c6939f.m9531b(4);
            return -4;
        }
        if (m16401b()) {
            int i9 = this.f43861o;
            C10287q c10287q = this.f43860n;
            if (!c10287q.m16407E()) {
                ArrayList arrayList = c10287q.f43923z;
                int i10 = 0;
                if (!arrayList.isEmpty()) {
                    int i11 = 0;
                    loop0: while (i11 < arrayList.size() - 1) {
                        int i12 = ((C10280j) arrayList.get(i11)).f43819w;
                        int length = c10287q.f43881H.length;
                        for (int i13 = 0; i13 < length; i13++) {
                            if (c10287q.f43899Z[i13] && c10287q.f43881H[i13].m285B() == i12) {
                                break loop0;
                            }
                        }
                        i11++;
                    }
                    AbstractC5617G.m9287c0(0, i11, arrayList);
                    C10280j c10280j = (C10280j) arrayList.get(0);
                    C4711s c4711s2 = c10280j.f1037p;
                    if (!c4711s2.equals(c10287q.f43892S)) {
                        c10287q.f43920w.m110h(c10287q.f43911n, c4711s2, c10280j.f1038q, c10280j.f1039r, c10280j.f1040s);
                    }
                    c10287q.f43892S = c4711s2;
                }
                if (arrayList.isEmpty() || ((C10280j) arrayList.get(0)).m16392g()) {
                    int m286C = c10287q.f43881H[i9].m286C(c11272s, c6939f, i8, c10287q.f43905f0);
                    if (m286C == -5) {
                        C4711s c4711s3 = (C4711s) c11272s.f47927o;
                        c4711s3.getClass();
                        if (i9 == c10287q.f43887N) {
                            int m11050z = AbstractC6437i.m11050z(c10287q.f43881H[i9].m285B());
                            while (i10 < arrayList.size() && ((C10280j) arrayList.get(i10)).f43819w != m11050z) {
                                i10++;
                            }
                            if (i10 < arrayList.size()) {
                                c4711s = ((C10280j) arrayList.get(i10)).f1037p;
                            } else {
                                c4711s = c10287q.f43891R;
                                c4711s.getClass();
                            }
                            c4711s3 = c4711s3.m7813e(c4711s);
                        }
                        c11272s.f47927o = c4711s3;
                    }
                    return m286C;
                }
            }
        }
        return -3;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: w */
    public final int mo180w(long j8) {
        Object next;
        Object obj;
        if (!m16401b()) {
            return 0;
        }
        int i8 = this.f43861o;
        C10287q c10287q = this.f43860n;
        if (c10287q.m16407E()) {
            return 0;
        }
        C10286p c10286p = c10287q.f43881H[i8];
        int m314v = c10286p.m314v(j8, c10287q.f43905f0);
        ArrayList arrayList = c10287q.f43923z;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                obj = AbstractC5147m.m8441l(1, arrayList);
            }
            obj = null;
        } else {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            }
            obj = null;
        }
        C10280j c10280j = (C10280j) obj;
        if (c10280j != null && !c10280j.m16392g()) {
            m314v = Math.min(m314v, c10280j.m16391f(i8) - c10286p.m312t());
        }
        c10286p.m292I(m314v);
        return m314v;
    }
}
