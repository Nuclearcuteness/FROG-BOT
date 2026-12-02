package p300i5;

import java.util.Arrays;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2801D;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3369d0;
import p172U1.C4716u0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.S4 */
/* loaded from: classes3.dex */
public final class C7973S4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ String f33324q;

    /* renamed from: r */
    public final /* synthetic */ C5136g0 f33325r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f33326s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f33327t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f33328u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7973S4(String str, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33324q = str;
        this.f33325r = c5136g0;
        this.f33326s = interfaceC5122Z;
        this.f33327t = interfaceC5122Z2;
        this.f33328u = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7973S4 c7973s4 = (C7973S4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7973s4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7973S4(this.f33324q, this.f33325r, this.f33326s, this.f33327t, this.f33328u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2801D enumC2801D;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        C11122w c11122w = (C11122w) this.f33325r.getValue();
        C0900B c0900b = C0900B.f3255a;
        if (c11122w == null) {
            return c0900b;
        }
        boolean z8 = ((String) this.f33326s.getValue()) != null;
        if (z8) {
            enumC2801D = EnumC2801D.f9893p;
        } else {
            boolean m6021d = AbstractC3369d0.m6021d(this.f33324q);
            InterfaceC5122Z interfaceC5122Z = this.f33327t;
            enumC2801D = (m6021d && ((EnumC2801D) interfaceC5122Z.getValue()) == EnumC2801D.f9893p) ? EnumC2801D.f9894q : (EnumC2801D) interfaceC5122Z.getValue();
        }
        EnumC2801D enumC2801D2 = (EnumC2801D) this.f33328u.getValue();
        if (z8) {
            enumC2801D2 = null;
        }
        if (enumC2801D2 == null) {
            enumC2801D2 = EnumC2801D.f9893p;
        }
        C4716u0 mo1404a = c11122w.mo5747y0().mo1404a();
        String[] m13830f0 = AbstractC8276x5.m13830f0(enumC2801D.f9897m, enumC2801D2.f9897m);
        c11122w.mo5729p0(mo1404a.mo1401n((String[]) Arrays.copyOf(m13830f0, m13830f0.length)).mo1391b());
        C3057n0 c3057n0 = C3057n0.f11008a;
        String str = enumC2801D.f9897m;
        if (AbstractC7049p.m12354c1(str)) {
            str = "auto";
        }
        c3057n0.m5415e("PlayerSurface preferred subtitle language=" + ((Object) str));
        return c0900b;
    }
}
