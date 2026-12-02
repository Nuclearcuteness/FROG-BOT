package p072I2;

import java.util.Collections;
import java.util.List;
import p003A2.C0064d0;
import p172U1.C4670V;
import p172U1.C4679c;
import p199X1.AbstractC5623f;
import p199X1.C5642y;
import p208Y1.AbstractC5735p;
import p208Y1.C5727h;
import p208Y1.C5728i;
import p208Y1.C5731l;
import p301i6.AbstractC8318Q;

/* renamed from: I2.x */
/* loaded from: classes3.dex */
public final class C1752x {

    /* renamed from: a */
    public final List f6258a;

    /* renamed from: b */
    public final int f6259b;

    /* renamed from: c */
    public final int f6260c;

    /* renamed from: d */
    public final int f6261d;

    /* renamed from: e */
    public final int f6262e;

    /* renamed from: f */
    public final int f6263f;

    /* renamed from: g */
    public final int f6264g;

    /* renamed from: h */
    public final int f6265h;

    /* renamed from: i */
    public final int f6266i;

    /* renamed from: j */
    public final int f6267j;

    /* renamed from: k */
    public final int f6268k;

    /* renamed from: l */
    public final float f6269l;

    /* renamed from: m */
    public final int f6270m;

    /* renamed from: n */
    public final String f6271n;

    /* renamed from: o */
    public final C0064d0 f6272o;

    public C1752x(List list, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, float f8, int i18, String str, C0064d0 c0064d0) {
        this.f6258a = list;
        this.f6259b = i8;
        this.f6260c = i9;
        this.f6261d = i10;
        this.f6262e = i11;
        this.f6263f = i12;
        this.f6264g = i13;
        this.f6265h = i14;
        this.f6266i = i15;
        this.f6267j = i16;
        this.f6268k = i17;
        this.f6269l = f8;
        this.f6270m = i18;
        this.f6271n = str;
        this.f6272o = c0064d0;
    }

    /* renamed from: a */
    public static C1752x m3836a(C5642y c5642y, boolean z8, C0064d0 c0064d0) {
        C4679c m9539g;
        int i8;
        int i9 = 4;
        try {
            if (z8) {
                c5642y.m9409O(4);
            } else {
                c5642y.m9409O(21);
            }
            int m9396B = c5642y.m9396B() & 3;
            int m9396B2 = c5642y.m9396B();
            int i10 = c5642y.f22536b;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < m9396B2; i13++) {
                c5642y.m9409O(1);
                int m9402H = c5642y.m9402H();
                for (int i14 = 0; i14 < m9402H; i14++) {
                    int m9402H2 = c5642y.m9402H();
                    i12 += m9402H2 + 4;
                    c5642y.m9409O(m9402H2);
                }
            }
            c5642y.m9408N(i10);
            byte[] bArr = new byte[i12];
            C0064d0 c0064d02 = c0064d0;
            String str = null;
            int i15 = 0;
            int i16 = 0;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            int i22 = -1;
            int i23 = -1;
            int i24 = -1;
            int i25 = -1;
            float f8 = 1.0f;
            int i26 = -1;
            while (i15 < m9396B2) {
                int m9396B3 = c5642y.m9396B() & 63;
                int m9402H3 = c5642y.m9402H();
                C0064d0 c0064d03 = c0064d02;
                int i27 = 0;
                while (i27 < m9402H3) {
                    int m9402H4 = c5642y.m9402H();
                    int i28 = m9396B;
                    System.arraycopy(AbstractC5735p.f22740a, i11, bArr, i16, i9);
                    int i29 = i16 + 4;
                    System.arraycopy(c5642y.f22535a, c5642y.f22536b, bArr, i29, m9402H4);
                    if (m9396B3 == 32 && i27 == 0) {
                        c0064d03 = AbstractC5735p.m9541i(bArr, i29, i29 + m9402H4);
                    } else {
                        if (m9396B3 == 33 && i27 == 0) {
                            C5731l m9540h = AbstractC5735p.m9540h(bArr, i29, i29 + m9402H4, c0064d03);
                            i17 = m9540h.f22703a + 1;
                            i18 = m9540h.f22709g;
                            int i30 = m9540h.f22710h;
                            i20 = m9540h.f22705c + 8;
                            i21 = m9540h.f22706d + 8;
                            int i31 = m9540h.f22713k;
                            i19 = i30;
                            int i32 = m9540h.f22714l;
                            int i33 = m9540h.f22715m;
                            float f9 = m9540h.f22711i;
                            int i34 = m9540h.f22712j;
                            C5728i c5728i = m9540h.f22704b;
                            if (c5728i != null) {
                                i8 = i34;
                                str = AbstractC5623f.m9367b(c5728i.f22690a, c5728i.f22692c, c5728i.f22693d, c5728i.f22695f, c5728i.f22691b, c5728i.f22694e);
                            } else {
                                i8 = i34;
                            }
                            i26 = i8;
                            f8 = f9;
                            i24 = i33;
                            i23 = i32;
                            i22 = i31;
                        } else if (m9396B3 == 39 && i27 == 0 && (m9539g = AbstractC5735p.m9539g(bArr, i29, i29 + m9402H4)) != null && c0064d03 != null) {
                            i11 = 0;
                            i25 = m9539g.f18300a == ((C5727h) ((AbstractC8318Q) c0064d03.f163n).get(0)).f22689b ? 4 : 5;
                        }
                        i11 = 0;
                    }
                    i16 = i29 + m9402H4;
                    c5642y.m9409O(m9402H4);
                    i27++;
                    m9396B = i28;
                    i9 = 4;
                }
                i15++;
                c0064d02 = c0064d03;
                i9 = 4;
            }
            return new C1752x(i12 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), m9396B + 1, i17, i18, i19, i20, i21, i22, i23, i24, i25, f8, i26, str, c0064d02);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw C4670V.m7743a(e3, "Error parsing".concat(z8 ? "L-HEVC config" : "HEVC config"));
        }
    }
}
