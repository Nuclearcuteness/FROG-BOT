package p150R4;

import android.view.KeyEvent;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p300i5.C7822C7;
import p320k5.C9180U6;
import p329l5.C10052z1;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.C10535k;
import p359p0.C10548x;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p415w.C11633D0;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: R4.G2 */
/* loaded from: classes3.dex */
public final class C3781G2 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13679m;

    /* renamed from: n */
    public final /* synthetic */ Object f13680n;

    /* renamed from: o */
    public final /* synthetic */ Object f13681o;

    /* renamed from: p */
    public final /* synthetic */ Object f13682p;

    public /* synthetic */ C3781G2(Object obj, Object obj2, Object obj3, int i8) {
        this.f13679m = i8;
        this.f13680n = obj;
        this.f13681o = obj2;
        this.f13682p = obj3;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C10257p c10257p;
        boolean z8;
        switch (this.f13679m) {
            case 0:
                KeyEvent keyEvent = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent, "event");
                if (AbstractC12295c.m19546w(keyEvent) != 2) {
                    return Boolean.FALSE;
                }
                long m16107J = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                boolean m19504a = C12293a.m19504a(m16107J, C12293a.f51931d);
                C10207e c10207e = (C10207e) this.f13680n;
                boolean z9 = true;
                InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) this.f13682p;
                C11633D0 c11633d0 = (C11633D0) this.f13681o;
                if (m19504a) {
                    AbstractC7635F.m13243x(c10207e, null, null, new C3773E2(c11633d0, interfaceC5113U0, null), 3);
                } else if (C12293a.m19504a(m16107J, C12293a.f51930c)) {
                    AbstractC7635F.m13243x(c10207e, null, null, new C3777F2(c11633d0, interfaceC5113U0, null), 3);
                } else {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 1:
                KeyEvent keyEvent2 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent2, "event");
                if (AbstractC12295c.m19546w(keyEvent2) != 2) {
                    return Boolean.FALSE;
                }
                long m16107J2 = AbstractC10108l.m16107J(keyEvent2.getKeyCode());
                if (C12293a.m19504a(m16107J2, C12293a.f51932e)) {
                    c10257p = (C10257p) this.f13680n;
                    if (c10257p == null) {
                        return Boolean.TRUE;
                    }
                } else if (C12293a.m19504a(m16107J2, C12293a.f51933f)) {
                    c10257p = (C10257p) this.f13681o;
                    if (c10257p == null) {
                        return Boolean.TRUE;
                    }
                } else {
                    if (!C12293a.m19504a(m16107J2, C12293a.f51931d)) {
                        return Boolean.FALSE;
                    }
                    c10257p = (C10257p) this.f13682p;
                }
                try {
                    c10257p.m16366b();
                } catch (Throwable th) {
                    AbstractC4759u.m7903z(th);
                }
                return Boolean.TRUE;
            case 2:
                KeyEvent keyEvent3 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent3, "event");
                int keyCode = keyEvent3.getKeyCode();
                if (keyCode == 23 || keyCode == 66 || keyCode == 160) {
                    if (AbstractC12295c.m19546w(keyEvent3) == 1) {
                        ((InterfaceC5122Z) this.f13681o).setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                    }
                    return Boolean.TRUE;
                }
                if (keyCode != 20) {
                    return Boolean.FALSE;
                }
                if (AbstractC12295c.m19546w(keyEvent3) == 1) {
                    AbstractC7635F.m13243x((InterfaceC7631D) this.f13680n, null, null, new C7822C7((C10257p) this.f13682p, null), 3);
                }
                return Boolean.TRUE;
            case 3:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$onDrawBehind");
                boolean z10 = ((C10052z1) this.f13680n).f43148d;
                C9180U6 c9180u6 = (C9180U6) this.f13682p;
                C10535k c10535k = (C10535k) this.f13681o;
                if (z10) {
                    long j8 = c9180u6.f38620a;
                    AbstractC10303E.m16456j(interfaceC10742d, c10535k, C10548x.m17061c(0.12f, j8), new C10746h(interfaceC10742d.mo627y(9), 0.0f, 0, 1, 22), 52);
                    AbstractC10303E.m16456j(interfaceC10742d, c10535k, C10548x.m17061c(0.2f, j8), null, 60);
                    AbstractC10303E.m16456j(interfaceC10742d, c10535k, c9180u6.f38620a, new C10746h(interfaceC10742d.mo627y(2), 0.0f, 0, 0, 30), 52);
                } else {
                    AbstractC10303E.m16456j(interfaceC10742d, c10535k, c9180u6.f38629j, new C10746h(interfaceC10742d.mo627y((float) 1.5d), 0.0f, 0, 0, 30), 52);
                }
                return C0900B.f3255a;
            default:
                KeyEvent keyEvent4 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent4, "event");
                if (AbstractC12295c.m19546w(keyEvent4) == 2 && (C12293a.m19504a(AbstractC10108l.m16107J(keyEvent4.getKeyCode()), C12293a.f51932e) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent4.getKeyCode()), C12293a.f51933f))) {
                    ((InterfaceC5042c) ((InterfaceC5122Z) this.f13680n).getValue()).mo350c(Float.valueOf(AbstractC3487a.m6300D(((Number) ((InterfaceC5122Z) this.f13681o).getValue()).floatValue() + (C12293a.m19504a(AbstractC10108l.m16107J(keyEvent4.getKeyCode()), C12293a.f51933f) ? 0.05f : -0.05f), 0.0f, 1.0f)));
                    ((InterfaceC5042c) ((InterfaceC5122Z) this.f13682p).getValue()).mo350c(Boolean.FALSE);
                    z8 = true;
                } else {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
        }
    }
}
