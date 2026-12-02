package p300i5;

import android.webkit.WebView;
import java.util.Set;
import p041E6.C0900B;
import p109M4.C3057n0;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;

/* renamed from: i5.X0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8014X0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f33616m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f33617n;

    /* renamed from: o */
    public final /* synthetic */ C5132e0 f33618o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f33619p;

    public /* synthetic */ C8014X0(InterfaceC5122Z interfaceC5122Z, C5132e0 c5132e0, C5130d0 c5130d0, int i8) {
        this.f33616m = i8;
        this.f33617n = interfaceC5122Z;
        this.f33618o = c5132e0;
        this.f33619p = c5130d0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f33619p;
        C5132e0 c5132e0 = this.f33618o;
        InterfaceC5122Z interfaceC5122Z = this.f33617n;
        Long l8 = (Long) obj;
        switch (this.f33616m) {
            case 0:
                long longValue = l8.longValue();
                Set set = AbstractC7979T1.f33363a;
                AbstractC7979T1.m13619H((WebView) interfaceC5122Z.getValue(), l8);
                c5132e0.m8392g(longValue);
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 1:
                long longValue2 = l8.longValue();
                Set set2 = AbstractC7979T1.f33363a;
                AbstractC7979T1.m13619H((WebView) interfaceC5122Z.getValue(), l8);
                c5132e0.m8392g(longValue2);
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            default:
                long longValue3 = l8.longValue();
                C3057n0.f11008a.m5415e("EmbedWebView TV scrub seek targetMs=" + longValue3);
                Set set3 = AbstractC7979T1.f33363a;
                AbstractC7979T1.m13619H((WebView) interfaceC5122Z.getValue(), l8);
                c5132e0.m8392g(longValue3);
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
        }
        return c0900b;
    }
}
