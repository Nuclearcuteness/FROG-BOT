package p437y4;

import java.util.Set;
import p041E6.C0900B;
import p091K4.C2190O0;
import p091K4.C2379c1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;

/* renamed from: y4.Q */
/* loaded from: classes.dex */
public final class C12163Q extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public int f51308q;

    /* renamed from: r */
    public final /* synthetic */ C12221l1 f51309r;

    /* renamed from: s */
    public final /* synthetic */ int f51310s;

    /* renamed from: t */
    public final /* synthetic */ boolean f51311t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12163Q(C12221l1 c12221l1, int i8, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f51309r = c12221l1;
        this.f51310s = i8;
        this.f51311t = z8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        return new C12163Q(this.f51309r, this.f51310s, this.f51311t, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51308q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C2379c1 c2379c1 = this.f51309r.f51588a;
        this.f51308q = 1;
        Set set = C2379c1.f8572o;
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2190O0(c2379c1, this.f51310s, this.f51311t, null), this);
        return m13216H == enumC2975a ? enumC2975a : m13216H;
    }
}
