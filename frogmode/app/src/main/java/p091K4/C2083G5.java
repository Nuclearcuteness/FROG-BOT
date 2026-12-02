package p091K4;

import android.webkit.WebView;
import p041E6.C0900B;
import p055G2.RunnableC1237v;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;

/* renamed from: K4.G5 */
/* loaded from: classes3.dex */
public final class C2083G5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7571q;

    /* renamed from: r */
    public final /* synthetic */ WebView f7572r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2083G5(WebView webView, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7572r = webView;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2083G5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2083G5(this.f7572r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7571q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        String str = C2153L5.f7822n;
        this.f7571q = 1;
        C7703r m13220a = AbstractC7635F.m13220a();
        C2153L5.f7812d.post(new RunnableC1237v(this.f7572r, str, m13220a, 2));
        Object m13329C = m13220a.m13329C(this);
        return m13329C == enumC2975a ? enumC2975a : m13329C;
    }
}
