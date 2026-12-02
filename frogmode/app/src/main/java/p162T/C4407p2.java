package p162T;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p241b7.AbstractC6437i;
import p293h7.InterfaceC7631D;
import p407v.C11326B0;
import p415w.C11633D0;

/* renamed from: T.p2 */
/* loaded from: classes3.dex */
public final class C4407p2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17002q;

    /* renamed from: r */
    public final /* synthetic */ C4412q2 f17003r;

    /* renamed from: s */
    public final /* synthetic */ int f17004s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4407p2(C4412q2 c4412q2, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17003r = c4412q2;
        this.f17004s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4407p2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4407p2(this.f17003r, this.f17004s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17002q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11633D0 c11633d0 = this.f17003r.f17014a;
            C11326B0 c11326b0 = AbstractC4448x3.f17184b;
            this.f17002q = 1;
            Object m11047w = AbstractC6437i.m11047w(c11633d0, this.f17004s - c11633d0.f49301a.m8389f(), c11326b0, this);
            if (m11047w != enumC2975a) {
                m11047w = c0900b;
            }
            if (m11047w == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return c0900b;
    }
}
