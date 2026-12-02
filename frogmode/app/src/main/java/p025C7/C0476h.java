package p025C7;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import p004A3.C0109A;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p034D7.C0641b;
import p034D7.C0643d;
import p077I7.C1793a;
import p085J7.C1967n;
import p136P7.AbstractC3580b;
import p136P7.AbstractC3603y;
import p136P7.C3567C;
import p136P7.C3569E;
import p136P7.C3577M;
import p136P7.C3582d;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;

/* renamed from: C7.h */
/* loaded from: classes.dex */
public final class C0476h implements Closeable, Flushable, AutoCloseable {

    /* renamed from: E */
    public static final C7047n f1672E = new C7047n("[a-z0-9_-]{1,120}");

    /* renamed from: F */
    public static final String f1673F = "CLEAN";

    /* renamed from: G */
    public static final String f1674G = "DIRTY";

    /* renamed from: H */
    public static final String f1675H = "REMOVE";

    /* renamed from: I */
    public static final String f1676I = "READ";

    /* renamed from: A */
    public boolean f1677A;

    /* renamed from: B */
    public long f1678B;

    /* renamed from: C */
    public final C0641b f1679C;

    /* renamed from: D */
    public final C0475g f1680D;

    /* renamed from: m */
    public final File f1681m;

    /* renamed from: n */
    public final long f1682n;

    /* renamed from: o */
    public final File f1683o;

    /* renamed from: p */
    public final File f1684p;

    /* renamed from: q */
    public final File f1685q;

    /* renamed from: r */
    public long f1686r;

    /* renamed from: s */
    public C3567C f1687s;

    /* renamed from: t */
    public final LinkedHashMap f1688t;

    /* renamed from: u */
    public int f1689u;

    /* renamed from: v */
    public boolean f1690v;

    /* renamed from: w */
    public boolean f1691w;

    /* renamed from: x */
    public boolean f1692x;

    /* renamed from: y */
    public boolean f1693y;

    /* renamed from: z */
    public boolean f1694z;

