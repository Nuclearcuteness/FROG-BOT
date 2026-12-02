package p236b2;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;
import p008B.AbstractC0203L;
import p095L.C2770w;
import p129P.AbstractC3489c;
import p199X1.AbstractC5622e;

/* renamed from: b2.o */
/* loaded from: classes3.dex */
public final class C6329o {

    /* renamed from: a */
    public final int f25564a;

    /* renamed from: b */
    public final String f25565b;

    /* renamed from: c */
    public final TreeSet f25566c;

    /* renamed from: d */
    public final ArrayList f25567d;

    /* renamed from: e */
    public C6332r f25568e;

    public C6329o(int i8, String str) {
        this(i8, str, C6332r.f25574c);
    }

    /* renamed from: a */
    public final void m10895a(C6337w c6337w) {
        this.f25566c.add(c6337w);
    }

    /* renamed from: b */
    public final boolean m10896b(C2770w c2770w) {
        this.f25568e = this.f25568e.m10911a(c2770w);
        return !r2.equals(r0);
    }

    /* renamed from: c */
    public final long m10897c(long j8, long j9) {
        AbstractC3489c.m6489z(j8 >= 0);
        AbstractC3489c.m6489z(j9 >= 0);
        C6337w m10899e = m10899e(j8, j9);
        boolean z8 = m10899e.f25549p;
        long j10 = m10899e.f25548o;
        if (!z8) {
            return -Math.min(j10 != -1 ? j10 : Long.MAX_VALUE, j9);
        }
        long j11 = j8 + j9;
        long j12 = j11 >= 0 ? j11 : Long.MAX_VALUE;
        long j13 = m10899e.f25547n + j10;
        if (j13 < j12) {
            for (C6337w c6337w : this.f25566c.tailSet(m10899e, false)) {
                long j14 = c6337w.f25547n;
                if (j14 > j13) {
                    break;
                }
                j13 = Math.max(j13, j14 + c6337w.f25548o);
                if (j13 >= j12) {
                    break;
                }
            }
        }
        return Math.min(j13 - j8, j9);
    }

    /* renamed from: d */
    public final C6332r m10898d() {
        return this.f25568e;
    }

    /* renamed from: e */
    public final C6337w m10899e(long j8, long j9) {
        C6337w c6337w = new C6337w(this.f25565b, j8, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.f25566c;
        C6337w c6337w2 = (C6337w) treeSet.floor(c6337w);
        if (c6337w2 != null && c6337w2.f25547n + c6337w2.f25548o > j8) {
            return c6337w2;
        }
        C6337w c6337w3 = (C6337w) treeSet.ceiling(c6337w);
        if (c6337w3 != null) {
            long j10 = c6337w3.f25547n - j8;
            if (j9 != -1) {
                j10 = Math.min(j10, j9);
            }
            j9 = j10;
        }
        return C6337w.m10935d(j8, j9, this.f25565b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6329o.class == obj.getClass()) {
            C6329o c6329o = (C6329o) obj;
            if (this.f25564a == c6329o.f25564a && this.f25565b.equals(c6329o.f25565b) && this.f25566c.equals(c6329o.f25566c) && this.f25568e.equals(c6329o.f25568e)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final TreeSet m10900f() {
        return this.f25566c;
    }

    /* renamed from: g */
    public final boolean m10901g() {
        return this.f25566c.isEmpty();
    }

    /* renamed from: h */
    public final boolean m10902h(long j8, long j9) {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f25567d;
            if (i8 >= arrayList.size()) {
                return false;
            }
            C6328n c6328n = (C6328n) arrayList.get(i8);
            long j10 = c6328n.f25562a;
            long j11 = c6328n.f25563b;
            if (j11 == -1) {
                if (j8 >= j10) {
                    return true;
                }
            } else if (j9 != -1 && j10 <= j8 && j8 + j9 <= j10 + j11) {
                return true;
            }
            i8++;
        }
    }

    public final int hashCode() {
        return this.f25568e.hashCode() + AbstractC0203L.m503d(this.f25564a * 31, 31, this.f25565b);
    }

    /* renamed from: i */
    public final boolean m10903i() {
        return this.f25567d.isEmpty();
    }

    /* renamed from: j */
    public final boolean m10904j(long j8, long j9) {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f25567d;
            if (i8 >= arrayList.size()) {
                arrayList.add(new C6328n(j8, j9));
                return true;
            }
            C6328n c6328n = (C6328n) arrayList.get(i8);
            long j10 = c6328n.f25562a;
            if (j10 > j8) {
                if (j9 == -1 || j8 + j9 > j10) {
                    break;
                }
                i8++;
            } else {
                long j11 = c6328n.f25563b;
                if (j11 == -1 || j10 + j11 > j8) {
                    break;
                }
                i8++;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m10905k(AbstractC6325k abstractC6325k) {
        if (!this.f25566c.remove(abstractC6325k)) {
            return false;
        }
        File file = abstractC6325k.f25550q;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    /* renamed from: l */
    public final C6337w m10906l(C6337w c6337w, long j8, boolean z8) {
        long j9;
        File file;
        TreeSet treeSet = this.f25566c;
        AbstractC3489c.m6426F(treeSet.remove(c6337w));
        File file2 = c6337w.f25550q;
        file2.getClass();
        if (z8) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            j9 = j8;
            File m10936e = C6337w.m10936e(parentFile, this.f25564a, c6337w.f25547n, j9);
            if (file2.renameTo(m10936e)) {
                file = m10936e;
                AbstractC3489c.m6426F(c6337w.f25549p);
                C6337w c6337w2 = new C6337w(c6337w.f25546m, c6337w.f25547n, c6337w.f25548o, j9, file);
                treeSet.add(c6337w2);
                return c6337w2;
            }
            AbstractC5622e.m9364k("CachedContent", "Failed to rename " + file2 + " to " + m10936e);
        } else {
            j9 = j8;
        }
        file = file2;
        AbstractC3489c.m6426F(c6337w.f25549p);
        C6337w c6337w22 = new C6337w(c6337w.f25546m, c6337w.f25547n, c6337w.f25548o, j9, file);
        treeSet.add(c6337w22);
        return c6337w22;
    }

    /* renamed from: m */
    public final void m10907m(long j8) {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f25567d;
            if (i8 >= arrayList.size()) {
                throw new IllegalStateException();
            }
            if (((C6328n) arrayList.get(i8)).f25562a == j8) {
                arrayList.remove(i8);
                return;
            }
            i8++;
        }
    }

    public C6329o(int i8, String str, C6332r c6332r) {
        this.f25564a = i8;
        this.f25565b = str;
        this.f25568e = c6332r;
        this.f25566c = new TreeSet();
        this.f25567d = new ArrayList();
    }
}
