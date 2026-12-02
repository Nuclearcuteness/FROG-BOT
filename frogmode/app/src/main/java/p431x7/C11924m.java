package p431x7;

import p042E7.C0943p;

/* renamed from: x7.m */
/* loaded from: classes3.dex */
public final class C11924m extends C11922k {

    /* renamed from: c */
    public final boolean f50385c;

    public C11924m(C0943p c0943p, boolean z8) {
        super(c0943p);
        this.f50385c = z8;
    }

    @Override // p431x7.C11922k
    /* renamed from: d */
    public final void mo19139d(byte b8) {
        if (this.f50385c) {
            mo19145j(String.valueOf(b8 & 255));
        } else {
            m19143h(String.valueOf(b8 & 255));
        }
    }

    @Override // p431x7.C11922k
    /* renamed from: f */
    public final void mo19141f(int i8) {
        if (this.f50385c) {
            mo19145j(Long.toString(4294967295L & i8, 10));
        } else {
            m19143h(Long.toString(4294967295L & i8, 10));
        }
    }

    @Override // p431x7.C11922k
    /* renamed from: g */
    public final void mo19142g(long j8) {
        int i8 = 63;
        String str = "0";
        if (this.f50385c) {
            if (j8 != 0) {
                if (j8 > 0) {
                    str = Long.toString(j8, 10);
                } else {
                    char[] cArr = new char[64];
                    long j9 = (j8 >>> 1) / 5;
                    long j10 = 10;
                    cArr[63] = Character.forDigit((int) (j8 - (j9 * j10)), 10);
                    while (j9 > 0) {
                        i8--;
                        cArr[i8] = Character.forDigit((int) (j9 % j10), 10);
                        j9 /= j10;
                    }
                    str = new String(cArr, i8, 64 - i8);
                }
            }
            mo19145j(str);
            return;
        }
        if (j8 != 0) {
            if (j8 > 0) {
                str = Long.toString(j8, 10);
            } else {
                char[] cArr2 = new char[64];
                long j11 = (j8 >>> 1) / 5;
                long j12 = 10;
                cArr2[63] = Character.forDigit((int) (j8 - (j11 * j12)), 10);
                while (j11 > 0) {
                    i8--;
                    cArr2[i8] = Character.forDigit((int) (j11 % j12), 10);
                    j11 /= j12;
                }
                str = new String(cArr2, i8, 64 - i8);
            }
        }
        m19143h(str);
    }

    @Override // p431x7.C11922k
    /* renamed from: i */
    public final void mo19144i(short s7) {
        if (this.f50385c) {
            mo19145j(String.valueOf(s7 & 65535));
        } else {
            m19143h(String.valueOf(s7 & 65535));
        }
    }
}
