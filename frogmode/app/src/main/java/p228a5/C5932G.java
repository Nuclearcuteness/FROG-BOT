package p228a5;

import android.webkit.ValueCallback;
import java.util.Set;
import p109M4.C3057n0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;

/* renamed from: a5.G */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5932G implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ int f23445a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5122Z f23446b;

    public /* synthetic */ C5932G(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f23445a = i8;
        this.f23446b = interfaceC5122Z;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        boolean z8;
        InterfaceC5122Z interfaceC5122Z = this.f23446b;
        String str = (String) obj;
        switch (this.f23445a) {
            case 0:
                z8 = str != null && AbstractC7049p.m12340O0(str, "frame", false);
                Set set = AbstractC5944M.f23518a;
                interfaceC5122Z.setValue(Boolean.valueOf(z8));
                break;
            default:
                z8 = str != null && AbstractC7049p.m12340O0(str, "frame", false);
                Set set2 = AbstractC5944M.f23518a;
                if (z8 != ((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    C3057n0.f11008a.m5415e("LoginWebView TV focus " + (z8 ? "entered" : "left") + " a frame");
                }
                interfaceC5122Z.setValue(Boolean.valueOf(z8));
                break;
        }
    }
}
