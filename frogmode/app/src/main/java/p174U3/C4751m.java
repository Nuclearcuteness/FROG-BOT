package p174U3;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.C4521v;
import p186V6.InterfaceC5046g;
import p293h7.AbstractC7635F;

/* renamed from: U3.m */
/* loaded from: classes.dex */
public final class C4751m extends AbstractC3103i implements InterfaceC5046g {

    /* renamed from: q */
    public int f18796q;

    /* renamed from: r */
    public /* synthetic */ Throwable f18797r;

    /* renamed from: s */
    public /* synthetic */ long f18798s;

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        long longValue = ((Number) obj3).longValue();
        C4751m c4751m = new C4751m(4, (InterfaceC2717d) obj4);
        c4751m.f18797r = (Throwable) obj2;
        c4751m.f18798s = longValue;
        return c4751m.mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f18796q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Throwable th = this.f18797r;
            long j8 = this.f18798s;
            C4521v.m7575e().m7580d(AbstractC4753o.f18801a, "Cannot check for unfinished work", th);
            long min = Math.min(j8 * 30000, AbstractC4753o.f18802b);
            this.f18796q = 1;
            if (AbstractC7635F.m13231l(min, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return Boolean.TRUE;
    }
}
