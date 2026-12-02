package p144Q7;

import java.util.ArrayList;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p100L4.C2792A;
import p136P7.C3565A;
import p136P7.C3588j;
import p136P7.C3591m;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: Q7.c */
/* loaded from: classes.dex */
public abstract class AbstractC3707c {

    /* renamed from: a */
    public static final C3591m f13433a;

    /* renamed from: b */
    public static final C3591m f13434b;

    /* renamed from: c */
    public static final C3591m f13435c;

    /* renamed from: d */
    public static final C3591m f13436d;

    /* renamed from: e */
    public static final C3591m f13437e;

    static {
        C3591m c3591m = C3591m.f12992p;
        f13433a = C2792A.m5107l("/");
        f13434b = C2792A.m5107l("\\");
        f13435c = C2792A.m5107l("/\\");
        f13436d = C2792A.m5107l(".");
        f13437e = C2792A.m5107l("..");
    }

    /* renamed from: a */
    public static final int m6873a(C3565A c3565a) {
        if (c3565a.f12930m.mo6594e() != 0) {
            C3591m c3591m = c3565a.f12930m;
            if (c3591m.mo6598j(0) != 47) {
                if (c3591m.mo6598j(0) == 92) {
                    if (c3591m.mo6594e() > 2 && c3591m.mo6598j(1) == 92) {
                        C3591m c3591m2 = f13434b;
                        AbstractC5444k.m9028h(c3591m2, "other");
                        int mo6596g = c3591m.mo6596g(2, c3591m2.f12993m);
                        return mo6596g == -1 ? c3591m.mo6594e() : mo6596g;
                    }
                } else if (c3591m.mo6594e() > 2 && c3591m.mo6598j(1) == 58 && c3591m.mo6598j(2) == 92) {
                    char mo6598j = (char) c3591m.mo6598j(0);
                    if ('a' <= mo6598j && mo6598j < '{') {
                        return 3;
                    }
                    if ('A' <= mo6598j && mo6598j < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* renamed from: b */
    public static final C3565A m6874b(C3565A c3565a, C3565A c3565a2, boolean z8) {
        AbstractC5444k.m9028h(c3565a, "<this>");
        AbstractC5444k.m9028h(c3565a2, "child");
        if (m6873a(c3565a2) != -1 || c3565a2.m6555g() != null) {
            return c3565a2;
        }
        C3591m m6875c = m6875c(c3565a);
        if (m6875c == null && (m6875c = m6875c(c3565a2)) == null) {
            m6875c = m6878f(C3565A.f12929n);
        }
        C3588j c3588j = new C3588j();
        c3588j.m6654W(c3565a.f12930m);
        if (c3588j.f12991n > 0) {
            c3588j.m6654W(m6875c);
        }
        c3588j.m6654W(c3565a2.f12930m);
        return m6876d(c3588j, z8);
    }

    /* renamed from: c */
    public static final C3591m m6875c(C3565A c3565a) {
        C3591m c3591m = c3565a.f12930m;
        C3591m c3591m2 = f13433a;
        if (C3591m.m6675h(c3591m, c3591m2) != -1) {
            return c3591m2;
        }
        C3591m c3591m3 = f13434b;
        if (C3591m.m6675h(c3565a.f12930m, c3591m3) != -1) {
            return c3591m3;
        }
        return null;
    }

    /* renamed from: d */
    public static final C3565A m6876d(C3588j c3588j, boolean z8) {
        long j8;
        C3591m c3591m;
        C3591m c3591m2;
        char m6669l;
        C3591m c3591m3;
        C3591m m6641B;
        C3588j c3588j2 = new C3588j();
        C3591m c3591m4 = null;
        int i8 = 0;
        while (true) {
            j8 = 0;
            if (!c3588j.m6671q(0L, f13433a)) {
                c3591m = f13434b;
                if (!c3588j.m6671q(0L, c3591m)) {
                    break;
                }
            }
            byte m6674z = c3588j.m6674z();
            if (c3591m4 == null) {
                c3591m4 = m6877e(m6674z);
            }
            i8++;
        }
        boolean z9 = i8 >= 2 && AbstractC5444k.m9023c(c3591m4, c3591m);
        C3591m c3591m5 = f13435c;
        if (z9) {
            AbstractC5444k.m9025e(c3591m4);
            c3588j2.m6654W(c3591m4);
            c3588j2.m6654W(c3591m4);
        } else if (i8 > 0) {
            AbstractC5444k.m9025e(c3591m4);
            c3588j2.m6654W(c3591m4);
        } else {
            long m6670m = c3588j.m6670m(c3591m5);
            if (c3591m4 == null) {
                c3591m4 = m6670m == -1 ? m6878f(C3565A.f12929n) : m6877e(c3588j.m6669l(m6670m));
            }
            if (AbstractC5444k.m9023c(c3591m4, c3591m)) {
                c3591m2 = c3591m4;
                if (c3588j.f12991n >= 2 && c3588j.m6669l(1L) == 58 && (('a' <= (m6669l = (char) c3588j.m6669l(0L)) && m6669l < '{') || ('A' <= m6669l && m6669l < '['))) {
                    if (m6670m == 2) {
                        c3588j2.mo1208x(c3588j, 3L);
                    } else {
                        c3588j2.mo1208x(c3588j, 2L);
                    }
                }
            } else {
                c3591m2 = c3591m4;
            }
            c3591m4 = c3591m2;
        }
        boolean z10 = c3588j2.f12991n > 0;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean m6668i = c3588j.m6668i();
            c3591m3 = f13436d;
            if (m6668i) {
                break;
            }
            long j9 = j8;
            long m6670m2 = c3588j.m6670m(c3591m5);
            if (m6670m2 == -1) {
                m6641B = c3588j.m6641B(c3588j.f12991n);
            } else {
                m6641B = c3588j.m6641B(m6670m2);
                c3588j.m6674z();
            }
            C3591m c3591m6 = f13437e;
            if (AbstractC5444k.m9023c(m6641B, c3591m6)) {
                if (!z10 || !arrayList.isEmpty()) {
                    if (!z8 || (!z10 && (arrayList.isEmpty() || AbstractC5444k.m9023c(AbstractC1147p.m2307S0(arrayList), c3591m6)))) {
                        arrayList.add(m6641B);
                    } else if ((!z9 || arrayList.size() != 1) && !arrayList.isEmpty()) {
                        arrayList.remove(AbstractC1148q.m2344g0(arrayList));
                    }
                }
            } else if (!AbstractC5444k.m9023c(m6641B, c3591m3) && !AbstractC5444k.m9023c(m6641B, C3591m.f12992p)) {
                arrayList.add(m6641B);
            }
            j8 = j9;
        }
        long j10 = j8;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (i9 > 0) {
                c3588j2.m6654W(c3591m4);
            }
            c3588j2.m6654W((C3591m) arrayList.get(i9));
        }
        if (c3588j2.f12991n == j10) {
            c3588j2.m6654W(c3591m3);
        }
        return new C3565A(c3588j2.m6641B(c3588j2.f12991n));
    }

    /* renamed from: e */
    public static final C3591m m6877e(byte b8) {
        if (b8 == 47) {
            return f13433a;
        }
        if (b8 == 92) {
            return f13434b;
        }
        throw new IllegalArgumentException(AbstractC10303E.m16467u(b8, "not a directory separator: "));
    }

    /* renamed from: f */
    public static final C3591m m6878f(String str) {
        if (AbstractC5444k.m9023c(str, "/")) {
            return f13433a;
        }
        if (AbstractC5444k.m9023c(str, "\\")) {
            return f13434b;
        }
        throw new IllegalArgumentException(AbstractC5147m.m8427F("not a directory separator: ", str));
    }
}
