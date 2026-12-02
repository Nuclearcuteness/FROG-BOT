package p011B2;

import android.util.SparseArray;
import p072I2.C1747s;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p403u3.C11272S;

/* renamed from: B2.e */
/* loaded from: classes3.dex */
public final class C0321e implements InterfaceC1745q {

    /* renamed from: v */
    public static final C1747s f1024v = new C1747s();

    /* renamed from: m */
    public final InterfaceC1743o f1025m;

    /* renamed from: n */
    public final int f1026n;

    /* renamed from: o */
    public final C4711s f1027o;

    /* renamed from: p */
    public final SparseArray f1028p = new SparseArray();

    /* renamed from: q */
    public boolean f1029q;

    /* renamed from: r */
    public C11272S f1030r;

    /* renamed from: s */
    public long f1031s;

    /* renamed from: t */
    public InterfaceC1718C f1032t;

    /* renamed from: u */
    public C4711s[] f1033u;

    public C0321e(InterfaceC1743o interfaceC1743o, int i8, C4711s c4711s) {
        this.f1025m = interfaceC1743o;
        this.f1026n = i8;
        this.f1027o = c4711s;
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: B */
    public final InterfaceC1724I mo233B(int i8, int i9) {
        SparseArray sparseArray = this.f1028p;
        C0319c c0319c = (C0319c) sparseArray.get(i8);
        if (c0319c == null) {
            AbstractC3489c.m6426F(this.f1033u == null);
            c0319c = new C0319c(i8, i9, i9 == this.f1026n ? this.f1027o : null);
            C11272S c11272s = this.f1030r;
            long j8 = this.f1031s;
            if (c11272s == null) {
                c0319c.f1019e = c0319c.f1017c;
            } else {
                c0319c.f1020f = j8;
                InterfaceC1724I m18514U = c11272s.m18514U(i9);
                c0319c.f1019e = m18514U;
                C4711s c4711s = c0319c.f1018d;
                if (c4711s != null) {
                    m18514U.mo298f(c4711s);
                }
            }
            sparseArray.put(i8, c0319c);
        }
        return c0319c;
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: K */
    public final void mo239K(InterfaceC1718C interfaceC1718C) {
        this.f1032t = interfaceC1718C;
    }

    /* renamed from: a */
    public final void m818a(C11272S c11272s, long j8, long j9) {
        this.f1030r = c11272s;
        this.f1031s = j9;
        boolean z8 = this.f1029q;
        InterfaceC1743o interfaceC1743o = this.f1025m;
        if (!z8) {
            interfaceC1743o.mo332i(this);
            if (j8 != -9223372036854775807L) {
                interfaceC1743o.mo328b(0L, j8);
            }
            this.f1029q = true;
            return;
        }
        if (j8 == -9223372036854775807L) {
            j8 = 0;
        }
        interfaceC1743o.mo328b(0L, j8);
        int i8 = 0;
        while (true) {
            SparseArray sparseArray = this.f1028p;
            if (i8 >= sparseArray.size()) {
                return;
            }
            C0319c c0319c = (C0319c) sparseArray.valueAt(i8);
            if (c11272s == null) {
                c0319c.f1019e = c0319c.f1017c;
            } else {
                c0319c.f1020f = j9;
                InterfaceC1724I m18514U = c11272s.m18514U(c0319c.f1015a);
                c0319c.f1019e = m18514U;
                C4711s c4711s = c0319c.f1018d;
                if (c4711s != null) {
                    m18514U.mo298f(c4711s);
                }
            }
            i8++;
        }
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: i */
    public final void mo243i() {
        SparseArray sparseArray = this.f1028p;
        C4711s[] c4711sArr = new C4711s[sparseArray.size()];
        for (int i8 = 0; i8 < sparseArray.size(); i8++) {
            C4711s c4711s = ((C0319c) sparseArray.valueAt(i8)).f1018d;
            AbstractC3489c.m6427G(c4711s);
            c4711sArr[i8] = c4711s;
        }
        this.f1033u = c4711sArr;
    }
}
