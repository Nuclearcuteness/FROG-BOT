package p091K4;

import android.webkit.WebView;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: K4.ja */
/* loaded from: classes3.dex */
public final class C2486ja extends AbstractC3103i implements InterfaceC5044e {
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2486ja c2486ja = (C2486ja) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c2486ja.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2486ja(2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (!((Boolean) ((C9528m0) C2542na.f9167b.f8498e.f40064m).getValue()).booleanValue()) {
            C2542na c2542na = C2542na.f9166a;
            WebView m4765i = C2542na.m4765i();
            if (m4765i != null) {
                m4765i.loadUrl("about:blank");
            }
        }
        return C0900B.f3255a;
    }
}
