package p246c3;

import p072I2.InterfaceC1724I;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.C5642y;

/* renamed from: c3.h */
/* loaded from: classes3.dex */
public final class C6478h {

    /* renamed from: a */
    public final InterfaceC1724I f26062a;

    /* renamed from: d */
    public C6490t f26065d;

    /* renamed from: e */
    public C6475e f26066e;

    /* renamed from: f */
    public int f26067f;

    /* renamed from: g */
    public int f26068g;

    /* renamed from: h */
    public int f26069h;

    /* renamed from: i */
    public int f26070i;

    /* renamed from: j */
    public final C4711s f26071j;

    /* renamed from: m */
    public boolean f26074m;

    /* renamed from: b */
    public final C6489s f26063b = new C6489s();

    /* renamed from: c */
    public final C5642y f26064c = new C5642y();

    /* renamed from: k */
    public final C5642y f26072k = new C5642y(1);

    /* renamed from: l */
    public final C5642y f26073l = new C5642y();

    public C6478h(InterfaceC1724I interfaceC1724I, C6490t c6490t, C6475e c6475e, C4711s c4711s) {
        this.f26062a = interfaceC1724I;
        this.f26065d = c6490t;
        this.f26066e = c6475e;
        this.f26071j = c4711s;
        this.f26065d = c6490t;
        this.f26066e = c6475e;
        interfaceC1724I.mo298f(c4711s);
        m11230e();
    }

    /* renamed from: a */
    public final int m11226a() {
        int i8 = !this.f26074m ? this.f26065d.f26211g[this.f26067f] : this.f26063b.f26197j[this.f26067f] ? 1 : 0;
        return m11227b() != null ? i8 | 1073741824 : i8;
    }

    /* renamed from: b */
    public final C6488r m11227b() {
        if (this.f26074m) {
            C6489s c6489s = this.f26063b;
            C6475e c6475e = c6489s.f26188a;
            String str = AbstractC5617G.f22445a;
            int i8 = c6475e.f26054a;
            C6488r c6488r = c6489s.f26200m;
            if (c6488r == null) {
                C6488r[] c6488rArr = this.f26065d.f26205a.f26182l;
                c6488r = c6488rArr == null ? null : c6488rArr[i8];
            }
            if (c6488r != null && c6488r.f26183a) {
                return c6488r;
            }
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m11228c() {
        this.f26067f++;
        if (!this.f26074m) {
            return false;
        }
        int i8 = this.f26068g + 1;
        this.f26068g = i8;
        int[] iArr = this.f26063b.f26194g;
        int i9 = this.f26069h;
        if (i8 != iArr[i9]) {
            return true;
        }
        this.f26069h = i9 + 1;
        this.f26068g = 0;
        return false;
    }

    /* renamed from: d */
    public final int m11229d(int i8, int i9) {
        C5642y c5642y;
        C6488r m11227b = m11227b();
        if (m11227b == null) {
            return 0;
        }
        C6489s c6489s = this.f26063b;
        int i10 = m11227b.f26186d;
        if (i10 != 0) {
            c5642y = c6489s.f26201n;
        } else {
            String str = AbstractC5617G.f22445a;
            byte[] bArr = m11227b.f26187e;
            int length = bArr.length;
            C5642y c5642y2 = this.f26073l;
            c5642y2.m9406L(length, bArr);
            i10 = bArr.length;
            c5642y = c5642y2;
        }
        boolean z8 = c6489s.f26198k && c6489s.f26199l[this.f26067f];
        boolean z9 = z8 || i9 != 0;
        C5642y c5642y3 = this.f26072k;
        c5642y3.f22535a[0] = (byte) ((z9 ? 128 : 0) | i10);
        c5642y3.m9408N(0);
        InterfaceC1724I interfaceC1724I = this.f26062a;
        interfaceC1724I.mo295c(c5642y3, 1, 1);
        interfaceC1724I.mo295c(c5642y, i10, 1);
        if (!z9) {
            return i10 + 1;
        }
        C5642y c5642y4 = this.f26064c;
        if (!z8) {
            c5642y4.m9405K(8);
            byte[] bArr2 = c5642y4.f22535a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i9 & 255);
            bArr2[4] = (byte) ((i8 >> 24) & 255);
            bArr2[5] = (byte) ((i8 >> 16) & 255);
            bArr2[6] = (byte) ((i8 >> 8) & 255);
            bArr2[7] = (byte) (i8 & 255);
            interfaceC1724I.mo295c(c5642y4, 8, 1);
            return i10 + 9;
        }
        C5642y c5642y5 = c6489s.f26201n;
        int m9402H = c5642y5.m9402H();
        c5642y5.m9409O(-2);
        int i11 = (m9402H * 6) + 2;
        if (i9 != 0) {
            c5642y4.m9405K(i11);
            byte[] bArr3 = c5642y4.f22535a;
            c5642y5.m9418l(bArr3, 0, i11);
            int i12 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i9;
            bArr3[2] = (byte) ((i12 >> 8) & 255);
            bArr3[3] = (byte) (i12 & 255);
        } else {
            c5642y4 = c5642y5;
        }
        interfaceC1724I.mo295c(c5642y4, i11, 1);
        return i10 + 1 + i11;
    }

    /* renamed from: e */
    public final void m11230e() {
        C6489s c6489s = this.f26063b;
        c6489s.f26191d = 0;
        c6489s.f26203p = 0L;
        c6489s.f26204q = false;
        c6489s.f26198k = false;
        c6489s.f26202o = false;
        c6489s.f26200m = null;
        this.f26067f = 0;
        this.f26069h = 0;
        this.f26068g = 0;
        this.f26070i = 0;
        this.f26074m = false;
    }
}
