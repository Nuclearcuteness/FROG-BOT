package p300i5;

import android.view.KeyEvent;
import android.webkit.WebView;
import androidx.compose.p231ui.focus.C6094b;
import com.google.android.gms.internal.cast.AbstractC6773z;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p342n0.InterfaceC10248g;
import p395t2.AbstractC10980c;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: i5.Q1 */
/* loaded from: classes3.dex */
public final class C7953Q1 implements InterfaceC5042c {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f33215A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f33216B;

    /* renamed from: m */
    public final /* synthetic */ EnumC8067c6 f33217m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f33218n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f33219o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f33220p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC10248g f33221q;

    /* renamed from: r */
    public final /* synthetic */ C5136g0 f33222r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f33223s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f33224t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f33225u;

    /* renamed from: v */
    public final /* synthetic */ C5132e0 f33226v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f33227w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f33228x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f33229y;

    /* renamed from: z */
    public final /* synthetic */ C5130d0 f33230z;

    public C7953Q1(EnumC8067c6 enumC8067c6, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a2, InterfaceC10248g interfaceC10248g, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g05, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4) {
        this.f33217m = enumC8067c6;
        this.f33218n = interfaceC5040a;
        this.f33219o = interfaceC5042c;
        this.f33220p = interfaceC5040a2;
        this.f33221q = interfaceC10248g;
        this.f33222r = c5136g0;
        this.f33223s = c5136g02;
        this.f33224t = c5136g03;
        this.f33225u = c5136g04;
        this.f33226v = c5132e0;
        this.f33227w = interfaceC5122Z;
        this.f33228x = c5136g05;
        this.f33229y = interfaceC5122Z2;
        this.f33230z = c5130d0;
        this.f33215A = interfaceC5122Z3;
        this.f33216B = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        WebView webView;
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        if (C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51929b)) {
            int m19546w = AbstractC12295c.m19546w(keyEvent);
            if (m19546w == 2) {
                if (this.f33217m != EnumC8067c6.f33992s) {
                    r2 = true;
                }
            } else if (m19546w == 1) {
                r2 = ((Boolean) this.f33218n.mo15a()).booleanValue();
            }
            return Boolean.valueOf(r2);
        }
        if (AbstractC12295c.m19546w(keyEvent) != 2) {
            return Boolean.FALSE;
        }
        C5136g0 c5136g0 = this.f33222r;
        boolean booleanValue = ((Boolean) c5136g0.getValue()).booleanValue();
        C5136g0 c5136g02 = this.f33225u;
        C5136g0 c5136g03 = this.f33224t;
        C5136g0 c5136g04 = this.f33223s;
        if (!booleanValue && !((Boolean) c5136g04.getValue()).booleanValue() && !((Boolean) c5136g03.getValue()).booleanValue() && !((Boolean) c5136g02.getValue()).booleanValue() && AbstractC6773z.m12098z(keyEvent.getKeyCode(), this.f33226v.m8391f()) != null) {
            if (keyEvent.getRepeatCount() == 0) {
                this.f33219o.mo350c(Integer.valueOf(keyEvent.getKeyCode()));
            }
            return Boolean.TRUE;
        }
        if (!AbstractC8197p6.m13785h(AbstractC10108l.m16107J(keyEvent.getKeyCode()))) {
            return Boolean.FALSE;
        }
        if (((Boolean) c5136g0.getValue()).booleanValue() || ((Boolean) c5136g04.getValue()).booleanValue() || ((Boolean) c5136g03.getValue()).booleanValue() || ((Boolean) c5136g02.getValue()).booleanValue()) {
            return Boolean.FALSE;
        }
        InterfaceC5122Z interfaceC5122Z = this.f33227w;
        boolean m13639s = AbstractC7979T1.m13639s(interfaceC5122Z);
        C5136g0 c5136g05 = this.f33228x;
        C5130d0 c5130d0 = this.f33230z;
        if (m13639s && !((Boolean) c5136g05.getValue()).booleanValue()) {
            long m16107J = AbstractC10108l.m16107J(keyEvent.getKeyCode());
            if (C12293a.m19504a(m16107J, C12293a.f51932e) || C12293a.m19504a(m16107J, C12293a.f51933f)) {
                ((InterfaceC5042c) this.f33229y.getValue()).mo350c(Boolean.valueOf(C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51933f)));
                return Boolean.TRUE;
            }
            if (C12293a.m19504a(m16107J, C12293a.f51930c) || C12293a.m19504a(m16107J, C12293a.f51931d)) {
                Boolean bool = Boolean.TRUE;
                c5136g05.setValue(bool);
                c5130d0.m8390g(c5130d0.m8389f() + 1);
                return bool;
            }
        }
        if (AbstractC8197p6.m13790m(((Boolean) c5136g05.getValue()).booleanValue(), ((Boolean) this.f33215A.getValue()).booleanValue(), ((Boolean) interfaceC5122Z.getValue()).booleanValue())) {
            AbstractC10980c.m17938t("EmbedWebView TV controls reclaimed key=", C12293a.m19505b(AbstractC10108l.m16107J(keyEvent.getKeyCode())), C3057n0.f11008a);
            this.f33220p.mo15a();
            return Boolean.TRUE;
        }
        c5130d0.m8390g(c5130d0.m8389f() + 1);
        if (!((Boolean) c5136g05.getValue()).booleanValue() || !C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51930c)) {
            return Boolean.FALSE;
        }
        boolean m10262d = ((C6094b) this.f33221q).m10262d(5);
        r2 = keyEvent.getRepeatCount() > 0;
        if (!m10262d && !r2) {
            C3057n0.f11008a.m5415e("EmbedWebView TV controls closed up");
            c5136g05.setValue(Boolean.FALSE);
            if (!((Boolean) interfaceC5122Z.getValue()).booleanValue() && (webView = (WebView) this.f33216B.getValue()) != null) {
                webView.requestFocus();
            }
        }
        return Boolean.TRUE;
    }
}
