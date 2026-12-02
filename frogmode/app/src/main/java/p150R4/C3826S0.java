package p150R4;

import android.webkit.WebView;
import java.util.List;
import p005A4.C0162j;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.C0907f;
import p109M4.C3057n0;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p273f5.C7229T0;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p300i5.EnumC8067c6;
import p329l5.C9667I6;
import p340m7.C10207e;
import p446z4.EnumC12436d;

/* renamed from: R4.S0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3826S0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f13892m;

    /* renamed from: n */
    public final /* synthetic */ Object f13893n;

    /* renamed from: o */
    public final /* synthetic */ Object f13894o;

    /* renamed from: p */
    public final /* synthetic */ Object f13895p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f13896q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f13897r;

    /* renamed from: s */
    public final /* synthetic */ Object f13898s;

    /* renamed from: t */
    public final /* synthetic */ Object f13899t;

    /* renamed from: u */
    public final /* synthetic */ Object f13900u;

    public /* synthetic */ C3826S0(EnumC8067c6 enumC8067c6, InterfaceC5040a interfaceC5040a, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, InterfaceC5122Z interfaceC5122Z) {
        this.f13892m = 2;
        this.f13893n = enumC8067c6;
        this.f13899t = interfaceC5040a;
        this.f13894o = c5136g0;
        this.f13895p = c5136g02;
        this.f13897r = c5136g03;
        this.f13898s = c5136g04;
        this.f13900u = c5136g05;
        this.f13896q = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        InterfaceC5122Z interfaceC5122Z = this.f13897r;
        InterfaceC5122Z interfaceC5122Z2 = this.f13896q;
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f13895p;
        Object obj2 = this.f13893n;
        Object obj3 = this.f13900u;
        Object obj4 = this.f13899t;
        Object obj5 = this.f13898s;
        Object obj6 = this.f13894o;
        switch (this.f13892m) {
            case 0:
                String str = ((C3831T1) obj2).f13916a;
                List list = AbstractC3838V0.f13944a;
                InterfaceC5122Z interfaceC5122Z3 = this.f13896q;
                if (((String) interfaceC5122Z3.getValue()) == null && !str.equals((String) obj6)) {
                    interfaceC5122Z3.setValue(str);
                    InterfaceC5122Z interfaceC5122Z4 = this.f13897r;
                    interfaceC5122Z4.setValue(null);
                    C10207e c10207e = (C10207e) obj;
                    AbstractC7635F.m13243x(c10207e, null, null, new C3834U0((C0799B) obj5, str, (InterfaceC5040a) obj4, (EnumC12436d) obj3, interfaceC5122Z4, interfaceC5122Z3, null), 3);
                }
                return c0900b;
            case 1:
                C5136g0 c5136g0 = (C5136g0) obj6;
                String str2 = (String) c5136g0.getValue();
                C5136g0 c5136g02 = (C5136g0) interfaceC5122Z2;
                c5136g02.setValue(null);
                C5136g0 c5136g03 = (C5136g0) interfaceC5122Z;
                c5136g03.setValue(EnumC4526A.f17483p);
                C5136g0 c5136g04 = (C5136g0) obj5;
                c5136g04.setValue(null);
                C5136g0 c5136g05 = (C5136g0) obj4;
                c5136g05.setValue(Boolean.TRUE);
                AbstractC7635F.m13243x((InterfaceC7631D) obj, null, null, new C7229T0((C0162j) obj2, str2, (C5136g0) obj3, c5136g0, c5136g03, c5136g02, c5136g04, c5136g05, null), 3);
                return c0900b;
            case 2:
                boolean z8 = true;
                switch (((EnumC8067c6) obj2).ordinal()) {
                    case 0:
                    case 6:
                        z8 = false;
                        return Boolean.valueOf(z8);
                    case 1:
                        ((C5136g0) obj6).setValue(Boolean.FALSE);
                        ((InterfaceC5040a) obj4).mo15a();
                        return Boolean.valueOf(z8);
                    case 2:
                        ((C5136g0) obj).setValue(Boolean.FALSE);
                        ((InterfaceC5040a) obj4).mo15a();
                        return Boolean.valueOf(z8);
                    case 3:
                        ((C5136g0) interfaceC5122Z).setValue(Boolean.FALSE);
                        ((InterfaceC5040a) obj4).mo15a();
                        return Boolean.valueOf(z8);
                    case 4:
                        ((C5136g0) obj5).setValue(Boolean.FALSE);
                        ((InterfaceC5040a) obj4).mo15a();
                        return Boolean.valueOf(z8);
                    case 5:
                        C3057n0.f11008a.m5415e("EmbedWebView TV controls closed back");
                        ((C5136g0) obj3).setValue(Boolean.FALSE);
                        WebView webView = (WebView) interfaceC5122Z2.getValue();
                        if (webView != null) {
                            webView.requestFocus();
                        }
                        return Boolean.valueOf(z8);
                    default:
                        throw new C0907f();
                }
            default:
                C10207e c10207e2 = (C10207e) obj;
                AbstractC7635F.m13243x(c10207e2, null, null, new C9667I6(this.f13896q, this.f13897r, (InterfaceC5122Z) obj2, (InterfaceC5122Z) obj6, (InterfaceC5122Z) obj5, (InterfaceC5122Z) obj4, (C5130d0) obj3, null), 3);
                return c0900b;
        }
    }

    public /* synthetic */ C3826S0(Object obj, Object obj2, InterfaceC7631D interfaceC7631D, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Object obj3, Object obj4, Object obj5, int i8) {
        this.f13892m = i8;
        this.f13893n = obj;
        this.f13894o = obj2;
        this.f13895p = interfaceC7631D;
        this.f13896q = interfaceC5122Z;
        this.f13897r = interfaceC5122Z2;
        this.f13898s = obj3;
        this.f13899t = obj4;
        this.f13900u = obj5;
    }

    public /* synthetic */ C3826S0(C10207e c10207e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C5130d0 c5130d0) {
        this.f13892m = 3;
        this.f13895p = c10207e;
        this.f13896q = interfaceC5122Z;
        this.f13897r = interfaceC5122Z2;
        this.f13893n = interfaceC5122Z3;
        this.f13894o = interfaceC5122Z4;
        this.f13898s = interfaceC5122Z5;
        this.f13899t = interfaceC5122Z6;
        this.f13900u = c5130d0;
    }
}
