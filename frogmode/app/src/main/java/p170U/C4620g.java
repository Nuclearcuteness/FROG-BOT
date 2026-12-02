package p170U;

import p004A3.C0140n;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5046g;
import p195W6.C5454u;
import p407v.AbstractC11365d;

/* renamed from: U.g */
/* loaded from: classes3.dex */
public final class C4620g extends AbstractC3103i implements InterfaceC5046g {

    /* renamed from: q */
    public int f17905q;

    /* renamed from: r */
    public /* synthetic */ C4631r f17906r;

    /* renamed from: s */
    public /* synthetic */ C4590B f17907s;

    /* renamed from: t */
    public /* synthetic */ Object f17908t;

    /* renamed from: u */
    public final /* synthetic */ C4632s f17909u;

    /* renamed from: v */
    public final /* synthetic */ float f17910v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4620g(C4632s c4632s, float f8, InterfaceC2717d interfaceC2717d) {
        super(4, interfaceC2717d);
        this.f17909u = c4632s;
        this.f17910v = f8;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        C4620g c4620g = new C4620g(this.f17909u, this.f17910v, (InterfaceC2717d) obj4);
        c4620g.f17906r = (C4631r) obj;
        c4620g.f17907s = (C4590B) obj2;
        c4620g.f17908t = obj3;
        return c4620g.mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17905q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C4631r c4631r = this.f17906r;
            float m7668d = this.f17907s.m7668d(this.f17908t);
            if (!Float.isNaN(m7668d)) {
                C5454u c5454u = new C5454u();
                C4632s c4632s = this.f17909u;
                float m8386f = Float.isNaN(c4632s.f17958j.m8386f()) ? 0.0f : c4632s.f17958j.m8386f();
                c5454u.f22110m = m8386f;
                C0140n c0140n = new C0140n(c4631r, 6, c5454u);
                this.f17906r = null;
                this.f17907s = null;
                this.f17905q = 1;
                if (AbstractC11365d.m18572c(m8386f, m7668d, this.f17910v, c4632s.f17951c, c0140n, this) == enumC2975a) {
                    return enumC2975a;
                }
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
