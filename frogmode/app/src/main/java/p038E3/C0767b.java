package p038E3;

import android.support.v4.media.session.C6062z;
import android.util.SparseLongArray;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p009B0.C0305v;
import p055G2.RunnableC1218c;
import p058G5.C1305h;
import p072I2.C1739k;
import p072I2.C1740l;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p083J5.C1942n;
import p110M5.C3085d;
import p129P.AbstractC3489c;
import p139Q2.C3654c;
import p172U1.C4673Y;
import p172U1.C4726z0;
import p172U1.InterfaceC4647C0;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p270f2.C7127g0;
import p270f2.RunnableC7108U;
import p270f2.RunnableC7109V;
import p270f2.RunnableC7110W;
import p270f2.RunnableC7125f0;
import p279g2.InterfaceC7416S;
import p283g6.InterfaceC7514b;
import p308j2.InterfaceC8919h;
import p317k2.C8981j;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p432y.EnumC11999d0;

/* renamed from: E3.b */
/* loaded from: classes3.dex */
public final class C0767b implements InterfaceC7514b, InterfaceC1744p, InterfaceC1745q, InterfaceC4647C0, InterfaceC8919h, InterfaceC7416S {

    /* renamed from: m */
    public final /* synthetic */ int f2692m;

    /* renamed from: n */
    public long f2693n;

    /* renamed from: o */
    public Object f2694o;

