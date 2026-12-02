package p362p3;

import p072I2.InterfaceC1724I;
import p129P.AbstractC3489c;

/* renamed from: p3.l */
/* loaded from: classes3.dex */
public final class C10598l {

    /* renamed from: a */
    public final InterfaceC1724I f45085a;

    /* renamed from: b */
    public boolean f45086b;

    /* renamed from: c */
    public boolean f45087c;

    /* renamed from: d */
    public boolean f45088d;

    /* renamed from: e */
    public int f45089e;

    /* renamed from: f */
    public int f45090f;

    /* renamed from: g */
    public long f45091g;

    /* renamed from: h */
    public long f45092h;

    public C10598l(InterfaceC1724I interfaceC1724I) {
        this.f45085a = interfaceC1724I;
    }

    /* renamed from: a */
    public final void m17119a(byte[] bArr, int i8, int i9) {
        if (this.f45087c) {
            int i10 = this.f45090f;
            int i11 = (i8 + 1) - i10;
            if (i11 >= i9) {
                this.f45090f = (i9 - i8) + i10;
            } else {
                this.f45088d = ((bArr[i11] & 192) >> 6) == 0;
                this.f45087c = false;
            }
        }
    }

    /* renamed from: b */
    public final void m17120b(int i8, long j8, boolean z8) {
        AbstractC3489c.m6426F(this.f45092h != -9223372036854775807L);
        if (this.f45089e == 182 && z8 && this.f45086b) {
            this.f45085a.mo294b(this.f45092h, this.f45088d ? 1 : 0, (int) (j8 - this.f45091g), i8, null);
        }
        if (this.f45089e != 179) {
            this.f45091g = j8;
        }
    }
}
