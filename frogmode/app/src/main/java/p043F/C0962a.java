package p043F;

import java.util.concurrent.CancellationException;
import p001A0.InterfaceC0019a;
import p042E7.C0932e;
import p093K6.InterfaceC2717d;
import p129P.AbstractC3487a;
import p188W.C5128c0;
import p244c1.C6462q;
import p350o0.C10333c;
import p432y.EnumC11999d0;

/* renamed from: F.a */
/* loaded from: classes.dex */
public final class C0962a implements InterfaceC0019a {

    /* renamed from: m */
    public final C0966e f3485m;

    /* renamed from: n */
    public final EnumC11999d0 f3486n;

    public C0962a(C0966e c0966e, EnumC11999d0 enumC11999d0) {
        this.f3485m = c0966e;
        this.f3486n = enumC11999d0;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: L */
    public final long mo10L(int i8, long j8, long j9) {
        if (i8 != 2) {
            return 0L;
        }
        if ((this.f3486n == EnumC11999d0.f50657n ? C10333c.m16533f(j9) : C10333c.m16534g(j9)) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: d0 */
    public final long mo11d0(int i8, long j8) {
        if (i8 != 1) {
            return 0L;
        }
        C0966e c0966e = this.f3485m;
        if (Math.abs(((C5128c0) c0966e.f3444c.f3312d).m8386f()) <= 1.0E-6d) {
            return 0L;
        }
        C0932e c0932e = c0966e.f3444c;
        float m8386f = ((C5128c0) c0932e.f3312d).m8386f() * c0966e.m2053m();
        float f8 = ((c0966e.m2051k().f3399b + c0966e.m2051k().f3400c) * (-Math.signum(((C5128c0) c0932e.f3312d).m8386f()))) + m8386f;
        if (((C5128c0) c0932e.f3312d).m8386f() > 0.0f) {
            f8 = m8386f;
            m8386f = f8;
        }
        EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
        EnumC11999d0 enumC11999d02 = this.f3486n;
        float f9 = -c0966e.f3451j.mo963e(-AbstractC3487a.m6300D(enumC11999d02 == enumC11999d0 ? C10333c.m16533f(j8) : C10333c.m16534g(j8), m8386f, f8));
        float m16533f = enumC11999d02 == enumC11999d0 ? f9 : C10333c.m16533f(j8);
        if (enumC11999d02 != EnumC11999d0.f50656m) {
            f9 = C10333c.m16534g(j8);
        }
        return (Float.floatToRawIntBits(m16533f) << 32) | (Float.floatToRawIntBits(f9) & 4294967295L);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: h0 */
    public final Object mo12h0(long j8, InterfaceC2717d interfaceC2717d) {
        return C6462q.m11157a(0L);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: x */
    public final Object mo13x(long j8, long j9, InterfaceC2717d interfaceC2717d) {
        return C6462q.m11157a(this.f3486n == EnumC11999d0.f50656m ? C6462q.m11158b(j9, 0.0f, 0.0f, 2) : C6462q.m11158b(j9, 0.0f, 0.0f, 1));
    }
}
