package p080J2;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import p018C0.C0428b;
import p072I2.C1740l;
import p072I2.C1742n;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.C1754z;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4670V;
import p172U1.C4709r;
import p199X1.AbstractC5617G;
import p237b3.C6338a;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: J2.a */
/* loaded from: classes3.dex */
public final class C1901a implements InterfaceC1743o {

    /* renamed from: q */
    public static final int[] f6857q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: r */
    public static final int[] f6858r = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: s */
    public static final byte[] f6859s;

    /* renamed from: t */
    public static final byte[] f6860t;

    /* renamed from: b */
    public final C1742n f6862b;

    /* renamed from: c */
    public boolean f6863c;

    /* renamed from: d */
    public long f6864d;

    /* renamed from: e */
    public int f6865e;

    /* renamed from: f */
    public int f6866f;

    /* renamed from: h */
    public int f6868h;

    /* renamed from: i */
    public long f6869i;

    /* renamed from: j */
    public InterfaceC1745q f6870j;

    /* renamed from: k */
    public InterfaceC1724I f6871k;

    /* renamed from: l */
    public InterfaceC1724I f6872l;

    /* renamed from: m */
    public InterfaceC1718C f6873m;

    /* renamed from: n */
    public boolean f6874n;

    /* renamed from: o */
    public long f6875o;

    /* renamed from: p */
    public boolean f6876p;

    /* renamed from: a */
    public final byte[] f6861a = new byte[1];

    /* renamed from: g */
    public int f6867g = -1;

    static {
        String str = AbstractC5617G.f22445a;
        Charset charset = StandardCharsets.UTF_8;
        f6859s = "#!AMR\n".getBytes(charset);
        f6860t = "#!AMR-WB\n".getBytes(charset);
    }

    public C1901a() {
        C1742n c1742n = new C1742n();
        this.f6862b = c1742n;
        this.f6872l = c1742n;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        this.f6864d = 0L;
        this.f6865e = 0;
        this.f6866f = 0;
        this.f6875o = j9;
        InterfaceC1718C interfaceC1718C = this.f6873m;
        if (!(interfaceC1718C instanceof C1754z)) {
            if (j8 == 0 || !(interfaceC1718C instanceof C6338a)) {
                this.f6869i = 0L;
                return;
            } else {
                this.f6869i = (Math.max(0L, j8 - ((C6338a) interfaceC1718C).f25595b) * 8000000) / r7.f25598e;
                return;
            }
        }
        C1754z c1754z = (C1754z) interfaceC1718C;
        C0428b c0428b = c1754z.f6275b;
        long m1016f = c0428b.f1522a == 0 ? -9223372036854775807L : c0428b.m1016f(AbstractC5617G.m9284b(c1754z.f6274a, j8));
        this.f6869i = m1016f;
        if (Math.abs(this.f6875o - m1016f) < 20000) {
            return;
        }
        this.f6874n = true;
        this.f6872l = this.f6862b;
    }

