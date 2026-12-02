package p411v3;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;
import p172U1.AbstractC4668T;
import p172U1.C4656H;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.InterfaceC4655G0;
import p199X1.C5626i;
import p262e2.C6939f;

/* renamed from: v3.p0 */
/* loaded from: classes3.dex */
public final class C11521p0 implements InterfaceC11482S {

    /* renamed from: a */
    public final InterfaceC4655G0 f49062a;

    /* renamed from: b */
    public final int f49063b;

    /* renamed from: c */
    public final long f49064c;

    /* renamed from: d */
    public final AtomicLong f49065d = new AtomicLong();

    public C11521p0(InterfaceC4655G0 interfaceC4655G0, int i8, long j8) {
        this.f49062a = interfaceC4655G0;
        this.f49063b = i8;
        this.f49064c = j8;
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: a */
    public final boolean mo18698a() {
        throw new UnsupportedOperationException();
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: b */
    public final int mo18699b(Bitmap bitmap, C5626i c5626i) {
        return this.f49062a.mo7702f(this.f49063b, bitmap, c5626i) ? 1 : 2;
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: c */
    public final boolean mo18700c(long j8) {
        return this.f49062a.mo7699c(this.f49063b);
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: d */
    public final int mo18701d() {
        return this.f49062a.mo7701e(this.f49063b);
    }

    @Override // p411v3.InterfaceC11488Y
    /* renamed from: e */
    public final void mo18702e(C11534z c11534z, long j8, C4711s c4711s, boolean z8) {
        String scheme;
        int i8;
        int i9;
        C4656H c4656h = c11534z.f49111a.f18121b;
        boolean equals = (c4656h == null || (scheme = c4656h.f18070a.getScheme()) == null) ? false : scheme.equals("transformer_surface_asset");
        long m18811b = c11534z.m18811b(j8);
        AtomicLong atomicLong = this.f49065d;
        if (c4711s != null) {
            if (c4711s.f18576z % 180 != 0) {
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18487t = c4711s.f18572v;
                m7810a.f18488u = c4711s.f18571u;
                m7810a.f18492y = 0;
                c4711s = new C4711s(m7810a);
            }
            C4711s c4711s2 = c4711s;
            if (equals) {
                i9 = 4;
            } else {
                String str = c4711s2.f18564n;
                str.getClass();
                if (AbstractC4668T.m7739n(str)) {
                    i8 = 2;
                } else if (str.equals("video/raw")) {
                    i8 = 3;
                } else {
                    if (!AbstractC4668T.m7741p(str)) {
                        throw new IllegalArgumentException("MIME type not supported ".concat(str));
                    }
                    i8 = 1;
                }
                i9 = i8;
            }
            this.f49062a.mo7700d(this.f49063b, i9, c4711s2, c11534z.f49116f.f48710b, atomicLong.get() + this.f49064c);
        }
        atomicLong.addAndGet(m18811b);
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: f */
    public final C6939f mo18703f() {
        throw new UnsupportedOperationException();
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: g */
    public final Surface mo18704g() {
        return this.f49062a.mo7704h(this.f49063b);
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: h */
    public final void mo18705h() {
        this.f49062a.mo7709m(this.f49063b);
    }
}
