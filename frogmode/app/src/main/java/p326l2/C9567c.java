package p326l2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p003A2.C0052V;
import p003A2.C0064d0;
import p037E2.InterfaceC0736r;
import p038E3.C0767b;
import p072I2.C1739k;
import p172U1.C4662M;
import p199X1.AbstractC5617G;
import p236b2.C6319e;
import p236b2.C6320f;
import p247c4.AbstractC6513v;
import p308j2.InterfaceC8919h;
import p317k2.AbstractC8984m;
import p317k2.C8972a;
import p317k2.C8973b;
import p317k2.C8974c;
import p317k2.C8979h;
import p317k2.C8981j;
import p395t2.AbstractC10977C;
import p395t2.C10975A;
import p395t2.InterfaceC10998u;

/* renamed from: l2.c */
/* loaded from: classes3.dex */
public final class C9567c extends AbstractC10977C {

    /* renamed from: m */
    public final C0064d0 f40312m;

    public C9567c(C4662M c4662m, InterfaceC0736r interfaceC0736r, C6319e c6319e, Executor executor, long j8, long j9) {
        super(c4662m, interfaceC0736r, c6319e, executor, j8, j9);
        this.f40312m = new C0064d0(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0169 A[SYNTHETIC] */
    @Override // p395t2.AbstractC10977C
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList mo15867e(C6320f c6320f, InterfaceC10998u interfaceC10998u, boolean z8) {
        C8974c c8974c;
        C8972a c8972a;
        int i8;
        C8979h c8979h;
        long j8;
        int i9;
        InterfaceC8919h mo15075b;
        C1739k c1739k;
        InterfaceC8919h c0767b;
        long j9;
        C9567c c9567c = this;
        boolean z9 = z8;
        C8974c c8974c2 = (C8974c) interfaceC10998u;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < c8974c2.f37579m.size()) {
            C8979h m15050b = c8974c2.m15050b(i10);
            long m9277V = AbstractC5617G.m9277V(m15050b.f37600b);
            long m15052d = c8974c2.m15052d(i10);
            long j10 = c9567c.f46620a;
            if (m15052d == -9223372036854775807L || m9277V + m15052d > j10) {
                long j11 = c9567c.f46621b;
                if (j11 != -9223372036854775807L && m9277V >= j10 + j11) {
                    break;
                }
                int i11 = 0;
                while (true) {
                    List list = m15050b.f37601c;
                    c8974c = c8974c2;
                    if (i11 >= list.size()) {
                        break;
                    }
                    C8972a c8972a2 = (C8972a) list.get(i11);
                    int i12 = i11;
                    int i13 = 0;
                    while (i13 < c8972a2.f37559c.size()) {
                        AbstractC8984m abstractC8984m = (AbstractC8984m) c8972a2.f37559c.get(i13);
                        int i14 = i13;
                        try {
                            i9 = c8972a2.f37558b;
                            mo15075b = abstractC8984m.mo15075b();
                        } catch (IOException e3) {
                            e = e3;
                            c8972a = c8972a2;
                        }
                        if (mo15075b != null) {
                            c8972a = c8972a2;
                            c0767b = mo15075b;
                            i8 = i10;
                        } else {
                            c8972a = c8972a2;
                            try {
                                i8 = i10;
                                try {
                                    c1739k = (C1739k) c9567c.m17901c(new C9565a(c6320f, i9, abstractC8984m), z9);
                                } catch (IOException e8) {
                                    e = e8;
                                    c8979h = m15050b;
                                    j8 = m9277V;
                                    if (z8) {
                                        throw e;
                                    }
                                    i13 = i14 + 1;
                                    c9567c = this;
                                    z9 = z8;
                                    c8972a2 = c8972a;
                                    i10 = i8;
                                    m15050b = c8979h;
                                    m9277V = j8;
                                }
                            } catch (IOException e9) {
                                e = e9;
                                i8 = i10;
                                c8979h = m15050b;
                                j8 = m9277V;
                                if (z8) {
                                }
                            }
                            if (c1739k == null) {
                                c0767b = null;
                            } else {
                                c8979h = m15050b;
                                try {
                                    c0767b = new C0767b(c1739k, abstractC8984m.f37617o, 7);
                                } catch (IOException e10) {
                                    e = e10;
                                    j8 = m9277V;
                                    if (z8) {
                                    }
                                }
                                if (c0767b == null) {
                                    long mo1734E = c0767b.mo1734E(m15052d);
                                    if (mo1734E == -1) {
                                        throw new C0052V("Unbounded segment index");
                                    }
                                    C8973b m202J = c9567c.f40312m.m202J(abstractC8984m.f37616n);
                                    String str = AbstractC5617G.f22445a;
                                    String str2 = m202J.f37563a;
                                    C8981j c8981j = abstractC8984m.f37619q;
                                    if (c8981j != null) {
                                        arrayList.add(new C10975A(m9277V, AbstractC6513v.m11427v(abstractC8984m, str2, c8981j, 0)));
                                    }
                                    C8981j mo15076d = abstractC8984m.mo15076d();
                                    if (mo15076d != null) {
                                        arrayList.add(new C10975A(m9277V, AbstractC6513v.m11427v(abstractC8984m, str2, mo15076d, 0)));
                                    }
                                    long j12 = j10 - m9277V;
                                    if (j11 != -9223372036854775807L) {
                                        j8 = m9277V;
                                        j9 = j12 + j11;
                                    } else {
                                        j8 = m9277V;
                                        j9 = -9223372036854775807L;
                                    }
                                    long mo1733C = (z8 || j12 <= 0) ? c0767b.mo1733C() : c0767b.mo1755e(j12, m15052d);
                                    for (long mo1733C2 = (j9 == -9223372036854775807L || z8 || j9 >= j8 + m15052d) ? (c0767b.mo1733C() + mo1734E) - 1 : c0767b.mo1755e(j9, m15052d); mo1733C <= mo1733C2; mo1733C2 = mo1733C2) {
                                        arrayList.add(new C10975A(c0767b.mo1754c(mo1733C) + j8, AbstractC6513v.m11427v(abstractC8984m, str2, c0767b.mo1764u(mo1733C), 0)));
                                        mo1733C++;
                                    }
                                    i13 = i14 + 1;
                                    c9567c = this;
                                    z9 = z8;
                                    c8972a2 = c8972a;
                                    i10 = i8;
                                    m15050b = c8979h;
                                    m9277V = j8;
                                } else {
                                    j8 = m9277V;
                                    try {
                                        throw new C0052V("Missing segment index");
                                    } catch (IOException e11) {
                                        e = e11;
                                        if (z8) {
                                        }
                                    }
                                }
                            }
                        }
                        c8979h = m15050b;
                        if (c0767b == null) {
                        }
                    }
                    i11 = i12 + 1;
                    c9567c = this;
                    z9 = z8;
                    c8974c2 = c8974c;
                }
            } else {
                c8974c = c8974c2;
            }
            i10++;
            c9567c = this;
            z9 = z8;
            c8974c2 = c8974c;
        }
        return arrayList;
    }
}
