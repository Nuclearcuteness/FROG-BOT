package p091K4;

import android.webkit.WebView;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: K4.ca */
/* loaded from: classes3.dex */
public final class C2388ca extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8658q;

    /* renamed from: r */
    public final /* synthetic */ WebView f8659r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2388ca(WebView webView, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8659r = webView;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2388ca) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2388ca(this.f8659r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f8658q;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C2542na c2542na = C2542na.f9166a;
        C2294V9 c2294v9 = new C2294V9(i8);
        this.f8658q = 1;
        Object m4762a = C2542na.m4762a(this.f8659r, c2294v9, this);
        return m4762a == enumC2975a ? enumC2975a : m4762a;
    }
}
