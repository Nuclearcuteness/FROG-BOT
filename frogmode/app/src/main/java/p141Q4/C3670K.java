package p141Q4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p302i7.AbstractC8384f;

/* renamed from: Q4.K */
/* loaded from: classes3.dex */
public final class C3670K extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13343q;

    /* renamed from: r */
    public final /* synthetic */ C3698v f13344r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3670K(C3698v c3698v, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13344r = c3698v;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3670K) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3670K(this.f13344r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13343q;
        if (i8 != 0 && i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        do {
            C3698v c3698v = this.f13344r;
            if (c3698v.hasFocus() || !c3698v.isAttachedToWindow()) {
                return C0900B.f3255a;
            }
            this.f13343q = 1;
        } while (AbstractC8384f.m14014c(this) != enumC2975a);
        return enumC2975a;
    }
}
