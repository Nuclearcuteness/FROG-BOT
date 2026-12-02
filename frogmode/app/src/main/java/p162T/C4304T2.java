package p162T;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p415w.C11683n0;
import p415w.C11685o0;
import p415w.EnumC11677k0;
import p432y.C11979V;

/* renamed from: T.T2 */
/* loaded from: classes3.dex */
public final class C4304T2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f16314q;

    /* renamed from: r */
    public final /* synthetic */ C4312V2 f16315r;

    /* renamed from: s */
    public final /* synthetic */ C11979V f16316s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4304T2(C4312V2 c4312v2, C11979V c11979v, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f16315r = c4312v2;
        this.f16316s = c11979v;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4304T2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4304T2(this.f16315r, this.f16316s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f16314q;
        C4312V2 c4312v2 = this.f16315r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c4312v2.f16361w.setValue(Boolean.TRUE);
            this.f16314q = 1;
            EnumC11677k0 enumC11677k0 = EnumC11677k0.f49444n;
            C11979V c11979v = this.f16316s;
            C11685o0 c11685o0 = c4312v2.f16350B;
            c11685o0.getClass();
            if (AbstractC7635F.m13230k(new C11683n0(enumC11677k0, c11685o0, c11979v, c4312v2.f16349A, null), this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        c4312v2.f16361w.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
