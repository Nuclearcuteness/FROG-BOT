package p300i5;

import android.content.Context;
import android.os.Handler;
import android.view.KeyEvent;
import android.webkit.WebView;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.Set;
import p095L.RunnableC2755h;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p279g2.RunnableC7474z;
import p297i2.RunnableC7757g;

/* renamed from: i5.T0 */
/* loaded from: classes3.dex */
public final class C7978T0 extends WebView {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f33347A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f33348B;

    /* renamed from: m */
    public final /* synthetic */ C3679c f33349m;

    /* renamed from: n */
    public final /* synthetic */ Handler f33350n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f33351o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f33352p;

    /* renamed from: q */
    public final /* synthetic */ C5136g0 f33353q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f33354r;

    /* renamed from: s */
    public final /* synthetic */ C5132e0 f33355s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f33356t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f33357u;

    /* renamed from: v */
    public final /* synthetic */ C5130d0 f33358v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f33359w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f33360x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f33361y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f33362z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7978T0(Context context, C3679c c3679c, Handler handler, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC5122Z interfaceC5122Z2, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5130d0 c5130d0, C5136g0 c5136g03, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, InterfaceC5122Z interfaceC5122Z9) {
        super(context);
        this.f33349m = c3679c;
        this.f33350n = handler;
        this.f33351o = interfaceC5122Z;
        this.f33352p = c5136g0;
        this.f33353q = c5136g02;
        this.f33354r = interfaceC5122Z2;
        this.f33355s = c5132e0;
        this.f33356t = interfaceC5122Z3;
        this.f33357u = interfaceC5122Z4;
        this.f33358v = c5130d0;
        this.f33359w = c5136g03;
        this.f33360x = interfaceC5122Z5;
        this.f33361y = interfaceC5122Z6;
        this.f33362z = interfaceC5122Z7;
        this.f33347A = interfaceC5122Z8;
        this.f33348B = interfaceC5122Z9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001e, code lost:
    
        if (((java.lang.Boolean) r12.f33351o.getValue()).booleanValue() == false) goto L15;
     */
    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        final int i8 = 2;
        final int i9 = 1;
        AbstractC5444k.m9028h(keyEvent, "event");
        C3679c c3679c = this.f33349m;
        if (c3679c.m6847i()) {
            Set set = AbstractC7979T1.f33363a;
        }
        if (AbstractC7979T1.m13634n(this.f33352p) && keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() != 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                boolean m6847i = c3679c.m6847i();
                C5136g0 c5136g0 = this.f33353q;
                Handler handler = this.f33350n;
                if (m6847i && ((keyEvent.getKeyCode() == 21 || keyEvent.getKeyCode() == 22) && !((Boolean) c5136g0.getValue()).booleanValue())) {
                    handler.post(new RunnableC7757g(keyEvent.getKeyCode() == 22, this.f33354r));
                    return true;
                }
                if (c3679c.m6847i() && AbstractC6773z.m12098z(keyEvent.getKeyCode(), this.f33355s.m8391f()) != null) {
                    handler.post(new RunnableC2755h(keyEvent.getKeyCode(), this.f33356t));
                    return true;
                }
                if (c3679c.m6847i()) {
                    int keyCode = keyEvent.getKeyCode();
                    float f8 = AbstractC8197p6.f35031a;
                    if (keyCode == 21 || keyCode == 22 || keyCode == 19 || keyCode == 20 || keyCode == 23 || keyCode == 66 || keyCode == 160) {
                        handler.post(new RunnableC7474z(keyEvent.getKeyCode() == 20, c5136g0, this.f33357u, this.f33358v));
                        return true;
                    }
                }
                int keyCode2 = keyEvent.getKeyCode();
                final C5136g0 c5136g02 = this.f33359w;
                if (keyCode2 == 85) {
                    AbstractC7979T1.m13615D(this, "toggle", null, AbstractC7979T1.f33368f, 4);
                    final int i10 = r4 ? 1 : 0;
                    handler.post(new Runnable() { // from class: i5.S0
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    c5136g02.setValue(Boolean.valueOf(!AbstractC7979T1.m13640t(r0)));
                                    break;
                                case 1:
                                    AbstractC7979T1.m13641u(c5136g02, true);
                                    break;
                                default:
                                    AbstractC7979T1.m13641u(c5136g02, false);
                                    break;
                            }
                        }
                    });
                    return true;
                }
                if (keyEvent.getKeyCode() == 126) {
                    AbstractC7979T1.m13615D(this, "play", null, AbstractC7979T1.f33364b, 4);
                    handler.post(new Runnable() { // from class: i5.S0
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i9) {
                                case 0:
                                    c5136g02.setValue(Boolean.valueOf(!AbstractC7979T1.m13640t(r0)));
                                    break;
                                case 1:
                                    AbstractC7979T1.m13641u(c5136g02, true);
                                    break;
                                default:
                                    AbstractC7979T1.m13641u(c5136g02, false);
                                    break;
                            }
                        }
                    });
                    return true;
                }
                if (keyEvent.getKeyCode() == 127) {
                    AbstractC7979T1.m13615D(this, "pause", null, AbstractC7979T1.f33369g, 4);
                    handler.post(new Runnable() { // from class: i5.S0
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i8) {
                                case 0:
                                    c5136g02.setValue(Boolean.valueOf(!AbstractC7979T1.m13640t(r0)));
                                    break;
                                case 1:
                                    AbstractC7979T1.m13641u(c5136g02, true);
                                    break;
                                default:
                                    AbstractC7979T1.m13641u(c5136g02, false);
                                    break;
                            }
                        }
                    });
                    return true;
                }
                int keyCode3 = keyEvent.getKeyCode();
                InterfaceC5122Z interfaceC5122Z = this.f33360x;
                if (keyCode3 == 89) {
                    handler.post(new RunnableC7934O0(1, interfaceC5122Z));
                    return true;
                }
                if (keyEvent.getKeyCode() == 90) {
                    handler.post(new RunnableC7934O0(2, interfaceC5122Z));
                    return true;
                }
                if (keyEvent.getKeyCode() == 87 && ((Boolean) this.f33361y.getValue()).booleanValue()) {
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f33362z.getValue();
                    if (interfaceC5040a != null) {
                        interfaceC5040a.mo15a();
                        return true;
                    }
                } else if (keyEvent.getKeyCode() == 88 && ((Boolean) this.f33347A.getValue()).booleanValue()) {
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f33348B.getValue();
                    if (interfaceC5040a2 != null) {
                        interfaceC5040a2.mo15a();
                    }
                }
                return true;
            }
            return super.dispatchKeyEvent(keyEvent);
        }
        return false;
    }
}
