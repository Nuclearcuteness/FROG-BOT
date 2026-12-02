package p136P7;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;
import p050F6.AbstractC1147p;
import p100L4.C2792A;
import p140Q3.AbstractC3656a;
import p144Q7.AbstractC3707c;
import p144Q7.C3708d;
import p144Q7.C3710f;
import p195W6.AbstractC5444k;
import p300i5.AbstractC7972S3;

/* renamed from: P7.N */
/* loaded from: classes3.dex */
public final class C3578N extends AbstractC3594p {

    /* renamed from: e */
    public static final C3565A f12961e;

    /* renamed from: b */
    public final C3565A f12962b;

    /* renamed from: c */
    public final AbstractC3594p f12963c;

    /* renamed from: d */
    public final LinkedHashMap f12964d;

    static {
        String str = C3565A.f12929n;
        f12961e = C2792A.m5111q("/");
    }

    public C3578N(C3565A c3565a, AbstractC3594p abstractC3594p, LinkedHashMap linkedHashMap) {
        this.f12962b = c3565a;
        this.f12963c = abstractC3594p;
        this.f12964d = linkedHashMap;
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: a */
    public final void mo6616a(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: d */
    public final List mo6617d(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "dir");
        C3565A c3565a2 = f12961e;
        c3565a2.getClass();
        C3710f c3710f = (C3710f) this.f12964d.get(AbstractC3707c.m6874b(c3565a2, c3565a, true));
        if (c3710f != null) {
            return AbstractC1147p.m2332r1(c3710f.f13461q);
        }
        throw new IOException("not a directory: " + c3565a);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0127  */
    @Override // p136P7.AbstractC3594p
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C3593o mo6618f(C3565A c3565a) {
        Long valueOf;
        long j8;
        Long l8;
        Long valueOf2;
        Long l9;
        Long l10;
        Long valueOf3;
        Throwable th;
        Throwable th2;
        C3710f c3710f;
        AbstractC5444k.m9028h(c3565a, "path");
        C3565A c3565a2 = f12961e;
        c3565a2.getClass();
        C3710f c3710f2 = (C3710f) this.f12964d.get(AbstractC3707c.m6874b(c3565a2, c3565a, true));
        if (c3710f2 == null) {
            return null;
        }
        long j9 = c3710f2.f13452h;
        if (j9 != -1) {
            C3600v mo6619g = this.f12963c.mo6619g(this.f12962b);
            try {
                C3569E m6625c = AbstractC3580b.m6625c(mo6619g.m6687c(j9));
                try {
                    c3710f = AbstractC3656a.m6788M(m6625c, c3710f2);
                    AbstractC5444k.m9025e(c3710f);
                    try {
                        m6625c.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        m6625c.close();
                    } catch (Throwable th5) {
                        AbstractC7972S3.m13597l(th4, th5);
                    }
                    th2 = th4;
                    c3710f = null;
                }
            } catch (Throwable th6) {
                th = th6;
                if (mo6619g != null) {
                    try {
                        mo6619g.close();
                    } catch (Throwable th7) {
                        AbstractC7972S3.m13597l(th, th7);
                    }
                }
                c3710f2 = null;
            }
            if (th2 != null) {
                throw th2;
            }
            try {
                mo6619g.close();
                th = null;
            } catch (Throwable th8) {
                th = th8;
            }
            th = th;
            c3710f2 = c3710f;
            if (th != null) {
                throw th;
            }
        }
        boolean z8 = c3710f2.f13446b;
        boolean z9 = !z8;
        Long valueOf4 = z8 ? null : Long.valueOf(c3710f2.f13450f);
        Long l11 = c3710f2.f13457m;
        if (l11 != null) {
            valueOf = Long.valueOf((l11.longValue() / 10000) - 11644473600000L);
        } else {
            valueOf = c3710f2.f13460p != null ? Long.valueOf(r2.intValue() * 1000) : null;
        }
        Long l12 = c3710f2.f13455k;
        if (l12 != null) {
            j8 = 11644473600000L;
            valueOf2 = Long.valueOf((l12.longValue() / 10000) - 11644473600000L);
        } else {
            j8 = 11644473600000L;
            if (c3710f2.f13458n != null) {
                valueOf2 = Long.valueOf(r3.intValue() * 1000);
            } else {
                int i8 = c3710f2.f13454j;
                if (i8 == -1 || i8 == -1) {
                    l8 = null;
                    l9 = c3710f2.f13456l;
                    if (l9 == null) {
                        valueOf3 = Long.valueOf((l9.longValue() / 10000) - j8);
                    } else {
                        if (c3710f2.f13459o == null) {
                            l10 = null;
                            return new C3593o(z9, z8, null, valueOf4, valueOf, l8, l10);
                        }
                        valueOf3 = Long.valueOf(r0.intValue() * 1000);
                    }
                    l10 = valueOf3;
                    return new C3593o(z9, z8, null, valueOf4, valueOf, l8, l10);
                }
                int i9 = c3710f2.f13453i;
                int i10 = (i9 >> 5) & 15;
                GregorianCalendar gregorianCalendar = new GregorianCalendar();
                gregorianCalendar.set(14, 0);
                gregorianCalendar.set(((i9 >> 9) & 127) + 1980, i10 - 1, i9 & 31, (i8 >> 11) & 31, (i8 >> 5) & 63, (i8 & 31) << 1);
                valueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
            }
        }
        l8 = valueOf2;
        l9 = c3710f2.f13456l;
        if (l9 == null) {
        }
        l10 = valueOf3;
        return new C3593o(z9, z8, null, valueOf4, valueOf, l8, l10);
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: g */
    public final C3600v mo6619g(C3565A c3565a) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: h */
    public final InterfaceC3573I mo6620h(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: i */
    public final InterfaceC3575K mo6621i(C3565A c3565a) {
        Throwable th;
        C3569E c3569e;
        AbstractC5444k.m9028h(c3565a, "file");
        C3565A c3565a2 = f12961e;
        c3565a2.getClass();
        C3710f c3710f = (C3710f) this.f12964d.get(AbstractC3707c.m6874b(c3565a2, c3565a, true));
        if (c3710f == null) {
            throw new FileNotFoundException("no such file: " + c3565a);
        }
        C3600v mo6619g = this.f12963c.mo6619g(this.f12962b);
        try {
            c3569e = AbstractC3580b.m6625c(mo6619g.m6687c(c3710f.f13452h));
            try {
                mo6619g.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (mo6619g != null) {
                try {
                    mo6619g.close();
                } catch (Throwable th4) {
                    AbstractC7972S3.m13597l(th3, th4);
                }
            }
            th = th3;
            c3569e = null;
        }
        if (th != null) {
            throw th;
        }
        AbstractC5444k.m9028h(c3569e, "<this>");
        AbstractC3656a.m6788M(c3569e, null);
        int i8 = c3710f.f13451g;
        long j8 = c3710f.f13450f;
        if (i8 == 0) {
            return new C3708d(c3569e, j8, true);
        }
        return new C3708d(new C3599u(AbstractC3580b.m6625c(new C3708d(c3569e, c3710f.f13449e, true)), new Inflater(true)), j8, false);
    }
}
