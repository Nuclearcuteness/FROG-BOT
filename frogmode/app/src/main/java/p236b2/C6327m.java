package p236b2;

import java.io.InterruptedIOException;
import p159S4.AbstractC4069E1;
import p181V1.AbstractC4881d;
import p225a2.C5888l;
import p225a2.C5889m;

/* renamed from: b2.m */
/* loaded from: classes3.dex */
public final class C6327m {

    /* renamed from: a */
    public final C6320f f25552a;

    /* renamed from: b */
    public final InterfaceC6316b f25553b;

    /* renamed from: c */
    public final C5889m f25554c;

    /* renamed from: d */
    public final String f25555d;

    /* renamed from: e */
    public final byte[] f25556e;

    /* renamed from: f */
    public final InterfaceC6326l f25557f;

    /* renamed from: g */
    public long f25558g;

    /* renamed from: h */
    public long f25559h;

    /* renamed from: i */
    public long f25560i;

    /* renamed from: j */
    public volatile boolean f25561j;

    public C6327m(C6320f c6320f, C5889m c5889m, byte[] bArr, InterfaceC6326l interfaceC6326l) {
        this.f25552a = c6320f;
        this.f25553b = c6320f.f25526m;
        this.f25554c = c5889m;
        this.f25556e = bArr == null ? new byte[131072] : bArr;
        this.f25557f = interfaceC6326l;
        this.f25555d = c6320f.f25530q.m10892a(c5889m);
        this.f25558g = c5889m.f23184f;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x015f A[Catch: Exception -> 0x0153, TryCatch #2 {Exception -> 0x0153, blocks: (B:62:0x00ea, B:65:0x00f1, B:70:0x0105, B:71:0x00fe, B:79:0x0113, B:81:0x0117, B:84:0x0120, B:86:0x012c, B:90:0x014b, B:91:0x013d, B:92:0x014e, B:97:0x0155, B:98:0x015a, B:103:0x015f, B:106:0x0168, B:111:0x017b, B:112:0x0175), top: B:61:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f1 A[Catch: Exception -> 0x0153, TryCatch #2 {Exception -> 0x0153, blocks: (B:62:0x00ea, B:65:0x00f1, B:70:0x0105, B:71:0x00fe, B:79:0x0113, B:81:0x0117, B:84:0x0120, B:86:0x012c, B:90:0x014b, B:91:0x013d, B:92:0x014e, B:97:0x0155, B:98:0x015a, B:103:0x015f, B:106:0x0168, B:111:0x017b, B:112:0x0175), top: B:61:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0113 A[Catch: Exception -> 0x0153, TryCatch #2 {Exception -> 0x0153, blocks: (B:62:0x00ea, B:65:0x00f1, B:70:0x0105, B:71:0x00fe, B:79:0x0113, B:81:0x0117, B:84:0x0120, B:86:0x012c, B:90:0x014b, B:91:0x013d, B:92:0x014e, B:97:0x0155, B:98:0x015a, B:103:0x015f, B:106:0x0168, B:111:0x017b, B:112:0x0175), top: B:61:0x00ea }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10894a() {
        long j8;
        int i8;
        long j9;
        long j10;
        InterfaceC6326l interfaceC6326l;
        long j11;
        long j12;
        if (this.f25561j) {
            throw new InterruptedIOException();
        }
        C5889m c5889m = this.f25554c;
        long j13 = c5889m.f23184f;
        long j14 = c5889m.f23185g;
        C6336v c6336v = (C6336v) this.f25553b;
        this.f25560i = c6336v.m10921h(j13, j14, this.f25555d);
        long j15 = c5889m.f23185g;
        long j16 = -1;
        if (j15 != -1) {
            this.f25559h = c5889m.f23184f + j15;
        } else {
            long m7225k = AbstractC4069E1.m7225k(c6336v.m10924k(this.f25555d));
            if (m7225k == -1) {
                m7225k = -1;
            }
            this.f25559h = m7225k;
        }
        InterfaceC6326l interfaceC6326l2 = this.f25557f;
        if (interfaceC6326l2 != null) {
            long j17 = this.f25559h;
            interfaceC6326l2.mo253b(j17 == -1 ? -1L : j17 - this.f25554c.f23184f, this.f25560i, 0L);
        }
        while (true) {
            long j18 = this.f25559h;
            if (j18 != j16 && this.f25558g >= j18) {
                return;
            }
            if (this.f25561j) {
                throw new InterruptedIOException();
            }
            long j19 = this.f25559h;
            C6336v c6336v2 = c6336v;
            long m10922i = c6336v2.m10922i(this.f25558g, j19 == j16 ? Long.MAX_VALUE : j19 - this.f25558g, this.f25555d);
            if (m10922i > 0) {
                this.f25558g += m10922i;
                j9 = j16;
            } else {
                long j20 = -m10922i;
                if (j20 == Long.MAX_VALUE) {
                    j20 = j16;
                }
                long j21 = this.f25558g;
                boolean z8 = true;
                int i9 = 0;
                boolean z9 = j21 + j20 == this.f25559h || j20 == j16;
                C6320f c6320f = this.f25552a;
                if (j20 != j16) {
                    C5888l m9750a = c5889m.m9750a();
                    m9750a.f23175f = j21;
                    m9750a.f23176g = j20;
                    try {
                        j8 = c6320f.mo346w(m9750a.m9748a());
                    } catch (Exception unused) {
                        AbstractC4881d.m8105i(c6320f);
                    }
                    if (!z8) {
                        if (this.f25561j) {
                            throw new InterruptedIOException();
                        }
                        C5888l m9750a2 = c5889m.m9750a();
                        m9750a2.f23175f = j21;
                        m9750a2.f23176g = j16;
                        try {
                            j8 = c6320f.mo346w(m9750a2.m9748a());
                        } catch (Exception e3) {
                            AbstractC4881d.m8105i(c6320f);
                            throw e3;
                        }
                    }
                    if (z9 && j8 != j16) {
                        j12 = j8 + j21;
                        try {
                            if (this.f25559h == j12) {
                                this.f25559h = j12;
                                InterfaceC6326l interfaceC6326l3 = this.f25557f;
                                if (interfaceC6326l3 != null) {
                                    interfaceC6326l3.mo253b(j12 == j16 ? j16 : j12 - this.f25554c.f23184f, this.f25560i, 0L);
                                }
                            }
                        } catch (Exception e8) {
                            AbstractC4881d.m8105i(c6320f);
                            throw e8;
                        }
                    }
                    i8 = 0;
                    int i10 = 0;
                    while (i8 != -1) {
                        if (this.f25561j) {
                            throw new InterruptedIOException();
                        }
                        byte[] bArr = this.f25556e;
                        i8 = c6320f.mo343N(bArr, i9, bArr.length);
                        if (i8 != -1) {
                            long j22 = i8;
                            long j23 = j16;
                            long j24 = this.f25560i + j22;
                            this.f25560i = j24;
                            InterfaceC6326l interfaceC6326l4 = this.f25557f;
                            if (interfaceC6326l4 != null) {
                                long j25 = this.f25559h;
                                if (j25 == j23) {
                                    j10 = j24;
                                    interfaceC6326l = interfaceC6326l4;
                                    j11 = j23;
                                } else {
                                    j10 = j24;
                                    interfaceC6326l = interfaceC6326l4;
                                    j11 = j25 - this.f25554c.f23184f;
                                }
                                interfaceC6326l.mo253b(j11, j10, j22);
                            }
                            i10 += i8;
                            j16 = j23;
                            i9 = 0;
                        }
                    }
                    j9 = j16;
                    if (z9) {
                        long j26 = i10 + j21;
                        if (this.f25559h != j26) {
                            this.f25559h = j26;
                            InterfaceC6326l interfaceC6326l5 = this.f25557f;
                            if (interfaceC6326l5 != null) {
                                interfaceC6326l5.mo253b(j26 == j9 ? j9 : j26 - this.f25554c.f23184f, this.f25560i, 0L);
                            }
                        }
                    }
                    c6320f.close();
                    this.f25558g = j21 + i10;
                }
                j8 = j16;
                z8 = false;
                if (!z8) {
                }
                if (z9) {
                    j12 = j8 + j21;
                    if (this.f25559h == j12) {
                    }
                }
                i8 = 0;
                int i102 = 0;
                while (i8 != -1) {
                }
                j9 = j16;
                if (z9) {
                }
                c6320f.close();
                this.f25558g = j21 + i102;
            }
            c6336v = c6336v2;
            j16 = j9;
        }
    }
}
