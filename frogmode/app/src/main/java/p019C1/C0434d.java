package p019C1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;

/* renamed from: C1.d */
/* loaded from: classes.dex */
public final class C0434d extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f1537q;

    /* renamed from: r */
    public /* synthetic */ Object f1538r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC3103i f1539s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0434d(InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1539s = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0434d) mo4m((InterfaceC2717d) obj2, (C0433c) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0434d c0434d = new C0434d(this.f1539s, interfaceC2717d);
        c0434d.f1538r = obj;
        return c0434d;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f1537q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0433c c0433c = (C0433c) this.f1538r;
            this.f1537q = 1;
            obj = this.f1539s.mo3i(c0433c, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C0433c c0433c2 = (C0433c) obj;
        AbstractC5444k.m9026f(c0433c2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        c0433c2.f1536b.f1533a.set(true);
        return c0433c2;
    }
}
