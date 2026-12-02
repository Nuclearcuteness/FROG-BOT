package p025C7;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import p004A3.C0113E;
import p136P7.AbstractC3580b;
import p136P7.C3565A;
import p136P7.C3582d;
import p136P7.C3585g;
import p136P7.InterfaceC3573I;
import p195W6.AbstractC5444k;
import p310j4.C8932b;
import p310j4.C8934d;
import p310j4.C8936f;
import p412v4.AbstractC11539e;

/* renamed from: C7.c */
/* loaded from: classes.dex */
public final class C0471c {

    /* renamed from: a */
    public Object f1649a;

    /* renamed from: b */
    public boolean f1650b;

    /* renamed from: c */
    public final Object f1651c;

    /* renamed from: d */
    public Object f1652d;

    public C0471c() {
        this.f1651c = new Object();
        this.f1649a = new ArrayList();
        this.f1652d = new ArrayList();
        this.f1650b = true;
    }

    /* renamed from: a */
    public void m1179a() {
        C0476h c0476h = (C0476h) this.f1652d;
        synchronized (c0476h) {
            try {
                if (this.f1650b) {
                    throw new IllegalStateException("Check failed.");
                }
                if (AbstractC5444k.m9023c(((C0473e) this.f1651c).f1662g, this)) {
                    c0476h.m1199c(this, false);
                }
                this.f1650b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public void m1180b() {
        C0476h c0476h = (C0476h) this.f1652d;
        synchronized (c0476h) {
            try {
                if (this.f1650b) {
                    throw new IllegalStateException("Check failed.");
                }
                if (AbstractC5444k.m9023c(((C0473e) this.f1651c).f1662g, this)) {
                    c0476h.m1199c(this, true);
                }
                this.f1650b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public void m1181c(boolean z8) {
        C8936f c8936f = (C8936f) this.f1652d;
        synchronized (c8936f) {
            try {
                if (this.f1650b) {
                    throw new IllegalStateException("editor is closed");
                }
                if (AbstractC5444k.m9023c(((C8932b) this.f1651c).f37436g, this)) {
                    C8936f.m14894b(c8936f, this, z8);
                }
                this.f1650b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public void m1182d() {
        C0473e c0473e = (C0473e) this.f1651c;
        if (AbstractC5444k.m9023c(c0473e.f1662g, this)) {
            C0476h c0476h = (C0476h) this.f1652d;
            if (c0476h.f1691w) {
                c0476h.m1199c(this, false);
            } else {
                c0473e.f1661f = true;
            }
        }
    }

    /* renamed from: e */
    public C3565A m1183e(int i8) {
        C3565A c3565a;
        C8936f c8936f = (C8936f) this.f1652d;
        synchronized (c8936f) {
            if (this.f1650b) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.f1649a)[i8] = true;
            Object obj = ((C8932b) this.f1651c).f37433d.get(i8);
            C8934d c8934d = c8936f.f37446B;
            C3565A c3565a2 = (C3565A) obj;
            if (!c8934d.m6681c(c3565a2)) {
                AbstractC11539e.m18813a(c8934d.mo6620h(c3565a2));
            }
            c3565a = (C3565A) obj;
        }
        return c3565a;
    }

    /* renamed from: f */
    public int[] m1184f() {
        synchronized (this) {
            try {
                if (!this.f1650b) {
                    return null;
                }
                long[] jArr = (long[]) this.f1651c;
                int length = jArr.length;
                int i8 = 0;
                int i9 = 0;
                while (i8 < length) {
                    int i10 = i9 + 1;
                    int i11 = 1;
                    boolean z8 = jArr[i8] > 0;
                    boolean[] zArr = (boolean[]) this.f1649a;
                    if (z8 != zArr[i9]) {
                        int[] iArr = (int[]) this.f1652d;
                        if (!z8) {
                            i11 = 2;
                        }
                        iArr[i9] = i11;
                    } else {
                        ((int[]) this.f1652d)[i9] = 0;
                    }
                    zArr[i9] = z8;
                    i8++;
                    i9 = i10;
                }
                this.f1650b = false;
                return (int[]) ((int[]) this.f1652d).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public boolean m1185g() {
        boolean z8;
        synchronized (this.f1651c) {
            z8 = this.f1650b;
        }
        return z8;
    }

    /* renamed from: h */
    public InterfaceC3573I m1186h(int i8) {
        C3582d m6630h;
        C0476h c0476h = (C0476h) this.f1652d;
        synchronized (c0476h) {
            try {
                if (this.f1650b) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!AbstractC5444k.m9023c(((C0473e) this.f1651c).f1662g, this)) {
                    return new C3585g();
                }
                if (!((C0473e) this.f1651c).f1660e) {
                    boolean[] zArr = (boolean[]) this.f1649a;
                    AbstractC5444k.m9025e(zArr);
                    zArr[i8] = true;
                }
                File file = (File) ((C0473e) this.f1651c).f1659d.get(i8);
                try {
                    AbstractC5444k.m9028h(file, "file");
                    try {
                        m6630h = AbstractC3580b.m6630h(file);
                    } catch (FileNotFoundException unused) {
                        file.getParentFile().mkdirs();
                        m6630h = AbstractC3580b.m6630h(file);
                    }
                    return new C0477i(m6630h, new C0113E(c0476h, 3, this));
                } catch (FileNotFoundException unused2) {
                    return new C3585g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public boolean m1187i(int... iArr) {
        boolean z8;
        AbstractC5444k.m9028h(iArr, "tableIds");
        synchronized (this) {
            z8 = false;
            for (int i8 : iArr) {
                long[] jArr = (long[]) this.f1651c;
                long j8 = jArr[i8];
                jArr[i8] = 1 + j8;
                if (j8 == 0) {
                    z8 = true;
                    this.f1650b = true;
                }
            }
        }
        return z8;
    }

    /* renamed from: j */
    public boolean m1188j(int... iArr) {
        boolean z8;
        AbstractC5444k.m9028h(iArr, "tableIds");
        synchronized (this) {
            z8 = false;
            for (int i8 : iArr) {
                long[] jArr = (long[]) this.f1651c;
                long j8 = jArr[i8];
                jArr[i8] = j8 - 1;
                if (j8 == 1) {
                    z8 = true;
                    this.f1650b = true;
                }
            }
        }
        return z8;
    }

    public C0471c(int i8) {
        this.f1651c = new long[i8];
        this.f1649a = new boolean[i8];
        this.f1652d = new int[i8];
    }

    public C0471c(C8936f c8936f, C8932b c8932b) {
        this.f1652d = c8936f;
        this.f1651c = c8932b;
        c8936f.getClass();
        this.f1649a = new boolean[2];
    }

    public C0471c(C0476h c0476h, C0473e c0473e) {
        boolean[] zArr;
        this.f1652d = c0476h;
        this.f1651c = c0473e;
        if (c0473e.f1660e) {
            zArr = null;
        } else {
            c0476h.getClass();
            zArr = new boolean[2];
        }
        this.f1649a = zArr;
    }
}
