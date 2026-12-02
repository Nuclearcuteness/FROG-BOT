package p193W4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: W4.B1 */
/* loaded from: classes3.dex */
public final class C5252B1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ int f21158q;

    /* renamed from: r */
    public final /* synthetic */ int f21159r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f21160s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5252B1(int i8, int i9, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21158q = i8;
        this.f21159r = i9;
        this.f21160s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5252B1 c5252b1 = (C5252B1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c5252b1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5252B1(this.f21158q, this.f21159r, this.f21160s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        String str = "SAVING " + this.f21158q + "/" + this.f21159r;
        int i8 = AbstractC5343e2.f21676c;
        this.f21160s.setValue(str);
        return C0900B.f3255a;
    }
}
