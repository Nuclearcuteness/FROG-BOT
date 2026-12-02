package p432y;

import androidx.compose.foundation.gestures.AbstractC6072a;
import p001A0.C0023e;
import p001A0.C0026h;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5456w;
import p244c1.C6462q;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p408v0.C11424c;
import p415w.EnumC11677k0;
import p415w.InterfaceC11693s0;

/* renamed from: y.K0 */
/* loaded from: classes.dex */
public final class C11959K0 {

    /* renamed from: a */
    public InterfaceC11945D0 f50526a;

    /* renamed from: b */
    public InterfaceC11693s0 f50527b;

    /* renamed from: c */
    public InterfaceC11990a0 f50528c;

    /* renamed from: d */
    public EnumC11999d0 f50529d;

    /* renamed from: e */
    public boolean f50530e;

    /* renamed from: f */
    public C0023e f50531f;

    /* renamed from: g */
    public int f50532g = 1;

    /* renamed from: h */
    public InterfaceC12023l0 f50533h = AbstractC6072a.f24368a;

    /* renamed from: i */
    public final C11953H0 f50534i = new C11953H0(this);

    /* renamed from: j */
    public final C11424c f50535j = new C11424c(4, this);

    public C11959K0(InterfaceC11945D0 interfaceC11945D0, InterfaceC11693s0 interfaceC11693s0, InterfaceC11990a0 interfaceC11990a0, EnumC11999d0 enumC11999d0, boolean z8, C0023e c0023e) {
        this.f50526a = interfaceC11945D0;
        this.f50527b = interfaceC11693s0;
        this.f50528c = interfaceC11990a0;
        this.f50529d = enumC11999d0;
        this.f50530e = z8;
        this.f50531f = c0023e;
    }

    /* renamed from: a */
    public static final long m19190a(C11959K0 c11959k0, InterfaceC12023l0 interfaceC12023l0, long j8, int i8) {
        C0026h c0026h = c11959k0.f50531f.f31a;
        C0026h c0026h2 = null;
        C0026h c0026h3 = (c0026h == null || !c0026h.f31637y) ? null : (C0026h) AbstractC1382g.m3007h(c0026h);
        long mo11d0 = c0026h3 != null ? c0026h3.mo11d0(i8, j8) : 0L;
        long m16536i = C10333c.m16536i(j8, mo11d0);
        long m19193d = c11959k0.m19193d(c11959k0.m19196g(interfaceC12023l0.mo19180a(c11959k0.m19195f(c11959k0.m19193d(C10333c.m16528a(0.0f, c11959k0.f50529d == EnumC11999d0.f50657n ? 1 : 2, m16536i))))));
        long m16536i2 = C10333c.m16536i(m16536i, m19193d);
        C0026h c0026h4 = c11959k0.f50531f.f31a;
        if (c0026h4 != null && c0026h4.f31637y) {
            c0026h2 = (C0026h) AbstractC1382g.m3007h(c0026h4);
        }
        C0026h c0026h5 = c0026h2;
        return C10333c.m16537j(C10333c.m16537j(mo11d0, m19193d), c0026h5 != null ? c0026h5.mo10L(i8, m19193d, m16536i2) : 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19191b(long j8, AbstractC3097c abstractC3097c) {
        C11947E0 c11947e0;
        int i8;
        C5456w c5456w;
        if (abstractC3097c instanceof C11947E0) {
            c11947e0 = (C11947E0) abstractC3097c;
            int i9 = c11947e0.f50474s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11947e0.f50474s = i9 - Integer.MIN_VALUE;
                Object obj = c11947e0.f50472q;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c11947e0.f50474s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5456w c5456w2 = new C5456w();
                    c5456w2.f22112m = j8;
                    EnumC11677k0 enumC11677k0 = EnumC11677k0.f49443m;
                    InterfaceC5044e c11951g0 = new C11951G0(this, c5456w2, j8, null);
                    c11947e0.f50471p = c5456w2;
                    c11947e0.f50474s = 1;
                    if (m19194e(enumC11677k0, c11951g0, c11947e0) == obj2) {
                        return obj2;
                    }
                    c5456w = c5456w2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5456w = c11947e0.f50471p;
                    AbstractC4759u.m7881Y(obj);
                }
                return C6462q.m11157a(c5456w.f22112m);
            }
        }
        c11947e0 = new C11947E0(this, abstractC3097c);
        Object obj3 = c11947e0.f50472q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c11947e0.f50474s;
        if (i8 != 0) {
        }
        return C6462q.m11157a(c5456w.f22112m);
    }

    /* renamed from: c */
    public final float m19192c(float f8) {
        return this.f50530e ? f8 * (-1) : f8;
    }

    /* renamed from: d */
    public final long m19193d(long j8) {
        return this.f50530e ? C10333c.m16538k(-1.0f, j8) : j8;
    }

    /* renamed from: e */
    public final Object m19194e(EnumC11677k0 enumC11677k0, InterfaceC5044e interfaceC5044e, AbstractC3097c abstractC3097c) {
        Object mo961c = this.f50526a.mo961c(enumC11677k0, new C11957J0(this, interfaceC5044e, null), abstractC3097c);
        return mo961c == EnumC2975a.f10724m ? mo961c : C0900B.f3255a;
    }

    /* renamed from: f */
    public final float m19195f(long j8) {
        return this.f50529d == EnumC11999d0.f50657n ? C10333c.m16533f(j8) : C10333c.m16534g(j8);
    }

    /* renamed from: g */
    public final long m19196g(float f8) {
        if (f8 == 0.0f) {
            return 0L;
        }
        return this.f50529d == EnumC11999d0.f50657n ? AbstractC10102f.m16042I(f8, 0.0f) : AbstractC10102f.m16042I(0.0f, f8);
    }
}
