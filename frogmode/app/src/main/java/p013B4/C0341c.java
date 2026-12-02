package p013B4;

import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: B4.c */
/* loaded from: classes.dex */
public final class C0341c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f1138q;

    /* renamed from: r */
    public final /* synthetic */ C0358t f1139r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0341c(C0358t c0358t, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1139r = c0358t;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0341c c0341c = (C0341c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c0341c.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0341c c0341c = new C0341c(this.f1139r, interfaceC2717d);
        c0341c.f1138q = obj;
        return c0341c;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        try {
            m7903z = Boolean.valueOf(this.f1139r.f1221b.deleteDatabase("anilili-cache.db"));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Legacy cache database cleanup failed", m1988a);
        }
        return C0900B.f3255a;
    }
}