    public C0476h(File file, long j8, C0643d c0643d) {
        AbstractC5444k.m9028h(c0643d, "taskRunner");
        this.f1681m = file;
        this.f1682n = j8;
        this.f1688t = new LinkedHashMap(0, 0.75f, true);
        this.f1679C = c0643d.m1509e();
        this.f1680D = new C0475g(0, this, AbstractC5147m.m8448s(new StringBuilder(), AbstractC0387c.f1320h, " Cache"));
        if (j8 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f1683o = new File(file, "journal");
        this.f1684p = new File(file, "journal.tmp");
        this.f1685q = new File(file, "journal.bkp");
    }

    /* renamed from: F */
    public static void m1194F(String str) {
        if (!f1672E.m12325e(str)) {
            throw new IllegalArgumentException(AbstractC0203L.m508i('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    /* renamed from: A */
    public final synchronized void m1195A() {
        C3582d m6630h;
        try {
            C3567C c3567c = this.f1687s;
            if (c3567c != null) {
                c3567c.close();
            }
            File file = this.f1684p;
            AbstractC5444k.m9028h(file, "file");
            try {
                m6630h = AbstractC3580b.m6630h(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                m6630h = AbstractC3580b.m6630h(file);
            }
            C3567C m6624b = AbstractC3580b.m6624b(m6630h);
            try {
                m6624b.mo6556K("libcore.io.DiskLruCache");
                m6624b.mo6560s(10);
                m6624b.mo6556K("1");
                m6624b.mo6560s(10);
                m6624b.mo6557L(201105);
                m6624b.mo6560s(10);
                m6624b.mo6557L(2);
                m6624b.mo6560s(10);
                m6624b.mo6560s(10);
                Iterator it = this.f1688t.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C0473e c0473e = (C0473e) it.next();
                    if (c0473e.f1662g != null) {
                        m6624b.mo6556K(f1674G);
                        m6624b.mo6560s(32);
                        m6624b.mo6556K(c0473e.f1656a);
                        m6624b.mo6560s(10);
                    } else {
                        m6624b.mo6556K(f1673F);
                        m6624b.mo6560s(32);
                        m6624b.mo6556K(c0473e.f1656a);
                        for (long j8 : c0473e.f1657b) {
                            m6624b.mo6560s(32);
                            m6624b.mo6557L(j8);
                        }
                        m6624b.mo6560s(10);
                    }
                }
                m6624b.close();
                C1793a c1793a = C1793a.f6370a;
                if (c1793a.m3868c(this.f1683o)) {
                    c1793a.m3869d(this.f1683o, this.f1685q);
                }
                c1793a.m3869d(this.f1684p, this.f1683o);
                c1793a.m3866a(this.f1685q);
                this.f1687s = m1204q();
                this.f1690v = false;
                this.f1677A = false;
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: B */
    public final void m1196B(C0473e c0473e) {
        C3567C c3567c;
        AbstractC5444k.m9028h(c0473e, "entry");
        boolean z8 = this.f1691w;
        String str = c0473e.f1656a;
        if (!z8) {
            if (c0473e.f1663h > 0 && (c3567c = this.f1687s) != null) {
                c3567c.mo6556K(f1674G);
                c3567c.mo6560s(32);
                c3567c.mo6556K(str);
                c3567c.mo6560s(10);
                c3567c.flush();
            }
            if (c0473e.f1663h > 0 || c0473e.f1662g != null) {
                c0473e.f1661f = true;
                return;
            }
        }
        C0471c c0471c = c0473e.f1662g;
        if (c0471c != null) {
            c0471c.m1182d();
        }
        for (int i8 = 0; i8 < 2; i8++) {
            File file = (File) c0473e.f1658c.get(i8);
            AbstractC5444k.m9028h(file, "file");
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
            long j8 = this.f1686r;
            long[] jArr = c0473e.f1657b;
            this.f1686r = j8 - jArr[i8];
            jArr[i8] = 0;
        }
        this.f1689u++;
        C3567C c3567c2 = this.f1687s;
        if (c3567c2 != null) {
            c3567c2.mo6556K(f1675H);
            c3567c2.mo6560s(32);
            c3567c2.mo6556K(str);
            c3567c2.mo6560s(10);
        }
        this.f1688t.remove(str);
        if (m1203m()) {
            this.f1679C.m1499c(this.f1680D, 0L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        m1196B(r1);
     */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1197E() {
        while (this.f1686r > this.f1682n) {
            for (C0473e c0473e : this.f1688t.values()) {
                if (!c0473e.f1661f) {
                    break;
                }
            }
            return;
        }
        this.f1694z = false;
    }

    /* renamed from: b */
    public final synchronized void m1198b() {
        if (this.f1693y) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: c */
    public final synchronized void m1199c(C0471c c0471c, boolean z8) {
        AbstractC5444k.m9028h(c0471c, "editor");
        C0473e c0473e = (C0473e) c0471c.f1651c;
        if (!AbstractC5444k.m9023c(c0473e.f1662g, c0471c)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z8 && !c0473e.f1660e) {
            for (int i8 = 0; i8 < 2; i8++) {
                boolean[] zArr = (boolean[]) c0471c.f1649a;
                AbstractC5444k.m9025e(zArr);
                if (!zArr[i8]) {
                    c0471c.m1179a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i8);
                }
                File file = (File) c0473e.f1659d.get(i8);
                AbstractC5444k.m9028h(file, "file");
                if (!file.exists()) {
                    c0471c.m1179a();
                    return;
                }
            }
        }
        for (int i9 = 0; i9 < 2; i9++) {
            File file2 = (File) c0473e.f1659d.get(i9);
            if (!z8 || c0473e.f1661f) {
                AbstractC5444k.m9028h(file2, "file");
                if (!file2.delete() && file2.exists()) {
                    throw new IOException("failed to delete " + file2);
                }
            } else {
                C1793a c1793a = C1793a.f6370a;
                if (c1793a.m3868c(file2)) {
                    File file3 = (File) c0473e.f1658c.get(i9);
                    c1793a.m3869d(file2, file3);
                    long j8 = c0473e.f1657b[i9];
                    long length = file3.length();
                    c0473e.f1657b[i9] = length;
                    this.f1686r = (this.f1686r - j8) + length;
                }
            }
        }
        c0473e.f1662g = null;
        if (c0473e.f1661f) {
            m1196B(c0473e);
            return;
        }
        this.f1689u++;
        C3567C c3567c = this.f1687s;
        AbstractC5444k.m9025e(c3567c);
        if (!c0473e.f1660e && !z8) {
            this.f1688t.remove(c0473e.f1656a);
            c3567c.mo6556K(f1675H);
            c3567c.mo6560s(32);
            c3567c.mo6556K(c0473e.f1656a);
            c3567c.mo6560s(10);
            c3567c.flush();
            if (this.f1686r <= this.f1682n || m1203m()) {
                this.f1679C.m1499c(this.f1680D, 0L);
            }
        }
        c0473e.f1660e = true;
        c3567c.mo6556K(f1673F);
        c3567c.mo6560s(32);
        c3567c.mo6556K(c0473e.f1656a);
        for (long j9 : c0473e.f1657b) {
            c3567c.mo6560s(32);
            c3567c.mo6557L(j9);
        }
        c3567c.mo6560s(10);
        if (z8) {
            long j10 = this.f1678B;
            this.f1678B = 1 + j10;
            c0473e.f1664i = j10;
        }
        c3567c.flush();
        if (this.f1686r <= this.f1682n) {
        }
        this.f1679C.m1499c(this.f1680D, 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f1692x && !this.f1693y) {
                Collection values = this.f1688t.values();
                AbstractC5444k.m9027g(values, "lruEntries.values");
                for (C0473e c0473e : (C0473e[]) values.toArray(new C0473e[0])) {
                    C0471c c0471c = c0473e.f1662g;
                    if (c0471c != null) {
                        c0471c.m1182d();
                    }
                }
                m1197E();
                C3567C c3567c = this.f1687s;
                AbstractC5444k.m9025e(c3567c);
                c3567c.close();
                this.f1687s = null;
                this.f1693y = true;
                return;
            }
            this.f1693y = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: e */
    public final synchronized C0471c m1200e(long j8, String str) {
        try {
            AbstractC5444k.m9028h(str, "key");
            m1202l();
            m1198b();
            m1194F(str);
            C0473e c0473e = (C0473e) this.f1688t.get(str);
            if (j8 != -1 && (c0473e == null || c0473e.f1664i != j8)) {
                return null;
            }
            if ((c0473e != null ? c0473e.f1662g : null) != null) {
                return null;
            }
            if (c0473e != null && c0473e.f1663h != 0) {
                return null;
            }
            if (!this.f1694z && !this.f1677A) {
                C3567C c3567c = this.f1687s;
                AbstractC5444k.m9025e(c3567c);
                c3567c.mo6556K(f1674G);
                c3567c.mo6560s(32);
                c3567c.mo6556K(str);
                c3567c.mo6560s(10);
                c3567c.flush();
                if (this.f1690v) {
                    return null;
                }
                if (c0473e == null) {
                    c0473e = new C0473e(this, str);
                    this.f1688t.put(str, c0473e);
                }
                C0471c c0471c = new C0471c(this, c0473e);
                c0473e.f1662g = c0471c;
                return c0471c;
            }
            this.f1679C.m1499c(this.f1680D, 0L);
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f1692x) {
            m1198b();
            m1197E();
            C3567C c3567c = this.f1687s;
            AbstractC5444k.m9025e(c3567c);
            c3567c.flush();
        }
    }

    /* renamed from: i */
    public final synchronized C0474f m1201i(String str) {
        AbstractC5444k.m9028h(str, "key");
        m1202l();
        m1198b();
        m1194F(str);
        C0473e c0473e = (C0473e) this.f1688t.get(str);
        if (c0473e == null) {
            return null;
        }
        C0474f m1189a = c0473e.m1189a();
        if (m1189a == null) {
            return null;
        }
        this.f1689u++;
        C3567C c3567c = this.f1687s;
        AbstractC5444k.m9025e(c3567c);
        c3567c.mo6556K(f1676I);
        c3567c.mo6560s(32);
        c3567c.mo6556K(str);
        c3567c.mo6560s(10);
        if (m1203m()) {
            this.f1679C.m1499c(this.f1680D, 0L);
        }
        return m1189a;
    }

    /* renamed from: l */
    public final synchronized void m1202l() {
        C3582d m6630h;
        boolean z8;
        try {
            byte[] bArr = AbstractC0387c.f1313a;
            if (this.f1692x) {
                return;
            }
            C1793a c1793a = C1793a.f6370a;
            if (c1793a.m3868c(this.f1685q)) {
                if (c1793a.m3868c(this.f1683o)) {
                    c1793a.m3866a(this.f1685q);
                } else {
                    c1793a.m3869d(this.f1685q, this.f1683o);
                }
            }
            File file = this.f1685q;
            AbstractC5444k.m9028h(file, "file");
            c1793a.getClass();
            AbstractC5444k.m9028h(file, "file");
            try {
                m6630h = AbstractC3580b.m6630h(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                m6630h = AbstractC3580b.m6630h(file);
            }
            try {
                try {
                    c1793a.m3866a(file);
                    m6630h.close();
                    z8 = true;
                } finally {
                }
            } catch (IOException unused2) {
                m6630h.close();
                c1793a.m3866a(file);
                z8 = false;
            }
            this.f1691w = z8;
            File file2 = this.f1683o;
            AbstractC5444k.m9028h(file2, "file");
            if (file2.exists()) {
                try {
                    m1206u();
                    m1205t();
                    this.f1692x = true;
                    return;
                } catch (IOException e3) {
                    C1967n c1967n = C1967n.f7104a;
                    C1967n c1967n2 = C1967n.f7104a;
                    String str = "DiskLruCache " + this.f1681m + " is corrupt: " + e3.getMessage() + ", removing";
                    c1967n2.getClass();
                    C1967n.m4131i(5, str, e3);
                    try {
                        close();
                        C1793a.f6370a.m3867b(this.f1681m);
                        this.f1693y = false;
                    } catch (Throwable th) {
                        this.f1693y = false;
                        throw th;
                    }
                }
            }
            m1195A();
            this.f1692x = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: m */
    public final boolean m1203m() {
        int i8 = this.f1689u;
        return i8 >= 2000 && i8 >= this.f1688t.size();
    }

    /* renamed from: q */
    public final C3567C m1204q() {
        C3582d c3582d;
        int i8 = 1;
        File file = this.f1683o;
        AbstractC5444k.m9028h(file, "file");
        try {
            Logger logger = AbstractC3603y.f13024a;
            c3582d = new C3582d(new FileOutputStream(file, true), i8, new C3577M());
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            Logger logger2 = AbstractC3603y.f13024a;
            c3582d = new C3582d(new FileOutputStream(file, true), i8, new C3577M());
        }
        return AbstractC3580b.m6624b(new C0477i(c3582d, new C0109A(2, this)));
    }

    /* renamed from: t */
    public final void m1205t() {
        File file = this.f1684p;
        C1793a c1793a = C1793a.f6370a;
        c1793a.m3866a(file);
        Iterator it = this.f1688t.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            AbstractC5444k.m9027g(next, "i.next()");
            C0473e c0473e = (C0473e) next;
            int i8 = 0;
            if (c0473e.f1662g == null) {
                while (i8 < 2) {
                    this.f1686r += c0473e.f1657b[i8];
                    i8++;
                }
            } else {
                c0473e.f1662g = null;
                while (i8 < 2) {
                    c1793a.m3866a((File) c0473e.f1658c.get(i8));
                    c1793a.m3866a((File) c0473e.f1659d.get(i8));
                    i8++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: u */
    public final void m1206u() {
        File file = this.f1683o;
        AbstractC5444k.m9028h(file, "file");
        C3569E m6625c = AbstractC3580b.m6625c(AbstractC3580b.m6632j(file));
        try {
            String m6562B = m6625c.m6562B(Long.MAX_VALUE);
            String m6562B2 = m6625c.m6562B(Long.MAX_VALUE);
            String m6562B3 = m6625c.m6562B(Long.MAX_VALUE);
            String m6562B4 = m6625c.m6562B(Long.MAX_VALUE);
            String m6562B5 = m6625c.m6562B(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(m6562B) || !"1".equals(m6562B2) || !AbstractC5444k.m9023c(String.valueOf(201105), m6562B3) || !AbstractC5444k.m9023c(String.valueOf(2), m6562B4) || m6562B5.length() > 0) {
                throw new IOException("unexpected journal header: [" + m6562B + ", " + m6562B2 + ", " + m6562B4 + ", " + m6562B5 + ']');
            }
            int i8 = 0;
            while (true) {
                try {
                    m1207z(m6625c.m6562B(Long.MAX_VALUE));
                    i8++;
                } catch (EOFException unused) {
                    this.f1689u = i8 - this.f1688t.size();
                    if (m6625c.m6569b()) {
                        this.f1687s = m1204q();
                    } else {
                        m1195A();
                    }
                    m6625c.close();
                    return;
                }
            }
        } finally {
        }
    }

    /* renamed from: z */
    public final void m1207z(String str) {
        String substring;
        int m12351Z0 = AbstractC7049p.m12351Z0(str, ' ', 0, 6);
        if (m12351Z0 == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i8 = m12351Z0 + 1;
        int m12351Z02 = AbstractC7049p.m12351Z0(str, ' ', i8, 4);
        LinkedHashMap linkedHashMap = this.f1688t;
        if (m12351Z02 == -1) {
            substring = str.substring(i8);
            AbstractC5444k.m9027g(substring, "this as java.lang.String).substring(startIndex)");
            String str2 = f1675H;
            if (m12351Z0 == str2.length() && AbstractC7056w.m12391I0(str, str2, false)) {
                linkedHashMap.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i8, m12351Z02);
            AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        C0473e c0473e = (C0473e) linkedHashMap.get(substring);
        if (c0473e == null) {
            c0473e = new C0473e(this, substring);
            linkedHashMap.put(substring, c0473e);
        }
        if (m12351Z02 != -1) {
            String str3 = f1673F;
            if (m12351Z0 == str3.length() && AbstractC7056w.m12391I0(str, str3, false)) {
                String substring2 = str.substring(m12351Z02 + 1);
                AbstractC5444k.m9027g(substring2, "this as java.lang.String).substring(startIndex)");
                List m12369r1 = AbstractC7049p.m12369r1(substring2, new char[]{' '}, 0, 6);
                c0473e.f1660e = true;
                c0473e.f1662g = null;
                int size = m12369r1.size();
                c0473e.f1665j.getClass();
                if (size != 2) {
                    throw new IOException("unexpected journal line: " + m12369r1);
                }
                try {
                    int size2 = m12369r1.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        c0473e.f1657b[i9] = Long.parseLong((String) m12369r1.get(i9));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    throw new IOException("unexpected journal line: " + m12369r1);
                }
            }
        }
        if (m12351Z02 == -1) {
            String str4 = f1674G;
            if (m12351Z0 == str4.length() && AbstractC7056w.m12391I0(str, str4, false)) {
                c0473e.f1662g = new C0471c(this, c0473e);
                return;
            }
        }
        if (m12351Z02 == -1) {
            String str5 = f1676I;
            if (m12351Z0 == str5.length() && AbstractC7056w.m12391I0(str, str5, false)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }
}
