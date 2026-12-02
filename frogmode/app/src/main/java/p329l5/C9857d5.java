package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p395t2.AbstractC10980c;

/* renamed from: l5.d5 */
/* loaded from: classes3.dex */
public final class C9857d5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41960q;

    /* renamed from: r */
    public final /* synthetic */ boolean f41961r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f41962s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f41963t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9857d5(boolean z8, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41961r = z8;
        this.f41962s = interfaceC5122Z;
        this.f41963t = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9857d5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9857d5(this.f41961r, this.f41962s, this.f41963t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41960q;
        InterfaceC5122Z interfaceC5122Z = this.f41962s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue() && this.f41961r) {
                this.f41960q = 1;
                if (AbstractC7635F.m13231l(300L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z.setValue(Boolean.FALSE);
        AbstractC10980c.m17936r(this.f41963t, 1);
        return C0900B.f3255a;
    }
}