    public /* synthetic */ C0767b(long j8, Object obj, int i8) {
        this.f2692m = i8;
        this.f2693n = j8;
        this.f2694o = obj;
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: B */
    public InterfaceC1724I mo233B(int i8, int i9) {
        return ((InterfaceC1745q) this.f2694o).mo233B(i8, i9);
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: C */
    public long mo1733C() {
        return 0L;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: E */
    public long mo1734E(long j8) {
        return ((C1739k) this.f2694o).f6215a;
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: F */
    public boolean mo1735F(byte[] bArr, int i8, int i9, boolean z8) {
        return ((C1740l) this.f2694o).mo1735F(bArr, i8, i9, z8);
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: G */
    public long mo1736G(long j8, long j9) {
        return ((C1739k) this.f2694o).f6215a;
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: H */
    public long mo1737H() {
        return ((C1740l) this.f2694o).mo1737H() - this.f2693n;
    }

    @Override // p283g6.InterfaceC7514b
    /* renamed from: J */
    public void mo1738J(Exception exc) {
        int i8 = exc instanceof C3085d ? ((C3085d) exc).f11096m.f26697m : 13;
        Iterator it = ((C1305h) ((C6062z) this.f2694o).f24123p).f4509c.f7014d.iterator();
        while (it.hasNext()) {
            ((C1942n) it.next()).m3996b(this.f2693n, i8, null);
        }
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: K */
    public void mo239K(InterfaceC1718C interfaceC1718C) {
        ((InterfaceC1745q) this.f2694o).mo239K(new C3654c(this, interfaceC1718C, interfaceC1718C));
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: L */
    public void mo1739L(byte[] bArr, int i8, int i9) {
        ((C1740l) this.f2694o).mo1735F(bArr, i8, i9, false);
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: M */
    public void mo1740M(int i8) {
        ((C1740l) this.f2694o).m3819a(i8, false);
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public int mo343N(byte[] bArr, int i8, int i9) {
        return ((C1740l) this.f2694o).mo343N(bArr, i8, i9);
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: O */
    public long mo1741O() {
        return ((C1740l) this.f2694o).f6224p - this.f2693n;
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: P */
    public long mo1742P() {
        return this.f2693n;
    }

    /* renamed from: Q */
    public C10333c m1743Q(C0305v c0305v, float f8) {
        float abs;
        long m16042I;
        long m16537j = C10333c.m16537j(this.f2693n, C10333c.m16536i(c0305v.f975c, c0305v.f979g));
        this.f2693n = m16537j;
        EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
        EnumC11999d0 enumC11999d02 = (EnumC11999d0) this.f2694o;
        if (enumC11999d02 == null) {
            abs = C10333c.m16531d(m16537j);
        } else {
            abs = Math.abs(enumC11999d02 == enumC11999d0 ? C10333c.m16533f(m16537j) : C10333c.m16534g(m16537j));
        }
        if (abs < f8) {
            return null;
        }
        if (enumC11999d02 == null) {
            long j8 = this.f2693n;
            m16042I = C10333c.m16536i(this.f2693n, C10333c.m16538k(f8, C10333c.m16529b(C10333c.m16531d(j8), j8)));
        } else {
            long j9 = this.f2693n;
            float m16533f = enumC11999d02 == enumC11999d0 ? C10333c.m16533f(j9) : C10333c.m16534g(j9);
            long j10 = this.f2693n;
            float signum = m16533f - (Math.signum(enumC11999d02 == enumC11999d0 ? C10333c.m16533f(j10) : C10333c.m16534g(j10)) * f8);
            long j11 = this.f2693n;
            float m16534g = enumC11999d02 == enumC11999d0 ? C10333c.m16534g(j11) : C10333c.m16533f(j11);
            m16042I = enumC11999d02 == enumC11999d0 ? AbstractC10102f.m16042I(signum, m16534g) : AbstractC10102f.m16042I(m16534g, signum);
        }
        return new C10333c(m16042I);
    }

    /* renamed from: R */
    public void m1744R(int i8) {
        if (i8 < 64) {
            this.f2693n &= ~(1 << i8);
            return;
        }
        C0767b c0767b = (C0767b) this.f2694o;
        if (c0767b != null) {
            c0767b.m1744R(i8 - 64);
        }
    }

    /* renamed from: S */
    public int m1745S(int i8) {
        C0767b c0767b = (C0767b) this.f2694o;
        if (c0767b == null) {
            return i8 >= 64 ? Long.bitCount(this.f2693n) : Long.bitCount(this.f2693n & ((1 << i8) - 1));
        }
        if (i8 < 64) {
            return Long.bitCount(this.f2693n & ((1 << i8) - 1));
        }
        return Long.bitCount(this.f2693n) + c0767b.m1745S(i8 - 64);
    }

    /* renamed from: T */
    public void m1746T() {
        if (((C0767b) this.f2694o) == null) {
            this.f2694o = new C0767b(0);
        }
    }

    /* renamed from: U */
    public boolean m1747U() {
        return Thread.currentThread().isInterrupted() || ((Number) ((InterfaceC5040a) this.f2694o).mo15a()).longValue() >= this.f2693n;
    }

    /* renamed from: V */
    public boolean m1748V(int i8) {
        if (i8 < 64) {
            return (this.f2693n & (1 << i8)) != 0;
        }
        m1746T();
        return ((C0767b) this.f2694o).m1748V(i8 - 64);
    }

    /* renamed from: W */
    public void m1749W(int i8, boolean z8) {
        if (i8 >= 64) {
            m1746T();
            ((C0767b) this.f2694o).m1749W(i8 - 64, z8);
            return;
        }
        long j8 = this.f2693n;
        boolean z9 = (Long.MIN_VALUE & j8) != 0;
        long j9 = (1 << i8) - 1;
        this.f2693n = ((j8 & (~j9)) << 1) | (j8 & j9);
        if (z8) {
            m1752Z(i8);
        } else {
            m1744R(i8);
        }
        if (z9 || ((C0767b) this.f2694o) != null) {
            m1746T();
            ((C0767b) this.f2694o).m1749W(0, z9);
        }
    }

    /* renamed from: X */
    public boolean m1750X(int i8) {
        if (i8 >= 64) {
            m1746T();
            return ((C0767b) this.f2694o).m1750X(i8 - 64);
        }
        long j8 = 1 << i8;
        long j9 = this.f2693n;
        boolean z8 = (j9 & j8) != 0;
        long j10 = j9 & (~j8);
        this.f2693n = j10;
        long j11 = j8 - 1;
        this.f2693n = (j10 & j11) | Long.rotateRight((~j11) & j10, 1);
        C0767b c0767b = (C0767b) this.f2694o;
        if (c0767b != null) {
            if (c0767b.m1748V(0)) {
                m1752Z(63);
            }
            ((C0767b) this.f2694o).m1750X(0);
        }
        return z8;
    }

    /* renamed from: Y */
    public void m1751Y() {
        this.f2693n = 0L;
        C0767b c0767b = (C0767b) this.f2694o;
        if (c0767b != null) {
            c0767b.m1751Y();
        }
    }

    /* renamed from: Z */
    public void m1752Z(int i8) {
        if (i8 < 64) {
            this.f2693n |= 1 << i8;
        } else {
            m1746T();
            ((C0767b) this.f2694o).m1752Z(i8 - 64);
        }
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: a */
    public void mo1234a(C4726z0 c4726z0) {
        ((C7127g0) this.f2694o).f28677f.execute(new RunnableC7125f0(this, 0, c4726z0));
    }

    /* renamed from: a0 */
    public void m1753a0(int i8, long j8) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.f2694o;
        long j9 = sparseLongArray.get(i8, -9223372036854775807L);
        if (j9 == -9223372036854775807L || j8 > j9) {
            sparseLongArray.put(i8, j8);
            if (j9 == -9223372036854775807L || j9 == this.f2693n) {
                String str = AbstractC5617G.f22445a;
                if (sparseLongArray.size() == 0) {
                    throw new NoSuchElementException();
                }
                long j10 = Long.MAX_VALUE;
                for (int i9 = 0; i9 < sparseLongArray.size(); i9++) {
                    j10 = Math.min(j10, sparseLongArray.valueAt(i9));
                }
                this.f2693n = j10;
            }
        }
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: b */
    public void mo1235b(int i8, int i9) {
        ((C7127g0) this.f2694o).f28677f.execute(new RunnableC7108U(this, i8, i9, 1));
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: c */
    public long mo1754c(long j8) {
        return ((C1739k) this.f2694o).f6219e[(int) j8] - this.f2693n;
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: d */
    public void mo1236d(long j8, boolean z8) {
        if (j8 == 0) {
            ((C7127g0) this.f2694o).f28683l = true;
        }
        this.f2693n = j8;
        ((C7127g0) this.f2694o).f28677f.execute(new RunnableC7109V(this, j8, z8, 1));
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: e */
    public long mo1755e(long j8, long j9) {
        return AbstractC5617G.m9290e(((C1739k) this.f2694o).f6219e, j8 + this.f2693n, true);
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: f */
    public void mo1237f(float f8) {
        ((C7127g0) this.f2694o).f28677f.execute(new RunnableC7110W(this, f8, 1));
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: i */
    public void mo243i() {
        ((InterfaceC1745q) this.f2694o).mo243i();
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: j */
    public long mo1757j(long j8, long j9) {
        return ((C1739k) this.f2694o).f6218d[(int) j8];
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: k */
    public C4673Y mo1758k() {
        return C4673Y.f18255d;
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: l */
    public /* synthetic */ void mo1242l() {
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: m */
    public boolean mo1759m(byte[] bArr, int i8, int i9, boolean z8) {
        return ((C1740l) this.f2694o).mo1759m(bArr, 0, i9, z8);
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: o */
    public long mo1760o() {
        return ((C1740l) this.f2694o).f6223o - this.f2693n;
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: p */
    public /* synthetic */ boolean mo1761p() {
        return false;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: q */
    public long mo1762q(long j8, long j9) {
        return 0L;
    }

    @Override // p072I2.InterfaceC1744p
    public void readFully(byte[] bArr, int i8, int i9) {
        ((C1740l) this.f2694o).mo1759m(bArr, i8, i9, false);
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: t */
    public long mo1763t(long j8, long j9) {
        return -9223372036854775807L;
    }

    public String toString() {
        switch (this.f2692m) {
            case 0:
                if (((C0767b) this.f2694o) == null) {
                    return Long.toBinaryString(this.f2693n);
                }
                return ((C0767b) this.f2694o).toString() + "xx" + Long.toBinaryString(this.f2693n);
            default:
                return super.toString();
        }
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: u */
    public C8981j mo1764u(long j8) {
        return new C8981j(((C1739k) this.f2694o).f6217c[(int) j8], r1.f6216b[r8], null);
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: v */
    public void mo1252v() {
        ((C7127g0) this.f2694o).f28677f.execute(new RunnableC1218c(20, this));
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: x */
    public void mo1765x() {
        ((C1740l) this.f2694o).f6226r = 0;
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: y */
    public void mo1766y(int i8) {
        ((C1740l) this.f2694o).m3824f(i8, false);
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: z */
    public boolean mo1767z() {
        return true;
    }

    public /* synthetic */ C0767b(Object obj, long j8, int i8) {
        this.f2692m = i8;
        this.f2694o = obj;
        this.f2693n = j8;
    }

    public C0767b(C1740l c1740l, long j8) {
        this.f2692m = 4;
        this.f2694o = c1740l;
        AbstractC3489c.m6489z(c1740l.f6224p >= j8);
        this.f2693n = j8;
    }

    public C0767b(InterfaceC5040a interfaceC5040a) {
        this.f2692m = 2;
        AbstractC5444k.m9028h(interfaceC5040a, "now");
        this.f2694o = interfaceC5040a;
        this.f2693n = ((Number) interfaceC5040a.mo15a()).longValue() + 20000;
    }

    public C0767b(C7127g0 c7127g0) {
        this.f2692m = 6;
        this.f2694o = c7127g0;
    }

    public C0767b(int i8) {
        this.f2692m = i8;
        switch (i8) {
            case 9:
                this.f2694o = new SparseLongArray();
                break;
            default:
                this.f2693n = 0L;
                break;
        }
    }

    public C0767b(EnumC11999d0 enumC11999d0) {
        this.f2692m = 10;
        this.f2694o = enumC11999d0;
        this.f2693n = 0L;
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: g */
    public void mo1756g(C4673Y c4673y) {
    }
}
