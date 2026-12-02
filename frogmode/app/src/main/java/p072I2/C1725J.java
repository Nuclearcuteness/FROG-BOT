package p072I2;

import p129P.AbstractC3489c;

/* renamed from: I2.J */
/* loaded from: classes3.dex */
public final class C1725J {

    /* renamed from: a */
    public final byte[] f6128a = new byte[10];

    /* renamed from: b */
    public boolean f6129b;

    /* renamed from: c */
    public int f6130c;

    /* renamed from: d */
    public long f6131d;

    /* renamed from: e */
    public int f6132e;

    /* renamed from: f */
    public int f6133f;

    /* renamed from: g */
    public int f6134g;

    /* renamed from: a */
    public final void m3765a(InterfaceC1724I interfaceC1724I, C1723H c1723h) {
        if (this.f6130c > 0) {
            interfaceC1724I.mo294b(this.f6131d, this.f6132e, this.f6133f, this.f6134g, c1723h);
            this.f6130c = 0;
        }
    }

    /* renamed from: b */
    public final void m3766b(InterfaceC1724I interfaceC1724I, long j8, int i8, int i9, int i10, C1723H c1723h) {
        AbstractC3489c.m6425E("TrueHD chunk samples must be contiguous in the sample queue.", this.f6134g <= i9 + i10);
        if (this.f6129b) {
            int i11 = this.f6130c;
            int i12 = i11 + 1;
            this.f6130c = i12;
            if (i11 == 0) {
                this.f6131d = j8;
                this.f6132e = i8;
                this.f6133f = 0;
            }
            this.f6133f += i9;
            this.f6134g = i10;
            if (i12 >= 16) {
                m3765a(interfaceC1724I, c1723h);
            }
        }
    }

    /* renamed from: c */
    public final void m3767c(InterfaceC1744p interfaceC1744p) {
        if (this.f6129b) {
            return;
        }
        byte[] bArr = this.f6128a;
        int i8 = 0;
        interfaceC1744p.mo1739L(bArr, 0, 10);
        interfaceC1744p.mo1765x();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b8 = bArr[7];
            if ((b8 & 254) == 186) {
                i8 = 40 << ((bArr[(b8 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i8 == 0) {
            return;
        }
        this.f6129b = true;
    }
}
