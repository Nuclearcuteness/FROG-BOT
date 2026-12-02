package p125O4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;

/* renamed from: O4.H0 */
/* loaded from: classes3.dex */
public final class C3279H0 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public /* synthetic */ boolean f11819q;

    /* renamed from: r */
    public /* synthetic */ boolean f11820r;

    public C3279H0() {
        super(3, null);
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        C3279H0 c3279h0 = new C3279H0(3, (InterfaceC2717d) obj3);
        c3279h0.f11819q = booleanValue;
        c3279h0.f11820r = booleanValue2;
        return c3279h0.mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        return Boolean.valueOf(this.f11819q || this.f11820r);
    }
}
