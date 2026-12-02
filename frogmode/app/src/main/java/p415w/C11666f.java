package p415w;

import p000A.C0013n;
import p000A.C0015p;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: w.f */
/* loaded from: classes.dex */
public final class C11666f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49398q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC11676k f49399r;

    /* renamed from: s */
    public final /* synthetic */ C0015p f49400s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11666f(AbstractC11676k abstractC11676k, C0015p c0015p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49399r = abstractC11676k;
        this.f49400s = c0015p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11666f) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11666f(this.f49399r, this.f49400s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49398q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0013n c0013n = this.f49399r.f49426B;
            if (c0013n != null) {
                this.f49398q = 1;
                if (c0013n.m7b(this.f49400s, this) == enumC2975a) {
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
