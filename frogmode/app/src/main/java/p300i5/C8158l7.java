package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: i5.l7 */
/* loaded from: classes3.dex */
public final class C8158l7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ int f34771q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f34772r;

    /* renamed from: s */
    public final /* synthetic */ C5130d0 f34773s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f34774t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8158l7(int i8, InterfaceC5040a interfaceC5040a, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34771q = i8;
        this.f34772r = interfaceC5040a;
        this.f34773s = c5130d0;
        this.f34774t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8158l7 c8158l7 = (C8158l7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8158l7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8158l7(this.f34771q, this.f34772r, this.f34773s, this.f34774t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        float f8 = AbstractC7985T7.f33415a;
        C5130d0 c5130d0 = this.f34773s;
        int m8389f = c5130d0.m8389f();
        int i8 = this.f34771q;
        if (i8 != m8389f) {
            c5130d0.m8390g(i8);
            this.f34772r.mo15a();
            AbstractC7985T7.m13658l(this.f34774t, true);
        }
        return C0900B.f3255a;
    }
}
