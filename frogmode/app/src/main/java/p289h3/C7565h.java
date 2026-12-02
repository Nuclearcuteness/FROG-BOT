package p289h3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import p072I2.C1726K;
import p078J.C1836V0;
import p190W1.C5214b;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p199X1.InterfaceC5627j;
import p271f3.AbstractC7166j;
import p271f3.C7157a;
import p271f3.C7168l;
import p271f3.InterfaceC7160d;
import p271f3.InterfaceC7169m;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: h3.h */
/* loaded from: classes3.dex */
public final class C7565h implements InterfaceC7169m {

    /* renamed from: t */
    public static final byte[] f31241t = {0, 7, 8, 15};

    /* renamed from: u */
    public static final byte[] f31242u = {0, 119, -120, -1};

    /* renamed from: v */
    public static final byte[] f31243v = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: m */
    public final Paint f31244m;

    /* renamed from: n */
    public final Paint f31245n;

    /* renamed from: o */
    public final Canvas f31246o;

    /* renamed from: p */
    public final C7559b f31247p;

    /* renamed from: q */
    public final C7558a f31248q;

    /* renamed from: r */
    public final C7564g f31249r;

    /* renamed from: s */
    public Bitmap f31250s;

    public C7565h(List list) {
        C5642y c5642y = new C5642y((byte[]) list.get(0));
        int m9402H = c5642y.m9402H();
        int m9402H2 = c5642y.m9402H();
        Paint paint = new Paint();
        this.f31244m = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f31245n = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f31246o = new Canvas();
        this.f31247p = new C7559b(719, 575, 0, 719, 0, 575);
        this.f31248q = new C7558a(0, new int[]{0, -1, -16777216, -8421505}, m13167b(), m13168d());
        this.f31249r = new C7564g(m9402H, m9402H2);
    }

    /* renamed from: a */
    public static byte[] m13166a(int i8, int i9, C1726K c1726k) {
        byte[] bArr = new byte[i8];
        for (int i10 = 0; i10 < i8; i10++) {
            bArr[i10] = (byte) c1726k.m3776i(i9);
        }
        return bArr;
    }

