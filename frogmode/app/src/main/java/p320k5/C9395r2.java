package p320k5;

import p041E6.C0900B;
import p091K4.C2349a;
import p091K4.C2379c1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p437y4.C12221l1;

/* renamed from: k5.r2 */
/* loaded from: classes3.dex */
public final class C9395r2 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f39647q = 0;

    /* renamed from: r */
    public int f39648r;

    /* renamed from: s */
    public final /* synthetic */ int f39649s;

    /* renamed from: t */
    public final /* synthetic */ Object f39650t;

    /* renamed from: u */
    public final /* synthetic */ Object f39651u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9395r2(C9330k2 c9330k2, int i8, String str, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f39650t = c9330k2;
        this.f39649s = i8;
        this.f39651u = str;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f39647q) {
            case 0:
                return new C9395r2((C9330k2) this.f39650t, this.f39649s, (String) this.f39651u, interfaceC2717d).mo5p(C0900B.f3255a);
            default:
                return new C9395r2((C12221l1) this.f39650t, (C2349a) this.f39651u, this.f39649s, interfaceC2717d).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f39647q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f39648r;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9085K0 c9085k0 = C9085K0.f38105a;
                C9330k2 c9330k2 = (C9330k2) this.f39650t;
                String str = c9330k2.f39305a;
                this.f39648r = 1;
                Object m15221a = c9085k0.m15221a(this.f39649s, this, str, c9330k2.f39306b, (String) this.f39651u);
                return m15221a == enumC2975a ? enumC2975a : m15221a;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f39648r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c1 = ((C12221l1) this.f39650t).f51588a;
                boolean m19401s = C12221l1.m19401s();
                this.f39648r = 1;
                Object m4511g = C2379c1.m4511g(c2379c1, "POPULARITY_DESC", null, (C2349a) this.f39651u, this.f39649s, m19401s, this, 6);
                return m4511g == enumC2975a2 ? enumC2975a2 : m4511g;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9395r2(C12221l1 c12221l1, C2349a c2349a, int i8, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f39650t = c12221l1;
        this.f39651u = c2349a;
        this.f39649s = i8;
    }
}
