package p362p3;

import java.util.Arrays;
import java.util.Collections;
import p038E3.C0790s;
import p072I2.C1726K;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p208Y1.AbstractC5735p;
import p271f3.AbstractC7166j;

/* renamed from: p3.m */
/* loaded from: classes3.dex */
public final class C10599m implements InterfaceC10594h {

    /* renamed from: l */
    public static final float[] f45093l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: a */
    public final C10582C f45094a;

    /* renamed from: b */
    public final C5642y f45095b;

    /* renamed from: c */
    public final boolean[] f45096c = new boolean[4];

    /* renamed from: d */
    public final C10597k f45097d;

    /* renamed from: e */
    public final C0790s f45098e;

    /* renamed from: f */
    public C10598l f45099f;

    /* renamed from: g */
    public long f45100g;

    /* renamed from: h */
    public String f45101h;

    /* renamed from: i */
    public InterfaceC1724I f45102i;

    /* renamed from: j */
    public boolean f45103j;

    /* renamed from: k */
    public long f45104k;

    public C10599m(C10582C c10582c) {
        this.f45094a = c10582c;
        C10597k c10597k = new C10597k();
        c10597k.f45084e = new byte[128];
        this.f45097d = c10597k;
        this.f45104k = -9223372036854775807L;
        this.f45098e = new C0790s(178);
        this.f45095b = new C5642y();
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public final void mo17108a() {
        AbstractC5735p.m9533a(this.f45096c);
        C10597k c10597k = this.f45097d;
        c10597k.f45080a = false;
        c10597k.f45082c = 0;
        c10597k.f45081b = 0;
        C10598l c10598l = this.f45099f;
        if (c10598l != null) {
            c10598l.f45086b = false;
            c10598l.f45087c = false;
            c10598l.f45088d = false;
            c10598l.f45089e = -1;
        }
        C0790s c0790s = this.f45098e;
        if (c0790s != null) {
            c0790s.m1801g();
        }
        this.f45100g = 0L;
        this.f45104k = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013a  */
    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo17109c(C5642y c5642y) {
        int i8;
        int i9;
        int i10;
        float f8;
        int i11 = 1;
        AbstractC3489c.m6427G(this.f45099f);
        AbstractC3489c.m6427G(this.f45102i);
        int i12 = c5642y.f22536b;
        int i13 = c5642y.f22537c;
        byte[] bArr = c5642y.f22535a;
        this.f45100g += c5642y.m9410a();
        this.f45102i.mo296d(c5642y.m9410a(), c5642y);
        while (true) {
            int m9534b = AbstractC5735p.m9534b(bArr, i12, i13, this.f45096c);
            C10597k c10597k = this.f45097d;
            C0790s c0790s = this.f45098e;
            if (m9534b == i13) {
                if (!this.f45103j) {
                    c10597k.m17118a(bArr, i12, i13);
                }
                this.f45099f.m17119a(bArr, i12, i13);
                if (c0790s != null) {
                    c0790s.m1795a(bArr, i12, i13);
                    return;
                }
                return;
            }
            int i14 = m9534b + 3;
            byte b8 = c5642y.f22535a[i14];
            int i15 = b8 & 255;
            int i16 = m9534b - i12;
            if (this.f45103j) {
                i8 = i13;
                i9 = i14;
            } else {
                if (i16 > 0) {
                    c10597k.m17118a(bArr, i12, m9534b);
                }
                int i17 = i16 < 0 ? -i16 : 0;
                int i18 = c10597k.f45081b;
                if (i18 != 0) {
                    i8 = i13;
                    if (i18 == i11) {
                        i9 = i14;
                        if (i15 != 181) {
                            AbstractC5622e.m9364k("H263Reader", "Unexpected start code value");
                            c10597k.f45080a = false;
                            c10597k.f45082c = 0;
                            c10597k.f45081b = 0;
                        } else {
                            c10597k.f45081b = 2;
                        }
                    } else if (i18 != 2) {
                        i9 = i14;
                        if (i18 != 3) {
                            if (i18 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i15 == 179 || i15 == 181) {
                                c10597k.f45082c -= i17;
                                c10597k.f45080a = false;
                                InterfaceC1724I interfaceC1724I = this.f45102i;
                                int i19 = c10597k.f45083d;
                                String str = this.f45101h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf(c10597k.f45084e, c10597k.f45082c);
                                C1726K c1726k = new C1726K(copyOf.length, copyOf);
                                c1726k.m3788u(i19);
                                c1726k.m3788u(4);
                                c1726k.m3786s();
                                c1726k.m3787t(8);
                                if (c1726k.m3775h()) {
                                    c1726k.m3787t(4);
                                    c1726k.m3787t(3);
                                }
                                int m3776i = c1726k.m3776i(4);
                                if (m3776i == 15) {
                                    int m3776i2 = c1726k.m3776i(8);
                                    int m3776i3 = c1726k.m3776i(8);
                                    if (m3776i3 == 0) {
                                        AbstractC5622e.m9364k("H263Reader", "Invalid aspect ratio");
                                        f8 = 1.0f;
                                        if (c1726k.m3775h()) {
                                            c1726k.m3787t(2);
                                            c1726k.m3787t(1);
                                            if (c1726k.m3775h()) {
                                                c1726k.m3787t(15);
                                                c1726k.m3786s();
                                                c1726k.m3787t(15);
                                                c1726k.m3786s();
                                                c1726k.m3787t(15);
                                                c1726k.m3786s();
                                                c1726k.m3787t(3);
                                                c1726k.m3787t(11);
                                                c1726k.m3786s();
                                                c1726k.m3787t(15);
                                                c1726k.m3786s();
                                            }
                                        }
                                        if (c1726k.m3776i(2) != 0) {
                                            AbstractC5622e.m9364k("H263Reader", "Unhandled video object layer shape");
                                        }
                                        c1726k.m3786s();
                                        int m3776i4 = c1726k.m3776i(16);
                                        c1726k.m3786s();
                                        if (c1726k.m3775h()) {
                                            if (m3776i4 == 0) {
                                                AbstractC5622e.m9364k("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i20 = 0;
                                                for (int i21 = m3776i4 - 1; i21 > 0; i21 >>= 1) {
                                                    i20++;
                                                }
                                                c1726k.m3787t(i20);
                                            }
                                        }
                                        c1726k.m3786s();
                                        int m3776i5 = c1726k.m3776i(13);
                                        c1726k.m3786s();
                                        int m3776i6 = c1726k.m3776i(13);
                                        c1726k.m3786s();
                                        c1726k.m3786s();
                                        C4709r c4709r = new C4709r();
                                        c4709r.f18468a = str;
                                        c4709r.f18479l = AbstractC4668T.m7742q("video/mp2t");
                                        c4709r.f18480m = AbstractC4668T.m7742q("video/mp4v-es");
                                        c4709r.f18487t = m3776i5;
                                        c4709r.f18488u = m3776i6;
                                        c4709r.f18493z = f8;
                                        c4709r.f18483p = Collections.singletonList(copyOf);
                                        AbstractC7166j.m12523q(c4709r, interfaceC1724I);
                                        this.f45103j = true;
                                    } else {
                                        f8 = m3776i2 / m3776i3;
                                        if (c1726k.m3775h()) {
                                        }
                                        if (c1726k.m3776i(2) != 0) {
                                        }
                                        c1726k.m3786s();
                                        int m3776i42 = c1726k.m3776i(16);
                                        c1726k.m3786s();
                                        if (c1726k.m3775h()) {
                                        }
                                        c1726k.m3786s();
                                        int m3776i52 = c1726k.m3776i(13);
                                        c1726k.m3786s();
                                        int m3776i62 = c1726k.m3776i(13);
                                        c1726k.m3786s();
                                        c1726k.m3786s();
                                        C4709r c4709r2 = new C4709r();
                                        c4709r2.f18468a = str;
                                        c4709r2.f18479l = AbstractC4668T.m7742q("video/mp2t");
                                        c4709r2.f18480m = AbstractC4668T.m7742q("video/mp4v-es");
                                        c4709r2.f18487t = m3776i52;
                                        c4709r2.f18488u = m3776i62;
                                        c4709r2.f18493z = f8;
                                        c4709r2.f18483p = Collections.singletonList(copyOf);
                                        AbstractC7166j.m12523q(c4709r2, interfaceC1724I);
                                        this.f45103j = true;
                                    }
                                } else if (m3776i < 7) {
                                    f8 = f45093l[m3776i];
                                    if (c1726k.m3775h()) {
                                    }
                                    if (c1726k.m3776i(2) != 0) {
                                    }
                                    c1726k.m3786s();
                                    int m3776i422 = c1726k.m3776i(16);
                                    c1726k.m3786s();
                                    if (c1726k.m3775h()) {
                                    }
                                    c1726k.m3786s();
                                    int m3776i522 = c1726k.m3776i(13);
                                    c1726k.m3786s();
                                    int m3776i622 = c1726k.m3776i(13);
                                    c1726k.m3786s();
                                    c1726k.m3786s();
                                    C4709r c4709r22 = new C4709r();
                                    c4709r22.f18468a = str;
                                    c4709r22.f18479l = AbstractC4668T.m7742q("video/mp2t");
                                    c4709r22.f18480m = AbstractC4668T.m7742q("video/mp4v-es");
                                    c4709r22.f18487t = m3776i522;
                                    c4709r22.f18488u = m3776i622;
                                    c4709r22.f18493z = f8;
                                    c4709r22.f18483p = Collections.singletonList(copyOf);
                                    AbstractC7166j.m12523q(c4709r22, interfaceC1724I);
                                    this.f45103j = true;
                                } else {
                                    AbstractC5622e.m9364k("H263Reader", "Invalid aspect ratio");
                                    f8 = 1.0f;
                                    if (c1726k.m3775h()) {
                                    }
                                    if (c1726k.m3776i(2) != 0) {
                                    }
                                    c1726k.m3786s();
                                    int m3776i4222 = c1726k.m3776i(16);
                                    c1726k.m3786s();
                                    if (c1726k.m3775h()) {
                                    }
                                    c1726k.m3786s();
                                    int m3776i5222 = c1726k.m3776i(13);
                                    c1726k.m3786s();
                                    int m3776i6222 = c1726k.m3776i(13);
                                    c1726k.m3786s();
                                    c1726k.m3786s();
                                    C4709r c4709r222 = new C4709r();
                                    c4709r222.f18468a = str;
                                    c4709r222.f18479l = AbstractC4668T.m7742q("video/mp2t");
                                    c4709r222.f18480m = AbstractC4668T.m7742q("video/mp4v-es");
                                    c4709r222.f18487t = m3776i5222;
                                    c4709r222.f18488u = m3776i6222;
                                    c4709r222.f18493z = f8;
                                    c4709r222.f18483p = Collections.singletonList(copyOf);
                                    AbstractC7166j.m12523q(c4709r222, interfaceC1724I);
                                    this.f45103j = true;
                                }
                            }
                        } else if ((b8 & 240) != 32) {
                            AbstractC5622e.m9364k("H263Reader", "Unexpected start code value");
                            c10597k.f45080a = false;
                            c10597k.f45082c = 0;
                            c10597k.f45081b = 0;
                        } else {
                            c10597k.f45083d = c10597k.f45082c;
                            c10597k.f45081b = 4;
                        }
                    } else {
                        i9 = i14;
                        if (i15 > 31) {
                            AbstractC5622e.m9364k("H263Reader", "Unexpected start code value");
                            c10597k.f45080a = false;
                            c10597k.f45082c = 0;
                            c10597k.f45081b = 0;
                        } else {
                            c10597k.f45081b = 3;
                        }
                    }
                } else {
                    i8 = i13;
                    i9 = i14;
                    if (i15 == 176) {
                        c10597k.f45081b = 1;
                        c10597k.f45080a = true;
                    }
                }
                c10597k.m17118a(C10597k.f45079f, 0, 3);
                this.f45099f.m17119a(bArr, i12, m9534b);
                if (c0790s != null) {
                    if (i16 > 0) {
                        c0790s.m1795a(bArr, i12, m9534b);
                        i10 = 0;
                    } else {
                        i10 = -i16;
                    }
                    if (c0790s.m1799e(i10)) {
                        int m9545m = AbstractC5735p.m9545m(c0790s.f2832e, (byte[]) c0790s.f2833f);
                        String str2 = AbstractC5617G.f22445a;
                        byte[] bArr2 = (byte[]) c0790s.f2833f;
                        C5642y c5642y2 = this.f45095b;
                        c5642y2.m9406L(m9545m, bArr2);
                        this.f45094a.m17102a(this.f45104k, c5642y2);
                    }
                    if (i15 == 178) {
                        i11 = 1;
                        if (c5642y.f22535a[m9534b + 2] == 1) {
                            c0790s.m1802h(i15);
                        }
                        int i22 = i8 - m9534b;
                        this.f45099f.m17120b(i22, this.f45100g - i22, this.f45103j);
                        C10598l c10598l = this.f45099f;
                        long j8 = this.f45104k;
                        c10598l.f45089e = i15;
                        c10598l.f45088d = false;
                        c10598l.f45086b = i15 != 182 || i15 == 179;
                        c10598l.f45087c = i15 == 182;
                        c10598l.f45090f = 0;
                        c10598l.f45092h = j8;
                        i13 = i8;
                        i12 = i9;
                    }
                }
                i11 = 1;
                int i222 = i8 - m9534b;
                this.f45099f.m17120b(i222, this.f45100g - i222, this.f45103j);
                C10598l c10598l2 = this.f45099f;
                long j82 = this.f45104k;
                c10598l2.f45089e = i15;
                c10598l2.f45088d = false;
                c10598l2.f45086b = i15 != 182 || i15 == 179;
                c10598l2.f45087c = i15 == 182;
                c10598l2.f45090f = 0;
                c10598l2.f45092h = j82;
                i13 = i8;
                i12 = i9;
            }
            this.f45099f.m17119a(bArr, i12, m9534b);
            if (c0790s != null) {
            }
            i11 = 1;
            int i2222 = i8 - m9534b;
            this.f45099f.m17120b(i2222, this.f45100g - i2222, this.f45103j);
            C10598l c10598l22 = this.f45099f;
            long j822 = this.f45104k;
            c10598l22.f45089e = i15;
            c10598l22.f45088d = false;
            c10598l22.f45086b = i15 != 182 || i15 == 179;
            c10598l22.f45087c = i15 == 182;
            c10598l22.f45090f = 0;
            c10598l22.f45092h = j822;
            i13 = i8;
            i12 = i9;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public final void mo17110d(boolean z8) {
        AbstractC3489c.m6427G(this.f45099f);
        if (z8) {
            this.f45099f.m17120b(0, this.f45100g, this.f45103j);
            C10598l c10598l = this.f45099f;
            c10598l.f45086b = false;
            c10598l.f45087c = false;
            c10598l.f45088d = false;
            c10598l.f45089e = -1;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public final void mo17111e(int i8, long j8) {
        this.f45104k = j8;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public final void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        c10585f.m17104a();
        c10585f.m17105b();
        this.f45101h = c10585f.f44977e;
        c10585f.m17105b();
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(c10585f.f44976d, 2);
        this.f45102i = mo233B;
        this.f45099f = new C10598l(mo233B);
        this.f45094a.m17103b(interfaceC1745q, c10585f);
    }
}
