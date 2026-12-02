package p329l5;

import java.util.Map;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4138c1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.C7636F0;
import p293h7.C7640H0;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;
import p320k5.C9080J4;
import p320k5.C9089K4;
import p320k5.C9107M4;
import p320k5.C9196W4;
import p320k5.C9261d3;
import p322k7.C9528m0;

/* renamed from: l5.Z5 */
/* loaded from: classes3.dex */
public final class C9818Z5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C9261d3 f41690q;

    /* renamed from: r */
    public int f41691r;

    /* renamed from: s */
    public final /* synthetic */ C9196W4 f41692s;

    /* renamed from: t */
    public final /* synthetic */ C9080J4 f41693t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f41694u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f41695v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f41696w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9818Z5(C9196W4 c9196w4, C9080J4 c9080j4, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41692s = c9196w4;
        this.f41693t = c9080j4;
        this.f41694u = c5130d0;
        this.f41695v = interfaceC5122Z;
        this.f41696w = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C9818Z5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9818Z5(this.f41692s, this.f41693t, this.f41694u, this.f41695v, this.f41696w, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, k5.d3] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9261d3 c9261d3;
        C9107M4 c9107m4;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r12 = this.f41691r;
        try {
            if (r12 != 0) {
                if (r12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C9261d3 c9261d32 = this.f41690q;
                AbstractC4759u.m7881Y(obj);
                throw new C0907f();
            }
            AbstractC4759u.m7881Y(obj);
            boolean z8 = this.f41694u.m8389f() > 0;
            Map map = (Map) this.f41695v.getValue();
            C9196W4 c9196w4 = this.f41692s;
            c9196w4.getClass();
            C9080J4 c9080j4 = this.f41693t;
            AbstractC5444k.m9028h(c9080j4, "query");
            AbstractC5444k.m9028h(map, "rejectedUrls");
            C9261d3 m15358a = c9196w4.m15358a(c9080j4);
            C9261d3 c9261d33 = (m15358a == null || z8 || C9089K4.m15223b((C9089K4) m15358a.f39035a.getValue()) == null) ? null : m15358a;
            if (c9261d33 == null && (c9107m4 = c9196w4.f38761h) != null) {
                C9261d3 c9261d34 = c9107m4.f38228b;
                C7640H0 c7640h0 = (C7640H0) c9261d34.f39037c;
                if (c7640h0 != null) {
                    c7640h0.mo13203c(null);
                }
                ((C7636F0) c9261d34.f39036b).mo13203c(null);
            }
            if (c9261d33 != null) {
                ((C7703r) c9261d33.f39038d).m13344c0(C0900B.f3255a);
                C7640H0 c7640h02 = (C7640H0) c9261d33.f39037c;
                if (c7640h02 != null) {
                    c7640h02.mo13203c(null);
                }
            }
            c9196w4.f38761h = null;
            if (z8) {
                c9196w4.f38758e.remove(c9080j4);
            }
            if (c9261d33 == null) {
                c9261d3 = C9196W4.m15357b(c9196w4, c9080j4, null, z8 || m15358a != null, map, 2);
            } else {
                c9261d3 = c9261d33;
            }
            C9528m0 c9528m0 = c9261d3.f39035a;
            C4138c1 c4138c1 = new C4138c1(4, this.f41696w);
            this.f41690q = c9261d3;
            this.f41691r = 1;
            c9528m0.mo5838b(c4138c1, this);
            return enumC2975a;
        } catch (Throwable th) {
            C7640H0 c7640h03 = (C7640H0) r12.f39037c;
            if (c7640h03 != null) {
                c7640h03.mo13203c(null);
            }
            ((C7636F0) r12.f39036b).mo13203c(null);
            throw th;
        }
    }
}
