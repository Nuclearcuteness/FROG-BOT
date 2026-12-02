package p371q3;

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import p037E2.C0727i;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p189W0.C5197k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: q3.d */
/* loaded from: classes3.dex */
public final class C10696d implements InterfaceC1743o {

    /* renamed from: a */
    public InterfaceC1745q f45566a;

    /* renamed from: b */
    public InterfaceC1724I f45567b;

    /* renamed from: c */
    public int f45568c;

    /* renamed from: d */
    public long f45569d;

    /* renamed from: e */
    public InterfaceC10694b f45570e;

    /* renamed from: f */
    public int f45571f;

    /* renamed from: g */
    public long f45572g;

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        this.f45568c = j8 == 0 ? 0 : 4;
        InterfaceC10694b interfaceC10694b = this.f45570e;
        if (interfaceC10694b != null) {
            interfaceC10694b.mo17182c(j9);
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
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
        return AbstractC10697e.m17184a((C1740l) interfaceC1744p);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f45566a = interfaceC1745q;
        this.f45567b = interfaceC1745q.mo233B(0, 1);
        interfaceC1745q.mo243i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x022b, code lost:
    
        if (r14 != 65534) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0257  */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        byte[] bArr;
        int i8;
        int m9262G;
        AbstractC3489c.m6427G(this.f45567b);
        String str = AbstractC5617G.f22445a;
        int i9 = this.f45568c;
        if (i9 == 0) {
            AbstractC3489c.m6426F(((C1740l) interfaceC1744p).f6224p == 0);
            int i10 = this.f45571f;
            if (i10 != -1) {
                ((C1740l) interfaceC1744p).m3824f(i10, false);
                this.f45568c = 4;
                return 0;
            }
            C1740l c1740l = (C1740l) interfaceC1744p;
            if (!AbstractC10697e.m17184a(c1740l)) {
                throw C4670V.m7743a(null, "Unsupported or unrecognized wav file type.");
            }
            c1740l.m3824f((int) (c1740l.mo1737H() - c1740l.f6224p), false);
            this.f45568c = 1;
            return 0;
        }
        long j8 = -1;
        if (i9 == 1) {
            C5642y c5642y = new C5642y(8);
            C1740l c1740l2 = (C1740l) interfaceC1744p;
            C0727i m1590b = C0727i.m1590b(c1740l2, c5642y);
            if (m1590b.f2552a != 1685272116) {
                c1740l2.f6226r = 0;
            } else {
                c1740l2.m3819a(8, false);
                c5642y.m9408N(0);
                C1740l c1740l3 = (C1740l) interfaceC1744p;
                c1740l3.mo1735F(c5642y.f22535a, 0, 8, false);
                j8 = c5642y.m9423q();
                c1740l3.m3824f(((int) m1590b.f2553b) + 8, false);
            }
            this.f45569d = j8;
            this.f45568c = 2;
            return 0;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 != 4) {
                    throw new IllegalStateException();
                }
                AbstractC3489c.m6426F(this.f45572g != -1);
                long j9 = this.f45572g - ((C1740l) interfaceC1744p).f6224p;
                InterfaceC10694b interfaceC10694b = this.f45570e;
                interfaceC10694b.getClass();
                return interfaceC10694b.mo17181b((C1740l) interfaceC1744p, j9) ? -1 : 0;
            }
            ((C1740l) interfaceC1744p).f6226r = 0;
            C1740l c1740l4 = (C1740l) interfaceC1744p;
            C0727i m17185b = AbstractC10697e.m17185b(1684108385, c1740l4, new C5642y(8));
            c1740l4.m3824f(8, false);
            Pair create = Pair.create(Long.valueOf(c1740l4.f6224p), Long.valueOf(m17185b.f2553b));
            this.f45571f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j10 = this.f45569d;
            if (j10 != -1 && longValue == 4294967295L) {
                longValue = j10;
            }
            long j11 = this.f45571f + longValue;
            this.f45572g = j11;
            long j12 = c1740l4.f6223o;
            if (j12 != -1 && j11 > j12) {
                AbstractC5622e.m9364k("WavExtractor", "Data exceeds input length: " + this.f45572g + ", " + j12);
                this.f45572g = j12;
            }
            InterfaceC10694b interfaceC10694b2 = this.f45570e;
            interfaceC10694b2.getClass();
            interfaceC10694b2.mo17180a(this.f45571f, this.f45572g);
            this.f45568c = 4;
            return 0;
        }
        C5642y c5642y2 = new C5642y(16);
        C1740l c1740l5 = (C1740l) interfaceC1744p;
        long j13 = AbstractC10697e.m17185b(1718449184, c1740l5, c5642y2).f2553b;
        AbstractC3489c.m6426F(j13 >= 16);
        c1740l5.mo1735F(c5642y2.f22535a, 0, 16, false);
        c5642y2.m9408N(0);
        int m9427u = c5642y2.m9427u();
        int m9427u2 = c5642y2.m9427u();
        int m9426t = c5642y2.m9426t();
        c5642y2.m9426t();
        int m9427u3 = c5642y2.m9427u();
        int m9427u4 = c5642y2.m9427u();
        int i11 = ((int) j13) - 16;
        if (i11 > 0) {
            bArr = new byte[i11];
            ((C1740l) interfaceC1744p).mo1735F(bArr, 0, i11, false);
            if (m9427u == 65534 && i11 == 24) {
                C5642y c5642y3 = new C5642y(bArr);
                c5642y3.m9427u();
                int m9427u5 = c5642y3.m9427u();
                if (m9427u5 != 0 && m9427u5 != m9427u4) {
                    throw C4670V.m7745c("validBits ( " + m9427u5 + ")  != bitsPerSample( " + m9427u4 + ") are not supported");
                }
                int m9426t2 = c5642y3.m9426t();
                if ((m9426t2 >> 18) != 0) {
                    throw C4670V.m7745c("invalid channel mask " + m9426t2);
                }
                if (m9426t2 != 0 && Integer.bitCount(m9426t2) != m9427u2) {
                    throw C4670V.m7745c("invalid number of channels (" + Integer.bitCount(m9426t2) + ") in channel mask " + m9426t2);
                }
                int m9427u6 = c5642y3.m9427u();
                byte[] bArr2 = new byte[14];
                c5642y3.m9418l(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, AbstractC10697e.f45573a) && !Arrays.equals(bArr2, AbstractC10697e.f45574b)) {
                    throw C4670V.m7745c("invalid wav format extension guid");
                }
                i8 = m9427u6;
                byte[] bArr3 = bArr;
                C1740l c1740l6 = (C1740l) interfaceC1744p;
                c1740l6.m3824f((int) (c1740l6.mo1737H() - c1740l6.f6224p), false);
                C5197k c5197k = new C5197k(i8, m9427u2, m9426t, m9427u3, m9427u4, bArr3);
                if (i8 != 17) {
                    this.f45570e = new C10693a(this.f45566a, this.f45567b, c5197k);
                } else if (i8 == 6) {
                    this.f45570e = new C10695c(this.f45566a, this.f45567b, c5197k, "audio/g711-alaw", -1);
                } else if (i8 == 7) {
                    this.f45570e = new C10695c(this.f45566a, this.f45567b, c5197k, "audio/g711-mlaw", -1);
                } else {
                    if (i8 != 1) {
                        if (i8 == 3) {
                            if (m9427u4 == 32) {
                                m9262G = 4;
                                if (m9262G == 0) {
                                    throw C4670V.m7745c("Unsupported WAV format type: " + i8);
                                }
                                this.f45570e = new C10695c(this.f45566a, this.f45567b, c5197k, "audio/raw", m9262G);
                            }
                        }
                        m9262G = 0;
                        if (m9262G == 0) {
                        }
                    }
                    m9262G = AbstractC5617G.m9262G(m9427u4, ByteOrder.LITTLE_ENDIAN);
                    if (m9262G == 0) {
                    }
                }
                this.f45568c = 3;
                return 0;
            }
        } else {
            bArr = AbstractC5617G.f22446b;
        }
        i8 = m9427u;
        byte[] bArr32 = bArr;
        C1740l c1740l62 = (C1740l) interfaceC1744p;
        c1740l62.m3824f((int) (c1740l62.mo1737H() - c1740l62.f6224p), false);
        C5197k c5197k2 = new C5197k(i8, m9427u2, m9426t, m9427u3, m9427u4, bArr32);
        if (i8 != 17) {
        }
        this.f45568c = 3;
        return 0;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
