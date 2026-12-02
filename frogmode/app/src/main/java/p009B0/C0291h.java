package p009B0;

import java.util.ArrayList;
import java.util.List;
import p018C0.C0428b;
import p044F0.InterfaceC1041r;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.AbstractC1398o;
import p062H0.InterfaceC1405r0;
import p085J7.AbstractC1965l;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p295i0.AbstractC7737p;
import p350o0.C10333c;
import p384s.AbstractC10834n;
import p384s.C10833m;
import p384s.C10844x;
import p392t.AbstractC10901a;

/* renamed from: B0.h */
/* loaded from: classes.dex */
public final class C0291h extends C0292i {

    /* renamed from: b */
    public final AbstractC7737p f944b;

    /* renamed from: c */
    public final C0428b f945c;

    /* renamed from: d */
    public final C10833m f946d;

    /* renamed from: e */
    public AbstractC1383g0 f947e;

    /* renamed from: f */
    public C0293j f948f;

    /* renamed from: g */
    public boolean f949g;

    /* renamed from: h */
    public boolean f950h;

    /* renamed from: i */
    public boolean f951i;

    public C0291h(AbstractC7737p abstractC7737p) {
        super(0);
        this.f944b = abstractC7737p;
        this.f945c = new C0428b(0, false);
        this.f946d = new C10833m(2);
        this.f950h = true;
        this.f951i = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v1, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    @Override // p009B0.C0292i
    /* renamed from: a */
    public final boolean mo679a(C10833m c10833m, InterfaceC1041r interfaceC1041r, C0287d c0287d, boolean z8) {
        C10833m c10833m2;
        C0428b c0428b;
        C0305v c0305v;
        boolean z9;
        C0293j c0293j;
        int i8;
        boolean z10;
        int i9;
        int i10;
        int i11;
        boolean mo679a = super.mo679a(c10833m, interfaceC1041r, c0287d, z8);
        AbstractC1398o abstractC1398o = this.f944b;
        if (!abstractC1398o.f31637y) {
            return true;
        }
        ?? r8 = 0;
        while (abstractC1398o != 0) {
            if (abstractC1398o instanceof InterfaceC1405r0) {
                this.f947e = AbstractC1965l.m4126w((InterfaceC1405r0) abstractC1398o);
            } else if ((abstractC1398o.f31627o & 16) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                AbstractC7737p abstractC7737p = abstractC1398o.f4900A;
                int i12 = 0;
                abstractC1398o = abstractC1398o;
                r8 = r8;
                while (abstractC7737p != null) {
                    if ((abstractC7737p.f31627o & 16) != 0) {
                        i12++;
                        r8 = r8;
                        if (i12 == 1) {
                            abstractC1398o = abstractC7737p;
                        } else {
                            if (r8 == 0) {
                                r8 = new C5707d(new AbstractC7737p[16]);
                            }
                            if (abstractC1398o != 0) {
                                r8.m9502b(abstractC1398o);
                                abstractC1398o = 0;
                            }
                            r8.m9502b(abstractC7737p);
                        }
                    }
                    abstractC7737p = abstractC7737p.f31630r;
                    abstractC1398o = abstractC1398o;
                    r8 = r8;
                }
                if (i12 == 1) {
                }
            }
            abstractC1398o = AbstractC1382g.m3003d(r8);
        }
        int m17398i = c10833m.m17398i();
        int i13 = 0;
        while (true) {
            c10833m2 = this.f946d;
            c0428b = this.f945c;
            if (i13 >= m17398i) {
                break;
            }
            long m17395f = c10833m.m17395f(i13);
            C0305v c0305v2 = (C0305v) c10833m.m17399j(i13);
            if (c0428b.m1015e(m17395f)) {
                long m701h = c0305v2.m701h();
                long m698e = c0305v2.m698e();
                if (C10333c.m16535h(m701h) && C10333c.m16535h(m698e)) {
                    ArrayList arrayList = new ArrayList(c0305v2.m696c().size());
                    List m696c = c0305v2.m696c();
                    z10 = mo679a;
                    int size = m696c.size();
                    i9 = m17398i;
                    int i14 = 0;
                    while (i14 < size) {
                        C0286c c0286c = (C0286c) m696c.get(i14);
                        int i15 = size;
                        int i16 = i14;
                        long m638b = c0286c.m638b();
                        if (C10333c.m16535h(m638b)) {
                            long m639c = c0286c.m639c();
                            i11 = i13;
                            AbstractC1383g0 abstractC1383g0 = this.f947e;
                            AbstractC5444k.m9025e(abstractC1383g0);
                            arrayList.add(new C0286c(m639c, abstractC1383g0.m3037S0(interfaceC1041r, m638b), c0286c.m637a()));
                        } else {
                            i11 = i13;
                        }
                        i14 = i16 + 1;
                        size = i15;
                        i13 = i11;
                    }
                    i10 = i13;
                    AbstractC1383g0 abstractC1383g02 = this.f947e;
                    AbstractC5444k.m9025e(abstractC1383g02);
                    long m3037S0 = abstractC1383g02.m3037S0(interfaceC1041r, m701h);
                    AbstractC1383g0 abstractC1383g03 = this.f947e;
                    AbstractC5444k.m9025e(abstractC1383g03);
                    c10833m2.m17396g(m17395f, C0305v.m694b(c0305v2, abstractC1383g03.m3037S0(interfaceC1041r, m698e), m3037S0, arrayList));
                } else {
                    z10 = mo679a;
                    i9 = m17398i;
                    i10 = i13;
                }
            } else {
                z10 = mo679a;
                i9 = m17398i;
                i10 = i13;
            }
            i13 = i10 + 1;
            mo679a = z10;
            m17398i = i9;
        }
        boolean z11 = mo679a;
        if (c10833m2.m17398i() == 0) {
            c0428b.m1014d();
            this.f952a.m9507g();
            return true;
        }
        int m1018h = c0428b.m1018h();
        while (true) {
            m1018h--;
            if (-1 >= m1018h) {
                break;
            }
            long m1017g = c0428b.m1017g(m1018h);
            if (c10833m.f46056m) {
                int i17 = c10833m.f46059p;
                long[] jArr = c10833m.f46057n;
                Object[] objArr = c10833m.f46058o;
                int i18 = 0;
                for (int i19 = 0; i19 < i17; i19++) {
                    Object obj = objArr[i19];
                    if (obj != AbstractC10834n.f46060a) {
                        if (i19 != i18) {
                            jArr[i18] = jArr[i19];
                            objArr[i18] = obj;
                            objArr[i19] = null;
                        }
                        i18++;
                    }
                }
                c10833m.f46056m = false;
                c10833m.f46059p = i18;
            }
            if (AbstractC10901a.m17735b(c10833m.f46057n, c10833m.f46059p, m1017g) < 0) {
                c0428b.m1022l(m1018h);
            }
        }
        ArrayList arrayList2 = new ArrayList(c10833m2.m17398i());
        int m17398i2 = c10833m2.m17398i();
        for (int i20 = 0; i20 < m17398i2; i20++) {
            arrayList2.add(c10833m2.m17399j(i20));
        }
        C0293j c0293j2 = new C0293j(arrayList2, c0287d);
        int size2 = arrayList2.size();
        int i21 = 0;
        while (true) {
            if (i21 >= size2) {
                c0305v = null;
                break;
            }
            ?? r52 = arrayList2.get(i21);
            if (c0287d.m642c(((C0305v) r52).m697d())) {
                c0305v = r52;
                break;
            }
            i21++;
        }
        C0305v c0305v3 = c0305v;
        if (c0305v3 != null) {
            if (!z8) {
                this.f950h = false;
            } else if (!this.f950h && (c0305v3.m699f() || c0305v3.m702i())) {
                AbstractC5444k.m9025e(this.f947e);
                this.f950h = !AbstractC0277H.m603h(c0305v3, r3.f3640o);
            }
            boolean z12 = this.f950h;
            boolean z13 = this.f949g;
            if (z12 == z13 || !((i8 = c0293j2.f956d) == 3 || i8 == 4 || i8 == 5)) {
                int i22 = c0293j2.f956d;
                if (i22 == 4 && z13 && !this.f951i) {
                    c0293j2.f956d = 3;
                } else if (i22 == 5 && z12 && c0305v3.m699f()) {
                    c0293j2.f956d = 3;
                }
            } else {
                c0293j2.f956d = z12 ? 4 : 5;
            }
        }
        if (!z11 && c0293j2.f956d == 3 && (c0293j = this.f948f) != null) {
            ?? r12 = c0293j.f953a;
            int size3 = r12.size();
            ?? r42 = c0293j2.f953a;
            if (size3 == r42.size()) {
                int size4 = r42.size();
                for (int i23 = 0; i23 < size4; i23++) {
                    if (C10333c.m16530c(((C0305v) r12.get(i23)).m698e(), ((C0305v) r42.get(i23)).m698e())) {
                    }
                }
                z9 = false;
                this.f948f = c0293j2;
                return z9;
            }
        }
        z9 = true;
        this.f948f = c0293j2;
        return z9;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p009B0.C0292i
    /* renamed from: c */
    public final void mo680c(C0287d c0287d) {
        super.mo680c(c0287d);
        C0293j c0293j = this.f948f;
        if (c0293j == null) {
            return;
        }
        this.f949g = this.f950h;
        ?? r12 = c0293j.f953a;
        int size = r12.size();
        for (int i8 = 0; i8 < size; i8++) {
            C0305v c0305v = (C0305v) r12.get(i8);
            boolean m699f = c0305v.m699f();
            boolean m642c = c0287d.m642c(c0305v.m697d());
            boolean z8 = this.f950h;
            if ((!m699f && !m642c) || (!m699f && !z8)) {
                this.f945c.m1021k(c0305v.m697d());
            }
        }
        this.f950h = false;
        this.f951i = c0293j.f956d == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [Y.d] */
    /* renamed from: f */
    public final void m681f() {
        C5707d c5707d = this.f952a;
        int i8 = c5707d.f22632o;
        if (i8 > 0) {
            Object[] objArr = c5707d.f22630m;
            int i9 = 0;
            do {
                ((C0291h) objArr[i9]).m681f();
                i9++;
            } while (i9 < i8);
        }
        AbstractC1398o abstractC1398o = this.f944b;
        ?? r42 = 0;
        while (abstractC1398o != 0) {
            if (abstractC1398o instanceof InterfaceC1405r0) {
                ((InterfaceC1405r0) abstractC1398o).mo632W();
            } else if ((abstractC1398o.f31627o & 16) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                AbstractC7737p abstractC7737p = abstractC1398o.f4900A;
                int i10 = 0;
                abstractC1398o = abstractC1398o;
                r42 = r42;
                while (abstractC7737p != null) {
                    if ((abstractC7737p.f31627o & 16) != 0) {
                        i10++;
                        r42 = r42;
                        if (i10 == 1) {
                            abstractC1398o = abstractC7737p;
                        } else {
                            if (r42 == 0) {
                                r42 = new C5707d(new AbstractC7737p[16]);
                            }
                            if (abstractC1398o != 0) {
                                r42.m9502b(abstractC1398o);
                                abstractC1398o = 0;
                            }
                            r42.m9502b(abstractC7737p);
                        }
                    }
                    abstractC7737p = abstractC7737p.f31630r;
                    abstractC1398o = abstractC1398o;
                    r42 = r42;
                }
                if (i10 == 1) {
                }
            }
            abstractC1398o = AbstractC1382g.m3003d(r42);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* renamed from: g */
    public final boolean m682g(C0287d c0287d) {
        C5707d c5707d;
        int i8;
        C10833m c10833m = this.f946d;
        boolean z8 = false;
        int i9 = 0;
        z8 = false;
        if (!(c10833m.m17398i() == 0)) {
            AbstractC7737p abstractC7737p = this.f944b;
            if (abstractC7737p.f31637y) {
                C0293j c0293j = this.f948f;
                AbstractC5444k.m9025e(c0293j);
                AbstractC1383g0 abstractC1383g0 = this.f947e;
                AbstractC5444k.m9025e(abstractC1383g0);
                long j8 = abstractC1383g0.f3640o;
                AbstractC1398o abstractC1398o = abstractC7737p;
                ?? r9 = 0;
                while (abstractC1398o != 0) {
                    if (abstractC1398o instanceof InterfaceC1405r0) {
                        ((InterfaceC1405r0) abstractC1398o).mo629B(c0293j, EnumC0294k.f959o, j8);
                    } else if ((abstractC1398o.f31627o & 16) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                        AbstractC7737p abstractC7737p2 = abstractC1398o.f4900A;
                        int i10 = 0;
                        abstractC1398o = abstractC1398o;
                        r9 = r9;
                        while (abstractC7737p2 != null) {
                            if ((abstractC7737p2.f31627o & 16) != 0) {
                                i10++;
                                r9 = r9;
                                if (i10 == 1) {
                                    abstractC1398o = abstractC7737p2;
                                } else {
                                    if (r9 == 0) {
                                        r9 = new C5707d(new AbstractC7737p[16]);
                                    }
                                    if (abstractC1398o != 0) {
                                        r9.m9502b(abstractC1398o);
                                        abstractC1398o = 0;
                                    }
                                    r9.m9502b(abstractC7737p2);
                                }
                            }
                            abstractC7737p2 = abstractC7737p2.f31630r;
                            abstractC1398o = abstractC1398o;
                            r9 = r9;
                        }
                        if (i10 == 1) {
                        }
                    }
                    abstractC1398o = AbstractC1382g.m3003d(r9);
                }
                if (abstractC7737p.f31637y && (i8 = (c5707d = this.f952a).f22632o) > 0) {
                    Object[] objArr = c5707d.f22630m;
                    do {
                        ((C0291h) objArr[i9]).m682g(c0287d);
                        i9++;
                    } while (i9 < i8);
                }
                z8 = true;
            }
        }
        mo680c(c0287d);
        c10833m.m17391b();
        this.f947e = null;
        return z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r0v5, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* renamed from: h */
    public final boolean m683h(C0287d c0287d, boolean z8) {
        C5707d c5707d;
        int i8;
        if (!(this.f946d.m17398i() == 0)) {
            AbstractC1398o abstractC1398o = this.f944b;
            if (abstractC1398o.f31637y) {
                C0293j c0293j = this.f948f;
                AbstractC5444k.m9025e(c0293j);
                AbstractC1383g0 abstractC1383g0 = this.f947e;
                AbstractC5444k.m9025e(abstractC1383g0);
                long j8 = abstractC1383g0.f3640o;
                AbstractC1398o abstractC1398o2 = abstractC1398o;
                ?? r8 = 0;
                while (abstractC1398o2 != 0) {
                    if (abstractC1398o2 instanceof InterfaceC1405r0) {
                        ((InterfaceC1405r0) abstractC1398o2).mo629B(c0293j, EnumC0294k.f957m, j8);
                    } else if ((abstractC1398o2.f31627o & 16) != 0 && (abstractC1398o2 instanceof AbstractC1398o)) {
                        AbstractC7737p abstractC7737p = abstractC1398o2.f4900A;
                        int i9 = 0;
                        abstractC1398o2 = abstractC1398o2;
                        r8 = r8;
                        while (abstractC7737p != null) {
                            if ((abstractC7737p.f31627o & 16) != 0) {
                                i9++;
                                r8 = r8;
                                if (i9 == 1) {
                                    abstractC1398o2 = abstractC7737p;
                                } else {
                                    if (r8 == 0) {
                                        r8 = new C5707d(new AbstractC7737p[16]);
                                    }
                                    if (abstractC1398o2 != 0) {
                                        r8.m9502b(abstractC1398o2);
                                        abstractC1398o2 = 0;
                                    }
                                    r8.m9502b(abstractC7737p);
                                }
                            }
                            abstractC7737p = abstractC7737p.f31630r;
                            abstractC1398o2 = abstractC1398o2;
                            r8 = r8;
                        }
                        if (i9 == 1) {
                        }
                    }
                    abstractC1398o2 = AbstractC1382g.m3003d(r8);
                }
                if (abstractC1398o.f31637y && (i8 = (c5707d = this.f952a).f22632o) > 0) {
                    Object[] objArr = c5707d.f22630m;
                    int i10 = 0;
                    do {
                        C0291h c0291h = (C0291h) objArr[i10];
                        AbstractC5444k.m9025e(this.f947e);
                        c0291h.m683h(c0287d, z8);
                        i10++;
                    } while (i10 < i8);
                }
                if (abstractC1398o.f31637y) {
                    ?? r14 = 0;
                    while (abstractC1398o != 0) {
                        if (abstractC1398o instanceof InterfaceC1405r0) {
                            ((InterfaceC1405r0) abstractC1398o).mo629B(c0293j, EnumC0294k.f958n, j8);
                        } else if ((abstractC1398o.f31627o & 16) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                            AbstractC7737p abstractC7737p2 = abstractC1398o.f4900A;
                            int i11 = 0;
                            abstractC1398o = abstractC1398o;
                            r14 = r14;
                            while (abstractC7737p2 != null) {
                                if ((abstractC7737p2.f31627o & 16) != 0) {
                                    i11++;
                                    r14 = r14;
                                    if (i11 == 1) {
                                        abstractC1398o = abstractC7737p2;
                                    } else {
                                        if (r14 == 0) {
                                            r14 = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC1398o != 0) {
                                            r14.m9502b(abstractC1398o);
                                            abstractC1398o = 0;
                                        }
                                        r14.m9502b(abstractC7737p2);
                                    }
                                }
                                abstractC7737p2 = abstractC7737p2.f31630r;
                                abstractC1398o = abstractC1398o;
                                r14 = r14;
                            }
                            if (i11 == 1) {
                            }
                        }
                        abstractC1398o = AbstractC1382g.m3003d(r14);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final void m684i(long j8, C10844x c10844x) {
        C0428b c0428b = this.f945c;
        if (c0428b.m1015e(j8) && c10844x.m17455b(this) < 0) {
            c0428b.m1020j(j8);
            this.f946d.m17397h(j8);
        }
        C5707d c5707d = this.f952a;
        int i8 = c5707d.f22632o;
        if (i8 > 0) {
            Object[] objArr = c5707d.f22630m;
            int i9 = 0;
            do {
                ((C0291h) objArr[i9]).m684i(j8, c10844x);
                i9++;
            } while (i9 < i8);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f944b + ", children=" + this.f952a + ", pointerIds=" + this.f945c + ')';
    }
}
