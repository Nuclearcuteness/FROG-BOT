package p273f5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p287h1.C7537k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p446z4.C12409E;
import p446z4.C12414J;
import p446z4.C12443g0;

/* renamed from: f5.v1 */
/* loaded from: classes3.dex */
public final class C7307v1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f30006q;

    /* renamed from: r */
    public /* synthetic */ Object f30007r;

    /* renamed from: s */
    public final /* synthetic */ Context f30008s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f30009t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7307v1(Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f30008s = context;
        this.f30009t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7307v1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7307v1 c7307v1 = new C7307v1(this.f30008s, this.f30009t, interfaceC2717d);
        c7307v1.f30007r = obj;
        return c7307v1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m13216H;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f30006q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Context context = this.f30008s;
            try {
                AbstractC5444k.m9028h(context, "context");
                Context applicationContext = context.getApplicationContext();
                AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
                ((C7537k) C4757s.m7851g(applicationContext).m7852b("simkl-sync").f17374a).get();
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
            C12414J c12414j = C12414J.f52388a;
            this.f30006q = 1;
            C12443g0 c12443g0 = (C12443g0) C12414J.f52395h.getValue();
            String str = c12443g0 != null ? c12443g0.f52447b : null;
            C12414J.m19654d();
            if (str == null || (m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C12409E(str, null), this)) != EnumC2975a.f10724m) {
                m13216H = c0900b;
            }
            if (m13216H == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f30009t.setValue(Boolean.TRUE);
        return c0900b;
    }
}
