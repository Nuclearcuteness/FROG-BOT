package p362p3;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import p038E3.C0790s;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p208Y1.AbstractC5735p;

/* renamed from: p3.j */
/* loaded from: classes3.dex */
public final class C10596j implements InterfaceC10594h {

    /* renamed from: r */
    public static final double[] f45061r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a */
    public String f45062a;

    /* renamed from: b */
    public InterfaceC1724I f45063b;

    /* renamed from: c */
    public final C10582C f45064c;

    /* renamed from: d */
    public final String f45065d;

    /* renamed from: e */
    public final C5642y f45066e;

    /* renamed from: f */
    public final C0790s f45067f;

    /* renamed from: g */
    public final boolean[] f45068g = new boolean[4];

    /* renamed from: h */
    public final C10595i f45069h;

    /* renamed from: i */
    public long f45070i;

    /* renamed from: j */
    public boolean f45071j;

    /* renamed from: k */
    public boolean f45072k;

    /* renamed from: l */
    public long f45073l;

    /* renamed from: m */
    public long f45074m;

    /* renamed from: n */
    public long f45075n;

    /* renamed from: o */
    public long f45076o;

    /* renamed from: p */
    public boolean f45077p;

    /* renamed from: q */
    public boolean f45078q;

    public C10596j(C10582C c10582c, String str) {
        this.f45064c = c10582c;
        this.f45065d = str;
        C10595i c10595i = new C10595i();
        c10595i.f45060d = new byte[128];
        this.f45069h = c10595i;
        if (c10582c != null) {
            this.f45067f = new C0790s(178);
            this.f45066e = new C5642y();
        } else {
            this.f45067f = null;
            this.f45066e = null;
        }
        this.f45074m = -9223372036854775807L;
        this.f45076o = -9223372036854775807L;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public final void mo17108a() {
        AbstractC5735p.m9533a(this.f45068g);
        C10595i c10595i = this.f45069h;
        c10595i.f45057a = false;
        c10595i.f45058b = 0;
        c10595i.f45059c = 0;
        C0790s c0790s = this.f45067f;
        if (c0790s != null) {
            c0790s.m1801g();
        }
        this.f45070i = 0L;
        this.f45071j = false;
        this.f45074m = -9223372036854775807L;
        this.f45076o = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f9  */
    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo17109c(C5642y c5642y) {
        C10595i c10595i;
        C0790s c0790s;
        boolean z8;
        int i8;
        long j8;
        boolean z9;
        long j9;
        int i9;
        float f8;
        long j10;
        float f9;
        int i10;
        AbstractC3489c.m6427G(this.f45063b);
        int i11 = c5642y.f22536b;
        int i12 = c5642y.f22537c;
        byte[] bArr = c5642y.f22535a;
        this.f45070i += c5642y.m9410a();
        this.f45063b.mo296d(c5642y.m9410a(), c5642y);
        while (true) {
            int m9534b = AbstractC5735p.m9534b(bArr, i11, i12, this.f45068g);
            c10595i = this.f45069h;
            c0790s = this.f45067f;
            if (m9534b == i12) {
                break;
            }
            int i13 = m9534b + 3;
            int i14 = c5642y.f22535a[i13] & 255;
            int i15 = m9534b - i11;
            if (!this.f45072k) {
                if (i15 > 0) {
                    c10595i.m17117a(bArr, i11, m9534b);
                }
                int i16 = i15 < 0 ? -i15 : 0;
                if (c10595i.f45057a) {
                    int i17 = c10595i.f45058b - i16;
                    c10595i.f45058b = i17;
                    if (c10595i.f45059c == 0 && i14 == 181) {
                        c10595i.f45059c = i17;
                    } else {
                        c10595i.f45057a = false;
                        String str = this.f45062a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(c10595i.f45060d, c10595i.f45058b);
                        int i18 = copyOf[4] & 255;
                        byte b8 = copyOf[5];
                        int i19 = (i18 << 4) | ((b8 & 255) >> 4);
                        int i20 = ((b8 & 15) << 8) | (copyOf[6] & 255);
                        int i21 = (copyOf[7] & 240) >> 4;
                        if (i21 != 2) {
                            if (i21 == 3) {
                                f9 = i20 * 16;
                                i10 = i19 * 9;
                            } else if (i21 != 4) {
                                f8 = 1.0f;
                            } else {
                                f9 = i20 * 121;
                                i10 = i19 * 100;
                            }
                            f8 = f9 / i10;
                        } else {
                            f8 = (i20 * 4) / (i19 * 3);
                        }
                        C4709r c4709r = new C4709r();
                        c4709r.f18468a = str;
                        c4709r.f18479l = AbstractC4668T.m7742q(this.f45065d);
                        c4709r.f18480m = AbstractC4668T.m7742q("video/mpeg2");
                        c4709r.f18487t = i19;
                        c4709r.f18488u = i20;
                        c4709r.f18493z = f8;
                        c4709r.f18483p = Collections.singletonList(copyOf);
                        C4711s c4711s = new C4711s(c4709r);
                        int i22 = (copyOf[7] & 15) - 1;
                        if (i22 < 0 || i22 >= 8) {
                            j10 = 0;
                        } else {
                            double d8 = f45061r[i22];
                            byte b9 = copyOf[c10595i.f45059c + 9];
                            int i23 = (b9 & 96) >> 5;
                            if (i23 != (b9 & 31)) {
                                d8 = ((i23 + 1.0d) / (r5 + 1)) * d8;
                            }
                            j10 = (long) (1000000.0d / d8);
                        }
                        Pair create = Pair.create(c4711s, Long.valueOf(j10));
                        this.f45063b.mo298f((C4711s) create.first);
                        this.f45073l = ((Long) create.second).longValue();
                        this.f45072k = true;
                    }
                } else if (i14 == 179) {
                    c10595i.f45057a = true;
                }
                c10595i.m17117a(C10595i.f45056e, 0, 3);
            }
            if (c0790s != null) {
                if (i15 > 0) {
                    c0790s.m1795a(bArr, i11, m9534b);
                    i9 = 0;
                } else {
                    i9 = -i15;
                }
                if (c0790s.m1799e(i9)) {
                    int m9545m = AbstractC5735p.m9545m(c0790s.f2832e, (byte[]) c0790s.f2833f);
                    String str2 = AbstractC5617G.f22445a;
                    byte[] bArr2 = (byte[]) c0790s.f2833f;
                    C5642y c5642y2 = this.f45066e;
                    c5642y2.m9406L(m9545m, bArr2);
                    this.f45064c.m17102a(this.f45076o, c5642y2);
                }
                if (i14 == 178) {
                    z8 = true;
                    if (c5642y.f22535a[m9534b + 2] == 1) {
                        c0790s.m1802h(i14);
                    }
                    if (i14 != 0 || i14 == 179) {
                        i8 = i12 - m9534b;
                        if (this.f45078q && this.f45072k) {
                            j9 = this.f45076o;
                            if (j9 != -9223372036854775807L) {
                                this.f45063b.mo294b(j9, this.f45077p ? 1 : 0, ((int) (this.f45070i - this.f45075n)) - i8, i8, null);
                            }
                        }
                        if (this.f45071j || this.f45078q) {
                            this.f45075n = this.f45070i - i8;
                            j8 = this.f45074m;
                            if (j8 == -9223372036854775807L) {
                                long j11 = this.f45076o;
                                j8 = j11 != -9223372036854775807L ? j11 + this.f45073l : -9223372036854775807L;
                            }
                            this.f45076o = j8;
                            z9 = false;
                            this.f45077p = false;
                            this.f45074m = -9223372036854775807L;
                            this.f45071j = true;
                        } else {
                            z9 = false;
                        }
                        if (i14 == 0) {
                            z9 = true;
                        }
                        this.f45078q = z9;
                    } else if (i14 == 184) {
                        this.f45077p = z8;
                    }
                    i11 = i13;
                }
            }
            z8 = true;
            if (i14 != 0) {
            }
            i8 = i12 - m9534b;
            if (this.f45078q) {
                j9 = this.f45076o;
                if (j9 != -9223372036854775807L) {
                }
            }
            if (this.f45071j) {
            }
            this.f45075n = this.f45070i - i8;
            j8 = this.f45074m;
            if (j8 == -9223372036854775807L) {
            }
            this.f45076o = j8;
            z9 = false;
            this.f45077p = false;
            this.f45074m = -9223372036854775807L;
            this.f45071j = true;
            if (i14 == 0) {
            }
            this.f45078q = z9;
            i11 = i13;
        }
        if (!this.f45072k) {
            c10595i.m17117a(bArr, i11, i12);
        }
        if (c0790s != null) {
            c0790s.m1795a(bArr, i11, i12);
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public final void mo17110d(boolean z8) {
        AbstractC3489c.m6427G(this.f45063b);
        if (z8) {
            boolean z9 = this.f45077p;
            this.f45063b.mo294b(this.f45076o, z9 ? 1 : 0, (int) (this.f45070i - this.f45075n), 0, null);
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public final void mo17111e(int i8, long j8) {
        this.f45074m = j8;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public final void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        c10585f.m17104a();
        c10585f.m17105b();
        this.f45062a = c10585f.f44977e;
        c10585f.m17105b();
        this.f45063b = interfaceC1745q.mo233B(c10585f.f44976d, 2);
        C10582C c10582c = this.f45064c;
        if (c10582c != null) {
            c10582c.m17103b(interfaceC1745q, c10585f);
        }
    }
}
