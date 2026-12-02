package p308j2;

import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import p003A2.C0047P;
import p003A2.C0059b;
import p003A2.C0064d0;
import p003A2.C0095t;
import p011B2.AbstractC0322f;
import p011B2.AbstractC0328l;
import p011B2.C0320d;
import p011B2.C0321e;
import p011B2.C0326j;
import p011B2.C0327k;
import p011B2.C0330n;
import p011B2.InterfaceC0325i;
import p011B2.InterfaceC0329m;
import p029D2.InterfaceC0583x;
import p037E2.C0726h;
import p037E2.C0727i;
import p037E2.InterfaceC0735q;
import p038E3.C0767b;
import p072I2.C1739k;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1743o;
import p101L5.C2967i;
import p107M2.C2999a;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p225a2.C5889m;
import p225a2.C5901y;
import p225a2.InterfaceC5884h;
import p226a3.C5906d;
import p246c3.C6479i;
import p247c4.AbstractC6513v;
import p271f3.C7164h;
import p279g2.C7398A0;
import p279g2.C7415Q;
import p301i6.AbstractC8318Q;
import p304j$.util.Objects;
import p317k2.AbstractC8984m;
import p317k2.C8972a;
import p317k2.C8973b;
import p317k2.C8974c;
import p317k2.C8981j;

/* renamed from: j2.k */
/* loaded from: classes3.dex */
public final class C8922k implements InterfaceC0325i {

    /* renamed from: a */
    public final InterfaceC0735q f37353a;

    /* renamed from: b */
    public final C0064d0 f37354b;

    /* renamed from: c */
    public final int[] f37355c;

    /* renamed from: d */
    public final int f37356d;

    /* renamed from: e */
    public final InterfaceC5884h f37357e;

    /* renamed from: f */
    public final long f37358f;

    /* renamed from: g */
    public final int f37359g;

    /* renamed from: h */
    public final C8925n f37360h;

    /* renamed from: i */
    public final C8920i[] f37361i;

    /* renamed from: j */
    public InterfaceC0583x f37362j;

    /* renamed from: k */
    public C8974c f37363k;

    /* renamed from: l */
    public int f37364l;

    /* renamed from: m */
    public C0059b f37365m;

    /* renamed from: n */
    public boolean f37366n;

