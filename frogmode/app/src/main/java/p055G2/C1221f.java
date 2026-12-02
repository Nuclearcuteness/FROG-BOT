package p055G2;

import java.util.Arrays;

/* renamed from: G2.f */
/* loaded from: classes3.dex */
public final class C1221f {

    /* renamed from: a */
    public long f4192a;

    /* renamed from: b */
    public long f4193b;

    /* renamed from: c */
    public long f4194c;

    /* renamed from: d */
    public long f4195d;

    /* renamed from: e */
    public long f4196e;

    /* renamed from: f */
    public long f4197f;

    /* renamed from: g */
    public final boolean[] f4198g = new boolean[15];

    /* renamed from: h */
    public int f4199h;

    /* renamed from: a */
    public final boolean m2523a() {
        return this.f4195d > 15 && this.f4199h == 0;
    }

    /* renamed from: b */
    public final void m2524b(long j8) {
        long j9 = this.f4195d;
        if (j9 == 0) {
            this.f4192a = j8;
        } else if (j9 == 1) {
            long j10 = j8 - this.f4192a;
            this.f4193b = j10;
            this.f4197f = j10;
            this.f4196e = 1L;
        } else {
            long j11 = j8 - this.f4194c;
            int i8 = (int) (j9 % 15);
            long abs = Math.abs(j11 - this.f4193b);
            boolean[] zArr = this.f4198g;
            if (abs <= 1000000) {
                this.f4196e++;
                this.f4197f += j11;
                if (zArr[i8]) {
                    zArr[i8] = false;
                    this.f4199h--;
                }
            } else if (!zArr[i8]) {
                zArr[i8] = true;
                this.f4199h++;
            }
        }
        this.f4195d++;
        this.f4194c = j8;
    }

    /* renamed from: c */
    public final void m2525c() {
        this.f4195d = 0L;
        this.f4196e = 0L;
        this.f4197f = 0L;
        this.f4199h = 0;
        Arrays.fill(this.f4198g, false);
    }
}
