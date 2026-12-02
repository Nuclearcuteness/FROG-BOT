package p437y4;

import p041E6.C0900B;
import p091K4.C2036D0;
import p091K4.C2379c1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;

/* renamed from: y4.Y */
/* loaded from: classes3.dex */
public final class C12182Y extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public int f51405q;

    /* renamed from: r */
    public final /* synthetic */ C12221l1 f51406r;

    /* renamed from: s */
    public final /* synthetic */ boolean f51407s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12182Y(C12221l1 c12221l1, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f51406r = c12221l1;
        this.f51407s = z8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        return new C12182Y(this.f51406r, this.f51407s, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51405q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C2379c1 c2379c1 = this.f51406r.f51588a;
        this.f51405q = 1;
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2036D0(c2379c1, this.f51407s, null), this);
        return m13216H == enumC2975a ? enumC2975a : m13216H;
    }
}
