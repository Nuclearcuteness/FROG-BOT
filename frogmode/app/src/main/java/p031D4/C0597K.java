package p031D4;

import p041E6.C0900B;
import p085J7.AbstractC1957d;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p100L4.EnumC2929q;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p375q7.C10725c;

/* renamed from: D4.K */
/* loaded from: classes.dex */
public final class C0597K extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10725c f2125q;

    /* renamed from: r */
    public int f2126r;

    /* renamed from: s */
    public /* synthetic */ Object f2127s;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0597K) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0597K c0597k = new C0597K(2, interfaceC2717d);
        c0597k.f2127s = obj;
        return c0597k;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C10725c c10725c;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2126r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f2127s;
            C10725c c10725c2 = C0598L.f2130c;
            this.f2127s = interfaceC7631D;
            this.f2125q = c10725c2;
            this.f2126r = 1;
            if (c10725c2.m17199d(this) == enumC2975a) {
                return enumC2975a;
            }
            c10725c = c10725c2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c10725c = this.f2125q;
            AbstractC4759u.m7881Y(obj);
        }
        try {
            C0633v c0633v = C0598L.f2135h;
            if (c0633v != null) {
                C0598L c0598l = C0598L.f2128a;
                C0598L.f2135h = null;
                try {
                    c0633v.m1492g(AbstractC1957d.m4078m(System.currentTimeMillis(), ((EnumC2929q) ((C9528m0) C2880c2.f10340x0.f40064m).getValue()).m5220b()));
                } catch (Throwable th) {
                    AbstractC4759u.m7903z(th);
                }
                c0633v.m1487b();
                C3057n0.m5402f(C3057n0.f11008a, "discord", "presence.stopped", null, 12);
            }
            c10725c.m17201f(null);
            return C0900B.f3255a;
        } catch (Throwable th2) {
            c10725c.m17201f(null);
            throw th2;
        }
    }
}