    /* renamed from: c */
    public final int m3938c(C1740l c1740l) {
        boolean z8;
        c1740l.f6226r = 0;
        byte[] bArr = this.f6861a;
        c1740l.mo1735F(bArr, 0, 1, false);
        byte b8 = bArr[0];
        if ((b8 & 131) > 0) {
            throw C4670V.m7743a(null, "Invalid padding bits for frame header " + ((int) b8));
        }
        int i8 = (b8 >> 3) & 15;
        if (i8 >= 0 && i8 <= 15 && (((z8 = this.f6863c) && (i8 < 10 || i8 > 13)) || (!z8 && (i8 < 12 || i8 > 14)))) {
            return z8 ? f6858r[i8] : f6857q[i8];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.f6863c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i8);
        throw C4670V.m7743a(null, sb.toString());
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    /* renamed from: e */
    public final boolean m3939e(C1740l c1740l) {
        c1740l.f6226r = 0;
        byte[] bArr = f6859s;
        byte[] bArr2 = new byte[bArr.length];
        c1740l.mo1735F(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.f6863c = false;
            c1740l.m3824f(bArr.length, false);
            return true;
        }
        c1740l.f6226r = 0;
        byte[] bArr3 = f6860t;
        byte[] bArr4 = new byte[bArr3.length];
        c1740l.mo1735F(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f6863c = true;
        c1740l.m3824f(bArr3.length, false);
        return true;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        return m3939e((C1740l) interfaceC1744p);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f6870j = interfaceC1745q;
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(0, 1);
        this.f6871k = mo233B;
        this.f6872l = mo233B;
        interfaceC1745q.mo243i();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013c  */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        int m3938c;
        InterfaceC1718C interfaceC1718C;
        long j8;
        int mo293a;
        AbstractC3489c.m6427G(this.f6871k);
        String str = AbstractC5617G.f22445a;
        if (((C1740l) interfaceC1744p).f6224p == 0 && !m3939e((C1740l) interfaceC1744p)) {
            throw C4670V.m7743a(null, "Could not find AMR header.");
        }
        if (!this.f6876p) {
            this.f6876p = true;
            boolean z8 = this.f6863c;
            String str2 = z8 ? "audio/amr-wb" : "audio/amr";
            String str3 = z8 ? "audio/amr-wb" : "audio/3gpp";
            int i8 = z8 ? 16000 : 8000;
            int i9 = z8 ? f6858r[8] : f6857q[7];
            InterfaceC1724I interfaceC1724I = this.f6871k;
            C4709r c4709r = new C4709r();
            c4709r.f18479l = AbstractC4668T.m7742q(str2);
            c4709r.f18480m = AbstractC4668T.m7742q(str3);
            c4709r.f18481n = i9;
            c4709r.f18458E = 1;
            c4709r.f18459F = i8;
            AbstractC7166j.m12523q(c4709r, interfaceC1724I);
        }
        int i10 = 0;
        if (this.f6866f == 0) {
            try {
                m3938c = m3938c((C1740l) interfaceC1744p);
                this.f6865e = m3938c;
                this.f6866f = m3938c;
                if (this.f6867g == -1) {
                    long j9 = ((C1740l) interfaceC1744p).f6224p;
                    this.f6867g = m3938c;
                }
                if (this.f6867g == m3938c) {
                    this.f6868h++;
                }
                interfaceC1718C = this.f6873m;
            } catch (EOFException unused) {
            }
            if (interfaceC1718C instanceof C1754z) {
                C1754z c1754z = (C1754z) interfaceC1718C;
                long j10 = this.f6869i + this.f6864d + 20000;
                j8 = 20000;
                long j11 = ((C1740l) interfaceC1744p).f6224p + m3938c;
                C0428b c0428b = c1754z.f6275b;
                int i11 = c0428b.f1522a;
                if (i11 == 0 || j10 - c0428b.m1016f(i11 - 1) >= 100000) {
                    C0428b c0428b2 = c1754z.f6275b;
                    int i12 = c0428b2.f1522a;
                    C0428b c0428b3 = c1754z.f6274a;
                    if (i12 == 0 && j10 > 0) {
                        c0428b3.m1011a(0L);
                        c0428b2.m1011a(0L);
                    }
                    c0428b3.m1011a(j11);
                    c0428b2.m1011a(j10);
                }
                if (this.f6874n && Math.abs(this.f6875o - j10) < 20000) {
                    this.f6874n = false;
                    this.f6872l = this.f6871k;
                }
                mo293a = this.f6872l.mo293a(interfaceC1744p, this.f6866f, true);
                if (mo293a != -1) {
                    int i13 = this.f6866f - mo293a;
                    this.f6866f = i13;
                    if (i13 <= 0) {
                        this.f6872l.mo294b(this.f6869i + this.f6864d, 1, this.f6865e, 0, null);
                        this.f6864d += j8;
                    }
                    if (this.f6873m == null) {
                        C1748t c1748t = new C1748t(-9223372036854775807L);
                        this.f6873m = c1748t;
                        this.f6870j.mo239K(c1748t);
                    }
                    if (i10 == -1) {
                        InterfaceC1718C interfaceC1718C2 = this.f6873m;
                        if (interfaceC1718C2 instanceof C1754z) {
                            ((C1754z) interfaceC1718C2).f6276c = this.f6869i + this.f6864d;
                            this.f6870j.mo239K(interfaceC1718C2);
                            this.f6871k.getClass();
                        }
                    }
                    return i10;
                }
                i10 = -1;
                if (this.f6873m == null) {
                }
                if (i10 == -1) {
                }
                return i10;
            }
        }
        j8 = 20000;
        mo293a = this.f6872l.mo293a(interfaceC1744p, this.f6866f, true);
        if (mo293a != -1) {
        }
        i10 = -1;
        if (this.f6873m == null) {
        }
        if (i10 == -1) {
        }
        return i10;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
