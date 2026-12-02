package p078J;

import android.webkit.WebView;
import java.util.List;
import java.util.Set;
import p000A.C0005f;
import p000A.C0006g;
import p000A.C0009j;
import p000A.C0010k;
import p000A.C0014o;
import p000A.C0015p;
import p000A.C0016q;
import p000A.InterfaceC0011l;
import p031D4.AbstractC0600N;
import p031D4.C0624m;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p093K6.InterfaceC2717d;
import p109M4.C3057n0;
import p112N.C3117N;
import p129P.AbstractC3487a;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p189W0.C5177C;
import p189W0.C5200n;
import p195W6.C5455v;
import p195W6.C5457x;
import p266e7.AbstractC7050q;
import p273f5.AbstractC7277l1;
import p273f5.C7244a1;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p300i5.AbstractC7979T1;
import p322k7.InterfaceC9519i;
import p415w.C11634E;

/* renamed from: J.r */
/* loaded from: classes3.dex */
public final class C1879r implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f6748m;

    /* renamed from: n */
    public final /* synthetic */ Object f6749n;

    /* renamed from: o */
    public final /* synthetic */ Object f6750o;

    /* renamed from: p */
    public final /* synthetic */ Object f6751p;

    /* renamed from: q */
    public final /* synthetic */ Object f6752q;

    public /* synthetic */ C1879r(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        this.f6748m = i8;
        this.f6749n = obj;
        this.f6750o = obj2;
        this.f6751p = obj3;
        this.f6752q = obj4;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        float m8386f;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f6752q;
        Object obj3 = this.f6749n;
        Object obj4 = this.f6750o;
        Object obj5 = this.f6751p;
        switch (this.f6748m) {
            case 0:
                C1860h0 c1860h0 = (C1860h0) obj3;
                if (!((Boolean) obj).booleanValue() || !c1860h0.m3919b()) {
                    AbstractC1852d0.m3903f(c1860h0);
                    break;
                } else {
                    C3117N c3117n = (C3117N) obj5;
                    AbstractC1852d0.m3906i((C5177C) obj4, c1860h0, c3117n.m5520j(), (C5200n) obj2, c3117n.f11161b);
                    break;
                }
            case 1:
                String str = (String) obj;
                AbstractC0600N.f2148a.m15740q();
                C0624m c0624m = C0624m.f2214a;
                if (C0624m.m1477i(str)) {
                    List list = AbstractC7277l1.f29576a;
                    C5136g0 c5136g0 = (C5136g0) obj4;
                    c5136g0.setValue(Boolean.TRUE);
                    C5136g0 c5136g02 = (C5136g0) obj5;
                    c5136g02.setValue(null);
                    AbstractC7635F.m13243x((InterfaceC7631D) obj3, null, null, new C7244a1(str, (C5136g0) obj2, c5136g02, c5136g0, null), 3);
                    break;
                }
                break;
            case 2:
                float floatValue = ((Number) obj).floatValue();
                WebView webView = (WebView) obj4;
                C5457x c5457x = (C5457x) obj3;
                if (floatValue < 1.0f) {
                    if (c5457x.f22113m != null || AbstractC7979T1.m13640t((C5136g0) obj5)) {
                        Float f8 = (Float) c5457x.f22113m;
                        if (f8 != null) {
                            m8386f = f8.floatValue();
                        } else {
                            Set set = AbstractC7979T1.f33363a;
                            m8386f = ((C5128c0) obj2).m8386f();
                            c5457x.f22113m = new Float(m8386f);
                        }
                        float m6300D = AbstractC3487a.m6300D(m8386f * floatValue, 0.0f, 1.0f);
                        Double valueOf = Double.valueOf(m6300D);
                        String f9 = Float.valueOf(AbstractC3487a.m6300D(m6300D, 0.0f, 1.0f)).toString();
                        AbstractC7979T1.m13614C(webView, "volume", valueOf, AbstractC7050q.m12378t0("\n        (function() {\n          function findVideo() {\n            var v = document.querySelector('video');\n            if (v) return v;\n            var frames = document.querySelectorAll('iframe');\n            for (var i = 0; i < frames.length; i++) {\n              try {\n                var d = frames[i].contentDocument;\n                if (d) {\n                  var fv = d.querySelector('video');\n                  if (fv) return fv;\n                }\n              } catch (e) { /* cross-origin */ }\n            }\n            return null;\n          }\n          try {\n            var v = findVideo();\n            if (!v) return -1;\n            v.volume = " + (f9 != null ? f9 : "Math.max(0, Math.min(1, v.volume + 0.0))") + ";\n            v.muted = v.volume <= 0;\n            return v.muted ? 0 : v.volume;\n          } catch (e) {\n            return -1;\n          }\n        })();\n    "));
                        break;
                    }
                } else {
                    Float f10 = (Float) c5457x.f22113m;
                    if (f10 != null) {
                        float m6300D2 = AbstractC3487a.m6300D(f10.floatValue(), 0.0f, 1.0f);
                        Double valueOf2 = Double.valueOf(m6300D2);
                        String f11 = Float.valueOf(AbstractC3487a.m6300D(m6300D2, 0.0f, 1.0f)).toString();
                        AbstractC7979T1.m13614C(webView, "volume", valueOf2, AbstractC7050q.m12378t0("\n        (function() {\n          function findVideo() {\n            var v = document.querySelector('video');\n            if (v) return v;\n            var frames = document.querySelectorAll('iframe');\n            for (var i = 0; i < frames.length; i++) {\n              try {\n                var d = frames[i].contentDocument;\n                if (d) {\n                  var fv = d.querySelector('video');\n                  if (fv) return fv;\n                }\n              } catch (e) { /* cross-origin */ }\n            }\n            return null;\n          }\n          try {\n            var v = findVideo();\n            if (!v) return -1;\n            v.volume = " + (f11 != null ? f11 : "Math.max(0, Math.min(1, v.volume + 0.0))") + ";\n            v.muted = v.volume <= 0;\n            return v.muted ? 0 : v.volume;\n          } catch (e) {\n            return -1;\n          }\n        })();\n    "));
                    }
                    c5457x.f22113m = null;
                    break;
                }
                break;
            case 3:
                C5136g0 c5136g03 = (C5136g0) obj4;
                if (AbstractC7979T1.m13640t(c5136g03)) {
                    C3057n0.f11008a.m5415e("EmbedWebView sleep timer pause positionMs=" + AbstractC7979T1.m13638r((InterfaceC5122Z) obj5));
                    AbstractC7979T1.m13615D((WebView) obj3, "pause", null, AbstractC7979T1.f33369g, 4);
                    Boolean bool = Boolean.FALSE;
                    c5136g03.setValue(bool);
                    ((C5136g0) obj2).setValue(bool);
                    break;
                }
                break;
            case 4:
                if (((Boolean) obj).booleanValue() && ((Boolean) ((InterfaceC5122Z) obj3).getValue()).booleanValue() && !((Boolean) ((InterfaceC5122Z) obj4).getValue()).booleanValue()) {
                    C5130d0 c5130d0 = (C5130d0) obj5;
                    C5130d0 c5130d02 = (C5130d0) obj2;
                    if (c5130d0.m8389f() > c5130d02.m8389f()) {
                        c5130d02.m8390g(c5130d0.m8389f());
                        break;
                    }
                }
                break;
            default:
                InterfaceC0011l interfaceC0011l = (InterfaceC0011l) obj;
                C5455v c5455v = (C5455v) obj5;
                C5455v c5455v2 = (C5455v) obj4;
                C5455v c5455v3 = (C5455v) obj3;
                boolean z8 = true;
                if (interfaceC0011l instanceof C0015p) {
                    c5455v3.f22111m++;
                } else if (interfaceC0011l instanceof C0016q) {
                    c5455v3.f22111m--;
                } else if (interfaceC0011l instanceof C0014o) {
                    c5455v3.f22111m--;
                } else if (interfaceC0011l instanceof C0009j) {
                    c5455v2.f22111m++;
                } else if (interfaceC0011l instanceof C0010k) {
                    c5455v2.f22111m--;
                } else if (interfaceC0011l instanceof C0005f) {
                    c5455v.f22111m++;
                } else if (interfaceC0011l instanceof C0006g) {
                    c5455v.f22111m--;
                }
                boolean z9 = false;
                boolean z10 = c5455v3.f22111m > 0;
                boolean z11 = c5455v2.f22111m > 0;
                boolean z12 = c5455v.f22111m > 0;
                C11634E c11634e = (C11634E) obj2;
                if (c11634e.f49309A != z10) {
                    c11634e.f49309A = z10;
                    z9 = true;
                }
                if (c11634e.f49310B != z11) {
                    c11634e.f49310B = z11;
                    z9 = true;
                }
                if (c11634e.f49311C != z12) {
                    c11634e.f49311C = z12;
                } else {
                    z8 = z9;
                }
                if (z8) {
                    AbstractC1382g.m3009j(c11634e);
                    break;
                }
                break;
        }
        return c0900b;
    }
}
