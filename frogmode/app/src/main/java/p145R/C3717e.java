package p145R;

import p008B.C0236j;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p407v.AbstractC11365d;

/* renamed from: R.e */
/* loaded from: classes3.dex */
public final class C3717e extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public int f13483q;

    /* renamed from: r */
    public final /* synthetic */ C3719g f13484r;

    /* renamed from: s */
    public final /* synthetic */ float f13485s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3717e(C3719g c3719g, float f8, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f13484r = c3719g;
        this.f13485s = f8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        return new C3717e(this.f13484r, this.f13485s, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13483q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C3719g c3719g = this.f13484r;
            float m8386f = c3719g.f13493e.m8386f();
            C0236j c0236j = new C0236j(7, c3719g);
            this.f13483q = 1;
            if (AbstractC11365d.m18574e(m8386f, this.f13485s, null, c0236j, this, 12) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
