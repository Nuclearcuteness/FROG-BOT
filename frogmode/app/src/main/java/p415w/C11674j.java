package p415w;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: w.j */
/* loaded from: classes3.dex */
public final class C11674j extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49421q;

    /* renamed from: r */
    public /* synthetic */ Object f49422r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC11676k f49423s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11674j(AbstractC11676k abstractC11676k, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49423s = abstractC11676k;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11674j) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11674j c11674j = new C11674j(this.f49423s, interfaceC2717d);
        c11674j.f49422r = obj;
        return c11674j;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49421q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f49422r;
            this.f49421q = 1;
            if (this.f49423s.mo18869C0(c0283n, this) == enumC2975a) {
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