    /* renamed from: b */
    public static int[] m13167b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i8 = 1; i8 < 16; i8++) {
            if (i8 < 8) {
                iArr[i8] = m13169e(255, (i8 & 1) != 0 ? 255 : 0, (i8 & 2) != 0 ? 255 : 0, (i8 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i8] = m13169e(255, (i8 & 1) != 0 ? 127 : 0, (i8 & 2) != 0 ? 127 : 0, (i8 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* renamed from: d */
    public static int[] m13168d() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i8 = 0; i8 < 256; i8++) {
            if (i8 < 8) {
                iArr[i8] = m13169e(63, (i8 & 1) != 0 ? 255 : 0, (i8 & 2) != 0 ? 255 : 0, (i8 & 4) == 0 ? 0 : 255);
            } else {
                int i9 = i8 & 136;
                if (i9 == 0) {
                    iArr[i8] = m13169e(255, ((i8 & 1) != 0 ? 85 : 0) + ((i8 & 16) != 0 ? 170 : 0), ((i8 & 2) != 0 ? 85 : 0) + ((i8 & 32) != 0 ? 170 : 0), ((i8 & 4) == 0 ? 0 : 85) + ((i8 & 64) == 0 ? 0 : 170));
                } else if (i9 == 8) {
                    iArr[i8] = m13169e(127, ((i8 & 1) != 0 ? 85 : 0) + ((i8 & 16) != 0 ? 170 : 0), ((i8 & 2) != 0 ? 85 : 0) + ((i8 & 32) != 0 ? 170 : 0), ((i8 & 4) == 0 ? 0 : 85) + ((i8 & 64) == 0 ? 0 : 170));
                } else if (i9 == 128) {
                    iArr[i8] = m13169e(255, ((i8 & 1) != 0 ? 43 : 0) + 127 + ((i8 & 16) != 0 ? 85 : 0), ((i8 & 2) != 0 ? 43 : 0) + 127 + ((i8 & 32) != 0 ? 85 : 0), ((i8 & 4) == 0 ? 0 : 43) + 127 + ((i8 & 64) == 0 ? 0 : 85));
                } else if (i9 == 136) {
                    iArr[i8] = m13169e(255, ((i8 & 1) != 0 ? 43 : 0) + ((i8 & 16) != 0 ? 85 : 0), ((i8 & 2) != 0 ? 43 : 0) + ((i8 & 32) != 0 ? 85 : 0), ((i8 & 4) == 0 ? 0 : 43) + ((i8 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* renamed from: e */
    public static int m13169e(int i8, int i9, int i10, int i11) {
        return (i8 << 24) | (i9 << 16) | (i10 << 8) | i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f A[LOOP:2: B:42:0x00a6->B:53:0x013f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f0 A[LOOP:3: B:87:0x015d->B:98:0x01f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ec A[SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m13170f(byte[] bArr, int[] iArr, int i8, int i9, int i10, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        boolean z8;
        int m3776i;
        int i11;
        boolean z9;
        int i12;
        int m3776i2;
        int i13;
        byte[] bArr4;
        boolean z10;
        int i14;
        int m3776i3;
        int m3776i4;
        int i15;
        boolean z11;
        int m3776i5;
        Paint paint2 = paint;
        C1726K c1726k = new C1726K(bArr.length, bArr);
        int i16 = i9;
        int i17 = i10;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (c1726k.m3769b() != 0) {
            int m3776i6 = c1726k.m3776i(8);
            if (m3776i6 != 240) {
                int i18 = 3;
                int i19 = 4;
                switch (m3776i6) {
                    case 16:
                        if (i8 == 3) {
                            bArr3 = bArr5 == null ? f31242u : bArr5;
                        } else if (i8 == 2) {
                            bArr3 = bArr7 == null ? f31241t : bArr7;
                        } else {
                            bArr2 = null;
                            z8 = false;
                            while (true) {
                                m3776i = c1726k.m3776i(2);
                                if (m3776i == 0) {
                                    z9 = z8;
                                    i11 = m3776i;
                                } else {
                                    if (c1726k.m3775h()) {
                                        m3776i2 = c1726k.m3776i(3) + 3;
                                        i11 = c1726k.m3776i(2);
                                    } else if (c1726k.m3775h()) {
                                        z9 = z8;
                                        i11 = 0;
                                    } else {
                                        int m3776i7 = c1726k.m3776i(2);
                                        if (m3776i7 != 0) {
                                            if (m3776i7 == 1) {
                                                z9 = z8;
                                                i11 = 0;
                                                i12 = 2;
                                            } else if (m3776i7 == 2) {
                                                z9 = z8;
                                                i12 = c1726k.m3776i(4) + 12;
                                                i11 = c1726k.m3776i(2);
                                            } else if (m3776i7 != 3) {
                                                z9 = z8;
                                                i11 = 0;
                                            } else {
                                                m3776i2 = c1726k.m3776i(8) + 29;
                                                i11 = c1726k.m3776i(2);
                                            }
                                            if (i12 != 0 || paint2 == null) {
                                                i13 = i16;
                                            } else {
                                                if (bArr2 != 0) {
                                                    i11 = bArr2[i11];
                                                }
                                                paint2.setColor(iArr[i11]);
                                                i13 = i16;
                                                canvas.drawRect(i16, i17, i16 + i12, i17 + 1, paint2);
                                            }
                                            i16 = i13 + i12;
                                            if (z9) {
                                                c1726k.m3770c();
                                                break;
                                            } else {
                                                paint2 = paint;
                                                z8 = z9;
                                            }
                                        } else {
                                            i11 = 0;
                                            z9 = true;
                                        }
                                        i12 = 0;
                                        if (i12 != 0) {
                                        }
                                        i13 = i16;
                                        i16 = i13 + i12;
                                        if (z9) {
                                        }
                                    }
                                    z9 = z8;
                                    i12 = m3776i2;
                                    if (i12 != 0) {
                                    }
                                    i13 = i16;
                                    i16 = i13 + i12;
                                    if (z9) {
                                    }
                                }
                                i12 = 1;
                                if (i12 != 0) {
                                }
                                i13 = i16;
                                i16 = i13 + i12;
                                if (z9) {
                                }
                            }
                        }
                        bArr2 = bArr3;
                        z8 = false;
                        while (true) {
                            m3776i = c1726k.m3776i(2);
                            if (m3776i == 0) {
                            }
                            i12 = 1;
                            if (i12 != 0) {
                            }
                            i13 = i16;
                            i16 = i13 + i12;
                            if (z9) {
                            }
                            paint2 = paint;
                            z8 = z9;
                        }
                    case 17:
                        if (i8 == 3) {
                            bArr4 = bArr6 == null ? f31243v : bArr6;
                        } else {
                            bArr4 = null;
                        }
                        boolean z12 = false;
                        while (true) {
                            int m3776i8 = c1726k.m3776i(i19);
                            if (m3776i8 != 0) {
                                z10 = z12;
                            } else if (c1726k.m3775h()) {
                                if (c1726k.m3775h()) {
                                    int m3776i9 = c1726k.m3776i(2);
                                    if (m3776i9 == 0) {
                                        z10 = z12;
                                        m3776i8 = 0;
                                    } else if (m3776i9 == 1) {
                                        z10 = z12;
                                        m3776i8 = 0;
                                        i14 = 2;
                                        if (i14 != 0) {
                                        }
                                        i15 = i16;
                                        i16 = i15 + i14;
                                        if (!z10) {
                                        }
                                    } else if (m3776i9 == 2) {
                                        m3776i3 = c1726k.m3776i(i19) + 9;
                                        m3776i4 = c1726k.m3776i(i19);
                                    } else if (m3776i9 != i18) {
                                        z10 = z12;
                                        m3776i8 = 0;
                                        i14 = 0;
                                        if (i14 != 0) {
                                        }
                                        i15 = i16;
                                        i16 = i15 + i14;
                                        if (!z10) {
                                        }
                                    } else {
                                        m3776i3 = c1726k.m3776i(8) + 25;
                                        m3776i4 = c1726k.m3776i(i19);
                                    }
                                } else {
                                    m3776i3 = c1726k.m3776i(2) + i19;
                                    m3776i4 = c1726k.m3776i(i19);
                                }
                                i14 = m3776i3;
                                m3776i8 = m3776i4;
                                z10 = z12;
                                if (i14 != 0) {
                                }
                                i15 = i16;
                                i16 = i15 + i14;
                                if (!z10) {
                                }
                            } else {
                                int m3776i10 = c1726k.m3776i(i18);
                                if (m3776i10 != 0) {
                                    z10 = z12;
                                    i14 = m3776i10 + 2;
                                    m3776i8 = 0;
                                    if (i14 != 0 || paint2 == null) {
                                        i15 = i16;
                                    } else {
                                        if (bArr4 != 0) {
                                            m3776i8 = bArr4[m3776i8];
                                        }
                                        paint2.setColor(iArr[m3776i8]);
                                        i15 = i16;
                                        canvas.drawRect(i16, i17, i16 + i14, i17 + 1, paint2);
                                    }
                                    i16 = i15 + i14;
                                    if (!z10) {
                                        c1726k.m3770c();
                                        break;
                                    } else {
                                        z12 = z10;
                                        i18 = 3;
                                        i19 = 4;
                                    }
                                } else {
                                    m3776i8 = 0;
                                    z10 = true;
                                    i14 = 0;
                                    if (i14 != 0) {
                                    }
                                    i15 = i16;
                                    i16 = i15 + i14;
                                    if (!z10) {
                                    }
                                }
                            }
                            i14 = 1;
                            if (i14 != 0) {
                            }
                            i15 = i16;
                            i16 = i15 + i14;
                            if (!z10) {
                            }
                        }
                    case 18:
                        int i20 = i16;
                        boolean z13 = false;
                        while (true) {
                            int m3776i11 = c1726k.m3776i(8);
                            if (m3776i11 != 0) {
                                z11 = z13;
                                m3776i5 = 1;
                            } else if (c1726k.m3775h()) {
                                z11 = z13;
                                m3776i5 = c1726k.m3776i(7);
                                m3776i11 = c1726k.m3776i(8);
                            } else {
                                int m3776i12 = c1726k.m3776i(7);
                                if (m3776i12 != 0) {
                                    z11 = z13;
                                    m3776i5 = m3776i12;
                                    m3776i11 = 0;
                                } else {
                                    m3776i11 = 0;
                                    z11 = true;
                                    m3776i5 = 0;
                                }
                            }
                            if (m3776i5 != 0 && paint2 != null) {
                                paint2.setColor(iArr[m3776i11]);
                                canvas.drawRect(i20, i17, i20 + m3776i5, i17 + 1, paint2);
                            }
                            i20 += m3776i5;
                            if (z11) {
                                i16 = i20;
                                break;
                            } else {
                                z13 = z11;
                            }
                        }
                    default:
                        switch (m3776i6) {
                            case 32:
                                bArr7 = m13166a(4, 4, c1726k);
                                break;
                            case 33:
                                bArr5 = m13166a(4, 8, c1726k);
                                break;
                            case 34:
                                bArr6 = m13166a(16, 8, c1726k);
                                break;
                        }
                }
            } else {
                i17 += 2;
                i16 = i9;
            }
            paint2 = paint;
        }
    }

    /* renamed from: g */
    public static C7558a m13171g(C1726K c1726k, int i8) {
        int m3776i;
        int i9;
        int m3776i2;
        int i10;
        int i11;
        int i12 = 8;
        int m3776i3 = c1726k.m3776i(8);
        c1726k.m3787t(8);
        int i13 = 2;
        int i14 = i8 - 2;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] m13167b = m13167b();
        int[] m13168d = m13168d();
        while (i14 > 0) {
            int m3776i4 = c1726k.m3776i(i12);
            int m3776i5 = c1726k.m3776i(i12);
            int[] iArr2 = (m3776i5 & 128) != 0 ? iArr : (m3776i5 & 64) != 0 ? m13167b : m13168d;
            if ((m3776i5 & 1) != 0) {
                i10 = c1726k.m3776i(i12);
                i11 = c1726k.m3776i(i12);
                m3776i = c1726k.m3776i(i12);
                m3776i2 = c1726k.m3776i(i12);
                i9 = i14 - 6;
            } else {
                int m3776i6 = c1726k.m3776i(6) << i13;
                int m3776i7 = c1726k.m3776i(4) << 4;
                m3776i = c1726k.m3776i(4) << 4;
                i9 = i14 - 4;
                m3776i2 = c1726k.m3776i(i13) << 6;
                i10 = m3776i6;
                i11 = m3776i7;
            }
            if (i10 == 0) {
                i11 = 0;
                m3776i = 0;
                m3776i2 = 255;
            }
            double d8 = i10;
            double d9 = i11 - 128;
            double d10 = m3776i - 128;
            iArr2[m3776i4] = m13169e((byte) (255 - (m3776i2 & 255)), AbstractC5617G.m9298i((int) ((1.402d * d9) + d8), 0, 255), AbstractC5617G.m9298i((int) ((d8 - (0.34414d * d10)) - (d9 * 0.71414d)), 0, 255), AbstractC5617G.m9298i((int) ((d10 * 1.772d) + d8), 0, 255));
            i14 = i9;
            m3776i3 = m3776i3;
            m13168d = m13168d;
            i12 = 8;
            i13 = 2;
        }
        return new C7558a(m3776i3, iArr, m13167b, m13168d);
    }

    /* renamed from: h */
    public static C7560c m13172h(C1726K c1726k) {
        byte[] bArr;
        int m3776i = c1726k.m3776i(16);
        c1726k.m3787t(4);
        int m3776i2 = c1726k.m3776i(2);
        boolean m3775h = c1726k.m3775h();
        c1726k.m3787t(1);
        byte[] bArr2 = AbstractC5617G.f22446b;
        if (m3776i2 == 1) {
            c1726k.m3787t(c1726k.m3776i(8) * 16);
        } else if (m3776i2 == 0) {
            int m3776i3 = c1726k.m3776i(16);
            int m3776i4 = c1726k.m3776i(16);
            if (m3776i3 > 0) {
                bArr2 = new byte[m3776i3];
                c1726k.m3779l(m3776i3, bArr2);
            }
            if (m3776i4 > 0) {
                bArr = new byte[m3776i4];
                c1726k.m3779l(m3776i4, bArr);
                return new C7560c(m3776i, m3775h, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new C7560c(m3776i, m3775h, bArr2, bArr);
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: c */
    public final void mo207c() {
        C7564g c7564g = this.f31249r;
        c7564g.f31234c.clear();
        c7564g.f31235d.clear();
        c7564g.f31236e.clear();
        c7564g.f31237f.clear();
        c7564g.f31238g.clear();
        c7564g.f31239h = null;
        c7564g.f31240i = null;
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7160d mo214j(byte[] bArr, int i8, int i9) {
        return AbstractC7166j.m12509c(this, bArr, i9);
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: l */
    public final void mo216l(byte[] bArr, int i8, int i9, C7168l c7168l, InterfaceC5627j interfaceC5627j) {
        C7564g c7564g;
        C7157a c7157a;
        int i10;
        int i11;
        C7564g c7564g2;
        Canvas canvas;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        C7562e c7562e;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21 = 8;
        C1726K c1726k = new C1726K(i8 + i9, bArr);
        c1726k.m3784q(i8);
        while (true) {
            int m3769b = c1726k.m3769b();
            c7564g = this.f31249r;
            if (m3769b >= 48 && c1726k.m3776i(i21) == 15) {
                int m3776i = c1726k.m3776i(i21);
                int m3776i2 = c1726k.m3776i(16);
                int m3776i3 = c1726k.m3776i(16);
                int m3773f = c1726k.m3773f() + m3776i3;
                if (m3776i3 * 8 > c1726k.m3769b()) {
                    AbstractC5622e.m9364k("DvbParser", "Data field length exceeds limit");
                    c1726k.m3787t(c1726k.m3769b());
                } else {
                    switch (m3776i) {
                        case 16:
                            if (m3776i2 == c7564g.f31232a) {
                                C1836V0 c1836v0 = c7564g.f31240i;
                                c1726k.m3776i(i21);
                                int m3776i4 = c1726k.m3776i(4);
                                int m3776i5 = c1726k.m3776i(2);
                                c1726k.m3787t(2);
                                int i22 = m3776i3 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i22 > 0) {
                                    int m3776i6 = c1726k.m3776i(i21);
                                    c1726k.m3787t(i21);
                                    i22 -= 6;
                                    sparseArray.put(m3776i6, new C7561d(c1726k.m3776i(16), c1726k.m3776i(16)));
                                    i21 = 8;
                                }
                                C1836V0 c1836v02 = new C1836V0(m3776i4, m3776i5, sparseArray);
                                if (m3776i5 == 0) {
                                    if (c1836v0 != null && c1836v0.f6570a != m3776i4) {
                                        c7564g.f31240i = c1836v02;
                                        break;
                                    }
                                } else {
                                    c7564g.f31240i = c1836v02;
                                    c7564g.f31234c.clear();
                                    c7564g.f31235d.clear();
                                    c7564g.f31236e.clear();
                                    break;
                                }
                            }
                            break;
                        case 17:
                            C1836V0 c1836v03 = c7564g.f31240i;
                            if (m3776i2 == c7564g.f31232a && c1836v03 != null) {
                                int m3776i7 = c1726k.m3776i(i21);
                                c1726k.m3787t(4);
                                boolean m3775h = c1726k.m3775h();
                                c1726k.m3787t(3);
                                int m3776i8 = c1726k.m3776i(16);
                                int m3776i9 = c1726k.m3776i(16);
                                c1726k.m3776i(3);
                                int m3776i10 = c1726k.m3776i(3);
                                c1726k.m3787t(2);
                                int m3776i11 = c1726k.m3776i(i21);
                                int m3776i12 = c1726k.m3776i(i21);
                                int m3776i13 = c1726k.m3776i(4);
                                int m3776i14 = c1726k.m3776i(2);
                                c1726k.m3787t(2);
                                int i23 = m3776i3 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i23 > 0) {
                                    int m3776i15 = c1726k.m3776i(16);
                                    int m3776i16 = c1726k.m3776i(2);
                                    c1726k.m3776i(2);
                                    int m3776i17 = c1726k.m3776i(12);
                                    c1726k.m3787t(4);
                                    int m3776i18 = c1726k.m3776i(12);
                                    int i24 = i23 - 6;
                                    if (m3776i16 == 1 || m3776i16 == 2) {
                                        c1726k.m3776i(i21);
                                        c1726k.m3776i(i21);
                                        i23 -= 8;
                                    } else {
                                        i23 = i24;
                                    }
                                    sparseArray2.put(m3776i15, new C7563f(m3776i17, m3776i18));
                                }
                                C7562e c7562e2 = new C7562e(m3776i7, m3775h, m3776i8, m3776i9, m3776i10, m3776i11, m3776i12, m3776i13, m3776i14, sparseArray2);
                                SparseArray sparseArray3 = c7564g.f31234c;
                                if (c1836v03.f6571b == 0 && (c7562e = (C7562e) sparseArray3.get(m3776i7)) != null) {
                                    int i25 = 0;
                                    while (true) {
                                        SparseArray sparseArray4 = c7562e.f31229j;
                                        if (i25 < sparseArray4.size()) {
                                            c7562e2.f31229j.put(sparseArray4.keyAt(i25), (C7563f) sparseArray4.valueAt(i25));
                                            i25++;
                                        }
                                    }
                                }
                                sparseArray3.put(c7562e2.f31220a, c7562e2);
                                break;
                            }
                            break;
                        case 18:
                            if (m3776i2 != c7564g.f31232a) {
                                if (m3776i2 == c7564g.f31233b) {
                                    C7558a m13171g = m13171g(c1726k, m3776i3);
                                    c7564g.f31237f.put(m13171g.f31204a, m13171g);
                                    break;
                                }
                            } else {
                                C7558a m13171g2 = m13171g(c1726k, m3776i3);
                                c7564g.f31235d.put(m13171g2.f31204a, m13171g2);
                                break;
                            }
                            break;
                        case 19:
                            if (m3776i2 != c7564g.f31232a) {
                                if (m3776i2 == c7564g.f31233b) {
                                    C7560c m13172h = m13172h(c1726k);
                                    c7564g.f31238g.put(m13172h.f31214a, m13172h);
                                    break;
                                }
                            } else {
                                C7560c m13172h2 = m13172h(c1726k);
                                c7564g.f31236e.put(m13172h2.f31214a, m13172h2);
                                break;
                            }
                            break;
                        case 20:
                            if (m3776i2 == c7564g.f31232a) {
                                c1726k.m3787t(4);
                                boolean m3775h2 = c1726k.m3775h();
                                c1726k.m3787t(3);
                                int m3776i19 = c1726k.m3776i(16);
                                int m3776i20 = c1726k.m3776i(16);
                                if (m3775h2) {
                                    int m3776i21 = c1726k.m3776i(16);
                                    int m3776i22 = c1726k.m3776i(16);
                                    int m3776i23 = c1726k.m3776i(16);
                                    i17 = m3776i22;
                                    i18 = c1726k.m3776i(16);
                                    i20 = m3776i23;
                                    i19 = m3776i21;
                                } else {
                                    i17 = m3776i19;
                                    i18 = m3776i20;
                                    i19 = 0;
                                    i20 = 0;
                                }
                                c7564g.f31239h = new C7559b(m3776i19, m3776i20, i19, i17, i20, i18);
                                break;
                            }
                            break;
                    }
                    c1726k.m3788u(m3773f - c1726k.m3773f());
                }
                i21 = 8;
            }
        }
        C1836V0 c1836v04 = c7564g.f31240i;
        if (c1836v04 == null) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            c7157a = new C7157a(-9223372036854775807L, -9223372036854775807L, C8354n0.f35980q);
        } else {
            C7559b c7559b = c7564g.f31239h;
            if (c7559b == null) {
                c7559b = this.f31247p;
            }
            Bitmap bitmap = this.f31250s;
            Canvas canvas2 = this.f31246o;
            if (bitmap == null || c7559b.f31208a + 1 != bitmap.getWidth() || c7559b.f31209b + 1 != this.f31250s.getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(c7559b.f31208a + 1, c7559b.f31209b + 1, Bitmap.Config.ARGB_8888);
                this.f31250s = createBitmap;
                canvas2.setBitmap(createBitmap);
            }
            ArrayList arrayList = new ArrayList();
            int i26 = 0;
            while (true) {
                SparseArray sparseArray5 = (SparseArray) c1836v04.f6572c;
                if (i26 < sparseArray5.size()) {
                    canvas2.save();
                    C7561d c7561d = (C7561d) sparseArray5.valueAt(i26);
                    C7562e c7562e3 = (C7562e) c7564g.f31234c.get(sparseArray5.keyAt(i26));
                    int i27 = c7561d.f31218a + c7559b.f31210c;
                    int i28 = c7561d.f31219b + c7559b.f31212e;
                    int min = Math.min(c7562e3.f31222c + i27, c7559b.f31211d);
                    int i29 = c7562e3.f31223d;
                    int i30 = i28 + i29;
                    canvas2.clipRect(i27, i28, min, Math.min(i30, c7559b.f31213f));
                    SparseArray sparseArray6 = c7564g.f31235d;
                    int i31 = c7562e3.f31225f;
                    C7558a c7558a = (C7558a) sparseArray6.get(i31);
                    if (c7558a == null && (c7558a = (C7558a) c7564g.f31237f.get(i31)) == null) {
                        c7558a = this.f31248q;
                    }
                    int i32 = 0;
                    while (true) {
                        SparseArray sparseArray7 = c7562e3.f31229j;
                        if (i32 < sparseArray7.size()) {
                            int keyAt = sparseArray7.keyAt(i32);
                            C7563f c7563f = (C7563f) sparseArray7.valueAt(i32);
                            C1836V0 c1836v05 = c1836v04;
                            C7560c c7560c = (C7560c) c7564g.f31236e.get(keyAt);
                            if (c7560c == null) {
                                c7560c = (C7560c) c7564g.f31238g.get(keyAt);
                            }
                            if (c7560c != null) {
                                Paint paint = c7560c.f31215b ? null : this.f31244m;
                                i11 = i26;
                                int i33 = c7563f.f31230a + i27;
                                int i34 = c7563f.f31231b + i28;
                                int i35 = i27;
                                int i36 = c7562e3.f31224e;
                                canvas = canvas2;
                                i14 = i32;
                                i12 = i28;
                                int[] iArr = i36 == 3 ? c7558a.f31207d : i36 == 2 ? c7558a.f31206c : c7558a.f31205b;
                                i13 = i35;
                                c7564g2 = c7564g;
                                i16 = i30;
                                Paint paint2 = paint;
                                i15 = i29;
                                m13170f(c7560c.f31216c, iArr, i36, i33, i34, paint2, canvas);
                                m13170f(c7560c.f31217d, iArr, i36, i33, i34 + 1, paint2, canvas);
                            } else {
                                i11 = i26;
                                c7564g2 = c7564g;
                                canvas = canvas2;
                                i12 = i28;
                                i13 = i27;
                                i14 = i32;
                                i15 = i29;
                                i16 = i30;
                            }
                            i32 = i14 + 1;
                            i27 = i13;
                            i28 = i12;
                            i29 = i15;
                            i30 = i16;
                            canvas2 = canvas;
                            c1836v04 = c1836v05;
                            i26 = i11;
                            c7564g = c7564g2;
                        } else {
                            C1836V0 c1836v06 = c1836v04;
                            int i37 = i26;
                            C7564g c7564g3 = c7564g;
                            Canvas canvas3 = canvas2;
                            int i38 = i28;
                            int i39 = i27;
                            int i40 = i29;
                            int i41 = i30;
                            boolean z8 = c7562e3.f31221b;
                            int i42 = c7562e3.f31222c;
                            if (z8) {
                                int i43 = c7562e3.f31224e;
                                int i44 = i43 == 3 ? c7558a.f31207d[c7562e3.f31226g] : i43 == 2 ? c7558a.f31206c[c7562e3.f31227h] : c7558a.f31205b[c7562e3.f31228i];
                                Paint paint3 = this.f31245n;
                                paint3.setColor(i44);
                                i10 = i42;
                                canvas2 = canvas3;
                                canvas2.drawRect(i39, i38, i39 + i42, i41, paint3);
                            } else {
                                i10 = i42;
                                canvas2 = canvas3;
                            }
                            Bitmap createBitmap2 = Bitmap.createBitmap(this.f31250s, i39, i38, i10, i40);
                            float f8 = c7559b.f31208a;
                            float f9 = i39 / f8;
                            float f10 = i38;
                            float f11 = c7559b.f31209b;
                            arrayList.add(new C5214b(null, null, null, createBitmap2, f10 / f11, 0, 0, f9, 0, Integer.MIN_VALUE, -3.4028235E38f, i10 / f8, i40 / f11, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                            canvas2.restore();
                            i26 = i37 + 1;
                            c1836v04 = c1836v06;
                            c7564g = c7564g3;
                        }
                    }
                } else {
                    c7157a = new C7157a(-9223372036854775807L, -9223372036854775807L, arrayList);
                }
            }
        }
        interfaceC5627j.accept(c7157a);
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: v */
    public final int mo226v() {
        return 2;
    }
}
