package p237b3;

import p072I2.C1717B;
import p072I2.C1719D;
import p072I2.InterfaceC1718C;

/* renamed from: b3.a */
/* loaded from: classes3.dex */
public final class C6338a implements InterfaceC6343f, InterfaceC1718C {

    /* renamed from: a */
    public final long f25594a;

    /* renamed from: b */
    public final long f25595b;

    /* renamed from: c */
    public final int f25596c;

    /* renamed from: d */
    public final long f25597d;

    /* renamed from: e */
    public final int f25598e;

    /* renamed from: f */
    public final long f25599f;

    /* renamed from: g */
    public final boolean f25600g;

    /* renamed from: h */
    public final long f25601h;

    /* renamed from: i */
    public final int f25602i;

    /* renamed from: j */
    public final int f25603j;

    /* renamed from: k */
    public final boolean f25604k;

    /* renamed from: l */
    public final long f25605l;

    public C6338a(long j8, long j9, int i8, int i9, boolean z8) {
        this.f25594a = j8;
        this.f25595b = j9;
        this.f25596c = i9 == -1 ? 1 : i9;
        this.f25598e = i8;
        this.f25600g = z8;
        if (j8 == -1) {
            this.f25597d = -1L;
            this.f25599f = -9223372036854775807L;
        } else {
            long j10 = j8 - j9;
            this.f25597d = j10;
            this.f25599f = (Math.max(0L, j10) * 8000000) / i8;
        }
        this.f25601h = j9;
        this.f25602i = i8;
        this.f25603j = i9;
        this.f25604k = z8;
        this.f25605l = j8 == -1 ? -1L : j8;
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: c */
    public final long mo10937c(long j8) {
        return (Math.max(0L, j8 - this.f25595b) * 8000000) / this.f25598e;
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: e */
    public final long mo10938e() {
        return this.f25605l;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        return this.f25597d != -1 || this.f25600g;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        long j9 = this.f25595b;
        long j10 = this.f25597d;
        if (j10 == -1 && !this.f25600g) {
            C1719D c1719d = new C1719D(0L, j9);
            return new C1717B(c1719d, c1719d);
        }
        int i8 = this.f25598e;
        long j11 = this.f25596c;
        long j12 = (((i8 * j8) / 8000000) / j11) * j11;
        if (j10 != -1) {
            j12 = Math.min(j12, j10 - j11);
        }
        long max = Math.max(j12, 0L) + j9;
        long max2 = (Math.max(0L, max - j9) * 8000000) / i8;
        C1719D c1719d2 = new C1719D(max2, max);
        if (j10 != -1 && max2 < j8) {
            long j13 = max + j11;
            if (j13 < this.f25594a) {
                return new C1717B(c1719d2, new C1719D((Math.max(0L, j13 - j9) * 8000000) / i8, j13));
            }
        }
        return new C1717B(c1719d2, c1719d2);
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: k */
    public final int mo10939k() {
        return this.f25602i;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        return this.f25599f;
    }
}
