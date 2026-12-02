package p362p3;

import p072I2.C1740l;
import p199X1.AbstractC5617G;
import p199X1.C5615E;
import p199X1.C5642y;

/* renamed from: p3.x */
/* loaded from: classes3.dex */
public final class C10610x {

    /* renamed from: a */
    public final /* synthetic */ int f45254a;

    /* renamed from: b */
    public final C5615E f45255b;

    /* renamed from: c */
    public final C5642y f45256c;

    /* renamed from: d */
    public boolean f45257d;

    /* renamed from: e */
    public boolean f45258e;

    /* renamed from: f */
    public boolean f45259f;

    /* renamed from: g */
    public long f45260g;

    /* renamed from: h */
    public long f45261h;

    /* renamed from: i */
    public long f45262i;

    public C10610x(int i8) {
        this.f45254a = i8;
        switch (i8) {
            case 1:
                this.f45255b = new C5615E(0L);
                this.f45260g = -9223372036854775807L;
                this.f45261h = -9223372036854775807L;
                this.f45262i = -9223372036854775807L;
                this.f45256c = new C5642y();
                break;
            default:
                this.f45255b = new C5615E(0L);
                this.f45260g = -9223372036854775807L;
                this.f45261h = -9223372036854775807L;
                this.f45262i = -9223372036854775807L;
                this.f45256c = new C5642y();
                break;
        }
    }

    /* renamed from: b */
    public static int m17130b(int i8, byte[] bArr) {
        return (bArr[i8 + 3] & 255) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8 + 2] & 255) << 8);
    }

    /* renamed from: c */
    public static long m17131c(C5642y c5642y) {
        int i8 = c5642y.f22536b;
        if (c5642y.m9410a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c5642y.m9418l(bArr, 0, 9);
        c5642y.m9408N(i8);
        byte b8 = bArr[0];
        if ((b8 & 196) == 68) {
            byte b9 = bArr[2];
            if ((b9 & 4) == 4) {
                byte b10 = bArr[4];
                if ((b10 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j8 = b8;
                    long j9 = b9;
                    return ((j9 & 3) << 13) | ((j8 & 3) << 28) | (((56 & j8) >> 3) << 30) | ((bArr[1] & 255) << 20) | (((j9 & 248) >> 3) << 15) | ((bArr[3] & 255) << 5) | ((b10 & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public final void m17132a(C1740l c1740l) {
        switch (this.f45254a) {
            case 0:
                byte[] bArr = AbstractC5617G.f22446b;
                C5642y c5642y = this.f45256c;
                c5642y.getClass();
                c5642y.m9406L(bArr.length, bArr);
                this.f45257d = true;
                c1740l.f6226r = 0;
                break;
            default:
                byte[] bArr2 = AbstractC5617G.f22446b;
                C5642y c5642y2 = this.f45256c;
                c5642y2.getClass();
                c5642y2.m9406L(bArr2.length, bArr2);
                this.f45257d = true;
                c1740l.f6226r = 0;
                break;
        }
    }
}