    /* JADX WARN: Type inference failed for: r0v0, types: [j2.k, java.lang.Object] */
    public C8922k(C0320d c0320d, InterfaceC0735q interfaceC0735q, C8974c c8974c, C0064d0 c0064d0, int i8, int[] iArr, InterfaceC0583x interfaceC0583x, int i9, InterfaceC5884h interfaceC5884h, long j8, int i10, boolean z8, ArrayList arrayList, C8925n c8925n) {
        C8920i[] c8920iArr;
        int i11;
        C4711s c4711s;
        AbstractC8984m abstractC8984m;
        InterfaceC1743o c6479i;
        C0321e c0321e;
        ?? obj = new Object();
        obj.f37353a = interfaceC0735q;
        obj.f37363k = c8974c;
        obj.f37354b = c0064d0;
        obj.f37355c = iArr;
        obj.f37362j = interfaceC0583x;
        obj.f37356d = i9;
        obj.f37357e = interfaceC5884h;
        obj.f37364l = i8;
        obj.f37358f = j8;
        obj.f37359g = i10;
        C8925n c8925n2 = c8925n;
        obj.f37360h = c8925n2;
        long m15052d = c8974c.m15052d(i8);
        ArrayList m14880i = obj.m14880i();
        obj.f37361i = new C8920i[interfaceC0583x.length()];
        int i12 = 0;
        int i13 = 0;
        C8922k c8922k = obj;
        while (i13 < c8922k.f37361i.length) {
            AbstractC8984m abstractC8984m2 = (AbstractC8984m) m14880i.get(interfaceC0583x.mo140g(i13));
            C8973b m202J = c0064d0.m202J(abstractC8984m2.f37616n);
            C8920i[] c8920iArr2 = c8922k.f37361i;
            C8973b c8973b = m202J == null ? (C8973b) abstractC8984m2.f37616n.get(i12) : m202J;
            c0320d.getClass();
            C4711s c4711s2 = abstractC8984m2.f37615m;
            String str = c4711s2.f18563m;
            if (!AbstractC4668T.m7740o(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    i11 = i13;
                    abstractC8984m = abstractC8984m2;
                    c4711s = c4711s2;
                    c8920iArr = c8920iArr2;
                    c6479i = new C5906d((C5429g) c0320d.f1023o, c0320d.f1022n ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    c6479i = new C0095t(1);
                } else if (Objects.equals(str, "image/png")) {
                    c6479i = new C2999a(1);
                } else {
                    int i14 = z8 ? 4 : 0;
                    c8920iArr = c8920iArr2;
                    i11 = i13;
                    c4711s = c4711s2;
                    int i15 = c0320d.f1022n ? i14 : i14 | 32;
                    abstractC8984m = abstractC8984m2;
                    c6479i = new C6479i((C5429g) c0320d.f1023o, i15, null, null, arrayList, c8925n2);
                }
                c0321e = new C0321e(c6479i, i9, c4711s);
                long j9 = m15052d;
                c8920iArr[i11] = new C8920i(j9, abstractC8984m, c8973b, c0321e, 0L, abstractC8984m.mo15075b());
                i13 = i11 + 1;
                c8922k = this;
                c8925n2 = c8925n;
                m15052d = j9;
                i12 = 0;
            } else if (c0320d.f1022n) {
                c6479i = new C7164h(((C5429g) c0320d.f1023o).mo8969O(c4711s2), c4711s2);
            } else {
                c0321e = null;
                i11 = i13;
                abstractC8984m = abstractC8984m2;
                c8920iArr = c8920iArr2;
                long j92 = m15052d;
                c8920iArr[i11] = new C8920i(j92, abstractC8984m, c8973b, c0321e, 0L, abstractC8984m.mo15075b());
                i13 = i11 + 1;
                c8922k = this;
                c8925n2 = c8925n;
                m15052d = j92;
                i12 = 0;
            }
            i11 = i13;
            abstractC8984m = abstractC8984m2;
            c4711s = c4711s2;
            c8920iArr = c8920iArr2;
            c0321e = new C0321e(c6479i, i9, c4711s);
            long j922 = m15052d;
            c8920iArr[i11] = new C8920i(j922, abstractC8984m, c8973b, c0321e, 0L, abstractC8984m.mo15075b());
            i13 = i11 + 1;
            c8922k = this;
            c8925n2 = c8925n;
            m15052d = j922;
            i12 = 0;
        }
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: a */
    public final void mo829a() {
        for (C8920i c8920i : this.f37361i) {
            C0321e c0321e = c8920i.f37345a;
            if (c0321e != null) {
                c0321e.f1025m.mo327a();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r3 < (((r0.mo1733C() + r10) + r8) - 1)) goto L15;
     */
    @Override // p011B2.InterfaceC0325i
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo830b(long j8, C7398A0 c7398a0) {
        long j9;
        long j10 = j8;
        C8920i[] c8920iArr = this.f37361i;
        int length = c8920iArr.length;
        int i8 = 0;
        while (i8 < length) {
            C8920i c8920i = c8920iArr[i8];
            if (c8920i.f37348d != null) {
                long m14876d = c8920i.m14876d();
                if (m14876d != 0) {
                    InterfaceC8919h interfaceC8919h = c8920i.f37348d;
                    AbstractC3489c.m6427G(interfaceC8919h);
                    long mo1755e = interfaceC8919h.mo1755e(j10, c8920i.f37349e);
                    long j11 = c8920i.f37350f;
                    long j12 = mo1755e + j11;
                    long m14878f = c8920i.m14878f(j12);
                    if (m14878f < j10) {
                        if (m14876d != -1) {
                            AbstractC3489c.m6427G(interfaceC8919h);
                        }
                        j9 = c8920i.m14878f(j12 + 1);
                        return c7398a0.m12776a(j10, m14878f, j9);
                    }
                    j9 = m14878f;
                    return c7398a0.m12776a(j10, m14878f, j9);
                }
            }
            i8++;
            j10 = j8;
        }
        return j8;
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: c */
    public final void mo831c() {
        C0059b c0059b = this.f37365m;
        if (c0059b != null) {
            throw c0059b;
        }
        this.f37353a.mo1596c();
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: d */
    public final boolean mo832d(long j8, AbstractC0322f abstractC0322f, List list) {
        if (this.f37365m != null) {
            return false;
        }
        return this.f37362j.mo153t(j8, abstractC0322f, list);
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: e */
    public final void mo833e(AbstractC0322f abstractC0322f) {
        if (abstractC0322f instanceof C0327k) {
            int mo142i = this.f37362j.mo142i(((C0327k) abstractC0322f).f1037p);
            C8920i[] c8920iArr = this.f37361i;
            C8920i c8920i = c8920iArr[mo142i];
            if (c8920i.f37348d == null) {
                C0321e c0321e = c8920i.f37345a;
                AbstractC3489c.m6427G(c0321e);
                InterfaceC1718C interfaceC1718C = c0321e.f1032t;
                C1739k c1739k = interfaceC1718C instanceof C1739k ? (C1739k) interfaceC1718C : null;
                if (c1739k != null) {
                    AbstractC8984m abstractC8984m = c8920i.f37346b;
                    c8920iArr[mo142i] = new C8920i(c8920i.f37349e, abstractC8984m, c8920i.f37347c, c8920i.f37345a, c8920i.f37350f, new C0767b(c1739k, abstractC8984m.f37617o, 7));
                }
            }
        }
        C8925n c8925n = this.f37360h;
        if (c8925n != null) {
            long j8 = c8925n.f37380d;
            if (j8 == -9223372036854775807L || abstractC0322f.f1041t > j8) {
                c8925n.f37380d = abstractC0322f.f1041t;
            }
            c8925n.f37381e.f37388s = true;
        }
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: f */
    public final void mo834f(C7415Q c7415q, long j8, List list, C0320d c0320d) {
        long j9;
        long j10;
        List list2;
        AbstractC0328l abstractC0328l;
        C8920i[] c8920iArr;
        long j11;
        long j12;
        long j13;
        long m9300j;
        int i8;
        Object c0326j;
        long m9277V;
        long j14;
        long m9300j2;
        boolean z8;
        if (this.f37365m != null) {
            return;
        }
        long j15 = c7415q.f30485a;
        long j16 = j8 - j15;
        long m9277V2 = AbstractC5617G.m9277V(this.f37363k.m15050b(this.f37364l).f37600b) + AbstractC5617G.m9277V(this.f37363k.f37567a) + j8;
        C8925n c8925n = this.f37360h;
        if (c8925n != null) {
            C8926o c8926o = c8925n.f37381e;
            C8974c c8974c = c8926o.f37387r;
            j10 = -9223372036854775807L;
            if (!c8974c.f37570d) {
                j9 = j15;
                z8 = false;
            } else if (c8926o.f37389t) {
                j9 = j15;
                z8 = true;
            } else {
                j9 = j15;
                Map.Entry ceilingEntry = c8926o.f37386q.ceilingEntry(Long.valueOf(c8974c.f37574h));
                C8915d c8915d = c8926o.f37383n;
                if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= m9277V2) {
                    z8 = false;
                } else {
                    long longValue = ((Long) ceilingEntry.getKey()).longValue();
                    C8918g c8918g = c8915d.f37298n;
                    long j17 = c8918g.f37335Z;
                    if (j17 == -9223372036854775807L || j17 < longValue) {
                        c8918g.f37335Z = longValue;
                    }
                    z8 = true;
                }
                if (z8 && c8926o.f37388s) {
                    c8926o.f37389t = true;
                    c8926o.f37388s = false;
                    C8918g c8918g2 = c8915d.f37298n;
                    c8918g2.f37325P.removeCallbacks(c8918g2.f37318I);
                    c8918g2.m14871D();
                }
            }
            if (z8) {
                return;
            }
        } else {
            j9 = j15;
            j10 = -9223372036854775807L;
        }
        long m9277V3 = AbstractC5617G.m9277V(AbstractC5617G.m9261F(this.f37358f));
        C8974c c8974c2 = this.f37363k;
        long j18 = c8974c2.f37567a;
        long m9277V4 = j18 == j10 ? j10 : m9277V3 - AbstractC5617G.m9277V(j18 + c8974c2.m15050b(this.f37364l).f37600b);
        if (list.isEmpty()) {
            list2 = list;
            abstractC0328l = null;
        } else {
            list2 = list;
            abstractC0328l = (AbstractC0328l) list2.get(list.size() - 1);
        }
        int length = this.f37362j.length();
        InterfaceC0329m[] interfaceC0329mArr = new InterfaceC0329m[length];
        int i9 = 0;
        while (true) {
            c8920iArr = this.f37361i;
            if (i9 >= length) {
                break;
            }
            C8920i c8920i = c8920iArr[i9];
            InterfaceC8919h interfaceC8919h = c8920i.f37348d;
            C2967i c2967i = InterfaceC0329m.f1084a;
            if (interfaceC8919h == null) {
                interfaceC0329mArr[i9] = c2967i;
                j14 = m9277V4;
            } else {
                long m14874b = c8920i.m14874b(m9277V3);
                long m14875c = c8920i.m14875c(m9277V3);
                if (abstractC0328l != null) {
                    m9300j2 = abstractC0328l.mo837a();
                    j14 = m9277V4;
                } else {
                    InterfaceC8919h interfaceC8919h2 = c8920i.f37348d;
                    AbstractC3489c.m6427G(interfaceC8919h2);
                    j14 = m9277V4;
                    m9300j2 = AbstractC5617G.m9300j(interfaceC8919h2.mo1755e(j8, c8920i.f37349e) + c8920i.f37350f, m14874b, m14875c);
                }
                long j19 = m9300j2;
                if (j19 < m14874b) {
                    interfaceC0329mArr[i9] = c2967i;
                } else {
                    interfaceC0329mArr[i9] = new C8921j(m14881j(i9), j19, m14875c);
                }
            }
            i9++;
            m9277V4 = j14;
        }
        long j20 = m9277V4;
        if (!this.f37363k.f37570d || c8920iArr[0].m14876d() == 0) {
            j11 = j16;
            j12 = 0;
            j13 = j10;
        } else {
            long m14877e = c8920iArr[0].m14877e(c8920iArr[0].m14875c(m9277V3));
            C8974c c8974c3 = this.f37363k;
            long j21 = c8974c3.f37567a;
            if (j21 == j10) {
                j11 = j16;
                m9277V = j10;
            } else {
                j11 = j16;
                m9277V = m9277V3 - AbstractC5617G.m9277V(j21 + c8974c3.m15050b(this.f37364l).f37600b);
            }
            long min = Math.min(m9277V, m14877e) - j9;
            j12 = 0;
            j13 = Math.max(0L, min);
        }
        long j22 = j12;
        this.f37362j.mo143j(j9, j11, j13, list2, interfaceC0329mArr);
        int mo148o = this.f37362j.mo148o();
        SystemClock.elapsedRealtime();
        C8920i m14881j = m14881j(mo148o);
        InterfaceC8919h interfaceC8919h3 = m14881j.f37348d;
        C8973b c8973b = m14881j.f37347c;
        C0321e c0321e = m14881j.f37345a;
        AbstractC8984m abstractC8984m = m14881j.f37346b;
        if (c0321e != null) {
            C8981j c8981j = c0321e.f1033u == null ? abstractC8984m.f37619q : null;
            C8981j mo15076d = interfaceC8919h3 == null ? abstractC8984m.mo15076d() : null;
            if (c8981j != null || mo15076d != null) {
                C4711s mo146m = this.f37362j.mo146m();
                int mo147n = this.f37362j.mo147n();
                Object mo151r = this.f37362j.mo151r();
                if (c8981j != null) {
                    C8981j m15073a = c8981j.m15073a(mo15076d, c8973b.f37563a);
                    if (m15073a != null) {
                        c8981j = m15073a;
                    }
                } else {
                    mo15076d.getClass();
                    c8981j = mo15076d;
                }
                c0320d.f1023o = new C0327k(this.f37357e, AbstractC6513v.m11427v(abstractC8984m, c8973b.f37563a, c8981j, 0), mo146m, mo147n, mo151r, m14881j.f37345a);
                return;
            }
        }
        C8974c c8974c4 = this.f37363k;
        boolean z9 = c8974c4.f37570d && this.f37364l == c8974c4.f37579m.size() - 1;
        long j23 = m14881j.f37349e;
        boolean z10 = (z9 && j23 == j10) ? false : true;
        if (m14881j.m14876d() == j22) {
            c0320d.f1022n = z10;
            return;
        }
        long m14874b2 = m14881j.m14874b(m9277V3);
        long m14875c2 = m14881j.m14875c(m9277V3);
        if (z9) {
            long m14877e2 = m14881j.m14877e(m14875c2);
            z10 &= (m14877e2 - m14881j.m14878f(m14875c2)) + m14877e2 >= j23;
        }
        long j24 = m14881j.f37350f;
        if (abstractC0328l != null) {
            m9300j = abstractC0328l.mo837a();
        } else {
            AbstractC3489c.m6427G(interfaceC8919h3);
            m9300j = AbstractC5617G.m9300j(interfaceC8919h3.mo1755e(j8, j23) + j24, m14874b2, m14875c2);
        }
        long j25 = m9300j;
        if (j25 < m14874b2) {
            this.f37365m = new C0059b();
            return;
        }
        if (j25 > m14875c2 || (this.f37366n && j25 >= m14875c2)) {
            c0320d.f1022n = z10;
            return;
        }
        if (z10 && m14881j.m14878f(j25) >= j23) {
            c0320d.f1022n = true;
            return;
        }
        int min2 = (int) Math.min(this.f37359g, (m14875c2 - j25) + 1);
        int i10 = (j23 > j10 ? 1 : (j23 == j10 ? 0 : -1));
        if (i10 != 0) {
            while (min2 > 1 && m14881j.m14878f((min2 + j25) - 1) >= j23) {
                min2--;
            }
        }
        long j26 = list.isEmpty() ? j8 : j10;
        C4711s mo146m2 = this.f37362j.mo146m();
        int mo147n2 = this.f37362j.mo147n();
        Object mo151r2 = this.f37362j.mo151r();
        long m14878f = m14881j.m14878f(j25);
        AbstractC3489c.m6427G(interfaceC8919h3);
        C8981j mo1764u = interfaceC8919h3.mo1764u(j25 - j24);
        InterfaceC5884h interfaceC5884h = this.f37357e;
        if (c0321e == null) {
            c0326j = new C0330n(interfaceC5884h, AbstractC6513v.m11427v(abstractC8984m, c8973b.f37563a, mo1764u, m14881j.m14879g(j25, j20) ? 0 : 8), mo146m2, mo147n2, mo151r2, m14878f, m14881j.m14877e(j25), j25, this.f37356d, mo146m2);
        } else {
            C8981j c8981j2 = mo1764u;
            int i11 = 1;
            int i12 = 1;
            while (true) {
                i8 = i10;
                if (i11 >= min2) {
                    break;
                }
                int i13 = min2;
                AbstractC3489c.m6427G(interfaceC8919h3);
                C8981j m15073a2 = c8981j2.m15073a(interfaceC8919h3.mo1764u((j25 + i11) - j24), c8973b.f37563a);
                if (m15073a2 == null) {
                    break;
                }
                i12++;
                i11++;
                c8981j2 = m15073a2;
                i10 = i8;
                min2 = i13;
            }
            long j27 = (j25 + i12) - 1;
            long m14877e3 = m14881j.m14877e(j27);
            long j28 = (i8 == 0 || j23 > m14877e3) ? j10 : j23;
            C5889m m11427v = AbstractC6513v.m11427v(abstractC8984m, c8973b.f37563a, c8981j2, m14881j.m14879g(j27, j20) ? 0 : 8);
            long j29 = -abstractC8984m.f37617o;
            if (AbstractC4668T.m7739n(mo146m2.f18564n)) {
                j29 += m14878f;
            }
            c0326j = new C0326j(interfaceC5884h, m11427v, mo146m2, mo147n2, mo151r2, m14878f, m14877e3, j26, j28, j25, i12, j29, m14881j.f37345a);
        }
        c0320d.f1023o = c0326j;
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: g */
    public final int mo835g(long j8, List list) {
        return (this.f37365m != null || this.f37362j.length() < 2) ? list.size() : this.f37362j.mo141h(j8, list);
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: h */
    public final boolean mo836h(AbstractC0322f abstractC0322f, boolean z8, C0047P c0047p, C2967i c2967i) {
        C0727i mo5260w;
        long j8;
        if (z8) {
            C8925n c8925n = this.f37360h;
            if (c8925n != null) {
                long j9 = c8925n.f37380d;
                boolean z9 = j9 != -9223372036854775807L && j9 < abstractC0322f.f1040s;
                C8926o c8926o = c8925n.f37381e;
                if (c8926o.f37387r.f37570d) {
                    if (!c8926o.f37389t) {
                        if (z9) {
                            if (c8926o.f37388s) {
                                c8926o.f37389t = true;
                                c8926o.f37388s = false;
                                C8918g c8918g = c8926o.f37383n.f37298n;
                                c8918g.f37325P.removeCallbacks(c8918g.f37318I);
                                c8918g.m14871D();
                                return true;
                            }
                        }
                    }
                    return true;
                }
            }
            boolean z10 = this.f37363k.f37570d;
            C8920i[] c8920iArr = this.f37361i;
            if (!z10 && (abstractC0322f instanceof AbstractC0328l)) {
                IOException iOException = (IOException) c0047p.f107p;
                if ((iOException instanceof C5901y) && ((C5901y) iOException).f23223q == 404) {
                    C8920i c8920i = c8920iArr[this.f37362j.mo142i(abstractC0322f.f1037p)];
                    long m14876d = c8920i.m14876d();
                    if (m14876d != -1 && m14876d != 0) {
                        InterfaceC8919h interfaceC8919h = c8920i.f37348d;
                        AbstractC3489c.m6427G(interfaceC8919h);
                        if (((AbstractC0328l) abstractC0322f).mo837a() > ((interfaceC8919h.mo1733C() + c8920i.f37350f) + m14876d) - 1) {
                            this.f37366n = true;
                            return true;
                        }
                    }
                }
            }
            C8920i c8920i2 = c8920iArr[this.f37362j.mo142i(abstractC0322f.f1037p)];
            AbstractC8318Q abstractC8318Q = c8920i2.f37346b.f37616n;
            C0064d0 c0064d0 = this.f37354b;
            C8973b m202J = c0064d0.m202J(abstractC8318Q);
            C8973b c8973b = c8920i2.f37347c;
            if (m202J == null || c8973b.equals(m202J)) {
                InterfaceC0583x interfaceC0583x = this.f37362j;
                AbstractC8318Q abstractC8318Q2 = c8920i2.f37346b.f37616n;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                int length = interfaceC0583x.length();
                int i8 = 0;
                for (int i9 = 0; i9 < length; i9++) {
                    if (interfaceC0583x.mo137d(i9, elapsedRealtime)) {
                        i8++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i10 = 0; i10 < abstractC8318Q2.size(); i10++) {
                    hashSet.add(Integer.valueOf(((C8973b) abstractC8318Q2.get(i10)).f37565c));
                }
                int size = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList m208d = c0064d0.m208d(abstractC8318Q2);
                for (int i11 = 0; i11 < m208d.size(); i11++) {
                    hashSet2.add(Integer.valueOf(((C8973b) m208d.get(i11)).f37565c));
                }
                C0726h c0726h = new C0726h(size, size - hashSet2.size(), length, i8);
                if ((c0726h.m1589a(2) || c0726h.m1589a(1)) && (mo5260w = c2967i.mo5260w(c0726h, c0047p)) != null) {
                    int i12 = mo5260w.f2552a;
                    if (c0726h.m1589a(i12)) {
                        long j10 = mo5260w.f2553b;
                        if (i12 == 2) {
                            InterfaceC0583x interfaceC0583x2 = this.f37362j;
                            return interfaceC0583x2.mo149p(interfaceC0583x2.mo142i(abstractC0322f.f1037p), j10);
                        }
                        if (i12 == 1) {
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() + j10;
                            String str = c8973b.f37564b;
                            HashMap hashMap = (HashMap) c0064d0.f163n;
                            if (hashMap.containsKey(str)) {
                                Long l8 = (Long) hashMap.get(str);
                                String str2 = AbstractC5617G.f22445a;
                                j8 = Math.max(elapsedRealtime2, l8.longValue());
                            } else {
                                j8 = elapsedRealtime2;
                            }
                            hashMap.put(str, Long.valueOf(j8));
                            int i13 = c8973b.f37565c;
                            if (i13 != Integer.MIN_VALUE) {
                                Integer valueOf = Integer.valueOf(i13);
                                HashMap hashMap2 = (HashMap) c0064d0.f164o;
                                if (hashMap2.containsKey(valueOf)) {
                                    Long l9 = (Long) hashMap2.get(valueOf);
                                    String str3 = AbstractC5617G.f22445a;
                                    elapsedRealtime2 = Math.max(elapsedRealtime2, l9.longValue());
                                }
                                hashMap2.put(valueOf, Long.valueOf(elapsedRealtime2));
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public final ArrayList m14880i() {
        List list = this.f37363k.m15050b(this.f37364l).f37601c;
        ArrayList arrayList = new ArrayList();
        for (int i8 : this.f37355c) {
            arrayList.addAll(((C8972a) list.get(i8)).f37559c);
        }
        return arrayList;
    }

    /* renamed from: j */
    public final C8920i m14881j(int i8) {
        C8920i[] c8920iArr = this.f37361i;
        C8920i c8920i = c8920iArr[i8];
        C8973b m202J = this.f37354b.m202J(c8920i.f37346b.f37616n);
        if (m202J == null || m202J.equals(c8920i.f37347c)) {
            return c8920i;
        }
        C8920i c8920i2 = new C8920i(c8920i.f37349e, c8920i.f37346b, m202J, c8920i.f37345a, c8920i.f37350f, c8920i.f37348d);
        c8920iArr[i8] = c8920i2;
        return c8920i2;
    }
}
