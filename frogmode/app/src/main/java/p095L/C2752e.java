package p095L;

import android.view.View;
import p041E6.C0900B;
import p041E6.C0907f;
import p070I0.C1592c0;
import p078J.C1890w0;
import p086K.AbstractC1972e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: L.e */
/* loaded from: classes3.dex */
public final class C2752e extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9765q;

    /* renamed from: r */
    public /* synthetic */ Object f9766r;

    /* renamed from: s */
    public final /* synthetic */ C1592c0 f9767s;

    /* renamed from: t */
    public final /* synthetic */ C1890w0 f9768t;

    /* renamed from: u */
    public final /* synthetic */ C2754g f9769u;

    /* renamed from: v */
    public final /* synthetic */ C2772y f9770v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2752e(C1592c0 c1592c0, C1890w0 c1890w0, C2754g c2754g, C2772y c2772y, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9767s = c1592c0;
        this.f9768t = c1890w0;
        this.f9769u = c2754g;
        this.f9770v = c2772y;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C2752e) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2752e c2752e = new C2752e(this.f9767s, this.f9768t, this.f9769u, this.f9770v, interfaceC2717d);
        c2752e.f9766r = obj;
        return c2752e;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9765q;
        C2754g c2754g = this.f9769u;
        try {
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                throw new C0907f();
            }
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f9766r;
            C2741A c2741a = AbstractC2742B.f9728a;
            C1592c0 c1592c0 = this.f9767s;
            View view = c1592c0.f5616m;
            c2741a.getClass();
            C2770w c2770w = new C2770w(view);
            C2743C c2743c = new C2743C(c1592c0.f5616m, new C2751d(this.f9770v), c2770w);
            if (AbstractC1972e.f7121a) {
                AbstractC7635F.m13243x(interfaceC7631D, null, null, new C2750c(c2754g, c2770w, null), 3);
            }
            C1890w0 c1890w0 = this.f9768t;
            if (c1890w0 != null) {
                c1890w0.mo350c(c2743c);
            }
            c2754g.f9778c = c2743c;
            this.f9765q = 1;
            c1592c0.m3531a(c2743c, this);
            return enumC2975a;
        } catch (Throwable th) {
            c2754g.f9778c = null;
            throw th;
        }
    }
}
