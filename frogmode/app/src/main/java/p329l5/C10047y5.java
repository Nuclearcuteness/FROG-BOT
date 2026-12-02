package p329l5;

import p001A0.InterfaceC0019a;
import p093K6.InterfaceC2717d;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p244c1.C6462q;
import p320k5.EnumC8999A4;
import p350o0.C10333c;

/* renamed from: l5.y5 */
/* loaded from: classes3.dex */
public final class C10047y5 implements InterfaceC0019a {

    /* renamed from: m */
    public float f43119m;

    /* renamed from: n */
    public final /* synthetic */ EnumC8999A4 f43120n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f43121o;

    public C10047y5(EnumC8999A4 enumC8999A4, InterfaceC5122Z interfaceC5122Z) {
        this.f43120n = enumC8999A4;
        this.f43121o = interfaceC5122Z;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: L */
    public final /* synthetic */ long mo10L(int i8, long j8, long j9) {
        return 0L;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: d0 */
    public final long mo11d0(int i8, long j8) {
        float f8;
        if (i8 == 1) {
            EnumC8999A4 enumC8999A4 = EnumC8999A4.f37677o;
            InterfaceC5122Z interfaceC5122Z = this.f43121o;
            if (this.f43120n == enumC8999A4) {
                if (C10333c.m16534g(j8) < 0.0f) {
                    f8 = C10333c.m16534g(j8) + this.f43119m;
                } else {
                    f8 = 0.0f;
                }
                this.f43119m = f8;
                if (f8 < -28.0f) {
                    ((InterfaceC5040a) interfaceC5122Z.getValue()).mo15a();
                    this.f43119m = 0.0f;
                    return 0L;
                }
            } else {
                float abs = Math.abs(C10333c.m16533f(j8)) + this.f43119m;
                this.f43119m = abs;
                if (abs > 28.0f) {
                    ((InterfaceC5040a) interfaceC5122Z.getValue()).mo15a();
                    this.f43119m = 0.0f;
                }
            }
        }
        return 0L;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: h0 */
    public final Object mo12h0(long j8, InterfaceC2717d interfaceC2717d) {
        return new C6462q(0L);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: x */
    public final Object mo13x(long j8, long j9, InterfaceC2717d interfaceC2717d) {
        return new C6462q(0L);
    }
}
