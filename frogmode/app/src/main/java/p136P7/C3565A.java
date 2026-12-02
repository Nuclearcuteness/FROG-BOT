package p136P7;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import p100L4.C2792A;
import p144Q7.AbstractC3707c;
import p195W6.AbstractC5444k;

/* renamed from: P7.A */
/* loaded from: classes.dex */
public final class C3565A implements Comparable {

    /* renamed from: n */
    public static final String f12929n;

    /* renamed from: m */
    public final C3591m f12930m;

    static {
        String str = File.separator;
        AbstractC5444k.m9027g(str, "separator");
        f12929n = str;
    }

    public C3565A(C3591m c3591m) {
        AbstractC5444k.m9028h(c3591m, "bytes");
        this.f12930m = c3591m;
    }

    /* renamed from: a */
    public final ArrayList m6549a() {
        ArrayList arrayList = new ArrayList();
        int m6873a = AbstractC3707c.m6873a(this);
        C3591m c3591m = this.f12930m;
        if (m6873a == -1) {
            m6873a = 0;
        } else if (m6873a < c3591m.mo6594e() && c3591m.mo6598j(m6873a) == 92) {
            m6873a++;
        }
        int mo6594e = c3591m.mo6594e();
        int i8 = m6873a;
        while (m6873a < mo6594e) {
            if (c3591m.mo6598j(m6873a) == 47 || c3591m.mo6598j(m6873a) == 92) {
                arrayList.add(c3591m.mo6602o(i8, m6873a));
                i8 = m6873a + 1;
            }
            m6873a++;
        }
        if (i8 < c3591m.mo6594e()) {
            arrayList.add(c3591m.mo6602o(i8, c3591m.mo6594e()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public final C3565A m6550b() {
        C3591m c3591m = AbstractC3707c.f13436d;
        C3591m c3591m2 = this.f12930m;
        if (AbstractC5444k.m9023c(c3591m2, c3591m)) {
            return null;
        }
        C3591m c3591m3 = AbstractC3707c.f13433a;
        if (AbstractC5444k.m9023c(c3591m2, c3591m3)) {
            return null;
        }
        C3591m c3591m4 = AbstractC3707c.f13434b;
        if (AbstractC5444k.m9023c(c3591m2, c3591m4)) {
            return null;
        }
        C3591m c3591m5 = AbstractC3707c.f13437e;
        c3591m2.getClass();
        AbstractC5444k.m9028h(c3591m5, "suffix");
        int mo6594e = c3591m2.mo6594e();
        byte[] bArr = c3591m5.f12993m;
        if (c3591m2.mo6601n(mo6594e - bArr.length, c3591m5, bArr.length) && (c3591m2.mo6594e() == 2 || c3591m2.mo6601n(c3591m2.mo6594e() - 3, c3591m3, 1) || c3591m2.mo6601n(c3591m2.mo6594e() - 3, c3591m4, 1))) {
            return null;
        }
        int m6676l = C3591m.m6676l(c3591m2, c3591m3);
        if (m6676l == -1) {
            m6676l = C3591m.m6676l(c3591m2, c3591m4);
        }
        if (m6676l == 2 && m6555g() != null) {
            if (c3591m2.mo6594e() == 3) {
                return null;
            }
            return new C3565A(C3591m.m6677p(c3591m2, 0, 3, 1));
        }
        if (m6676l == 1) {
            AbstractC5444k.m9028h(c3591m4, "prefix");
            if (c3591m2.mo6601n(0, c3591m4, c3591m4.mo6594e())) {
                return null;
            }
        }
        if (m6676l != -1 || m6555g() == null) {
            return m6676l == -1 ? new C3565A(c3591m) : m6676l == 0 ? new C3565A(C3591m.m6677p(c3591m2, 0, 1, 1)) : new C3565A(C3591m.m6677p(c3591m2, 0, m6676l, 1));
        }
        if (c3591m2.mo6594e() == 2) {
            return null;
        }
        return new C3565A(C3591m.m6677p(c3591m2, 0, 2, 1));
    }

    /* renamed from: c */
    public final C3565A m6551c(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "other");
        int m6873a = AbstractC3707c.m6873a(this);
        C3591m c3591m = this.f12930m;
        C3565A c3565a2 = m6873a == -1 ? null : new C3565A(c3591m.mo6602o(0, m6873a));
        int m6873a2 = AbstractC3707c.m6873a(c3565a);
        C3591m c3591m2 = c3565a.f12930m;
        if (!AbstractC5444k.m9023c(c3565a2, m6873a2 != -1 ? new C3565A(c3591m2.mo6602o(0, m6873a2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + c3565a).toString());
        }
        ArrayList m6549a = m6549a();
        ArrayList m6549a2 = c3565a.m6549a();
        int min = Math.min(m6549a.size(), m6549a2.size());
        int i8 = 0;
        while (i8 < min && AbstractC5444k.m9023c(m6549a.get(i8), m6549a2.get(i8))) {
            i8++;
        }
        if (i8 == min && c3591m.mo6594e() == c3591m2.mo6594e()) {
            return C2792A.m5111q(".");
        }
        if (m6549a2.subList(i8, m6549a2.size()).indexOf(AbstractC3707c.f13437e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + c3565a).toString());
        }
        if (AbstractC5444k.m9023c(c3591m2, AbstractC3707c.f13436d)) {
            return this;
        }
        C3588j c3588j = new C3588j();
        C3591m m6875c = AbstractC3707c.m6875c(c3565a);
        if (m6875c == null && (m6875c = AbstractC3707c.m6875c(this)) == null) {
            m6875c = AbstractC3707c.m6878f(f12929n);
        }
        int size = m6549a2.size();
        for (int i9 = i8; i9 < size; i9++) {
            c3588j.m6654W(AbstractC3707c.f13437e);
            c3588j.m6654W(m6875c);
        }
        int size2 = m6549a.size();
        while (i8 < size2) {
            c3588j.m6654W((C3591m) m6549a.get(i8));
            c3588j.m6654W(m6875c);
            i8++;
        }
        return AbstractC3707c.m6876d(c3588j, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C3565A c3565a = (C3565A) obj;
        AbstractC5444k.m9028h(c3565a, "other");
        return this.f12930m.compareTo(c3565a.f12930m);
    }

    /* renamed from: d */
    public final C3565A m6552d(String str) {
        AbstractC5444k.m9028h(str, "child");
        C3588j c3588j = new C3588j();
        c3588j.m6666f0(str);
        return AbstractC3707c.m6874b(this, AbstractC3707c.m6876d(c3588j, false), false);
    }

    /* renamed from: e */
    public final File m6553e() {
        return new File(this.f12930m.m6679s());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C3565A) && AbstractC5444k.m9023c(((C3565A) obj).f12930m, this.f12930m);
    }

    /* renamed from: f */
    public final Path m6554f() {
        Path path;
        path = Paths.get(this.f12930m.m6679s(), new String[0]);
        AbstractC5444k.m9027g(path, "get(...)");
        return path;
    }

    /* renamed from: g */
    public final Character m6555g() {
        C3591m c3591m = AbstractC3707c.f13433a;
        C3591m c3591m2 = this.f12930m;
        if (C3591m.m6675h(c3591m2, c3591m) != -1 || c3591m2.mo6594e() < 2 || c3591m2.mo6598j(1) != 58) {
            return null;
        }
        char mo6598j = (char) c3591m2.mo6598j(0);
        if (('a' > mo6598j || mo6598j >= '{') && ('A' > mo6598j || mo6598j >= '[')) {
            return null;
        }
        return Character.valueOf(mo6598j);
    }

    public final int hashCode() {
        return this.f12930m.hashCode();
    }

    public final String toString() {
        return this.f12930m.m6679s();
    }
}
