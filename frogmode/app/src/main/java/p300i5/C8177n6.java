package p300i5;

import android.view.KeyEvent;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: i5.n6 */
/* loaded from: classes3.dex */
public final class C8177n6 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ long f34878m;

    /* renamed from: n */
    public final /* synthetic */ long f34879n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f34880o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f34881p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f34882q;

    public C8177n6(long j8, long j9, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, InterfaceC5042c interfaceC5042c) {
        this.f34878m = j8;
        this.f34879n = j9;
        this.f34880o = c5130d0;
        this.f34881p = interfaceC5122Z;
        this.f34882q = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        if (AbstractC12295c.m19546w(keyEvent) != 2) {
            return Boolean.FALSE;
        }
        boolean m19504a = C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51932e);
        InterfaceC5122Z interfaceC5122Z = this.f34881p;
        boolean z8 = true;
        C5130d0 c5130d0 = this.f34880o;
        if (m19504a || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51933f)) {
            boolean m19504a2 = C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51933f);
            AbstractC8197p6.m13781d(c5130d0, c5130d0.m8389f() + 1);
            long m13791n = AbstractC8197p6.m13791n(c5130d0.m8389f(), this.f34878m);
            Long l8 = (Long) interfaceC5122Z.getValue();
            long longValue = l8 != null ? l8.longValue() : this.f34879n;
            if (!m19504a2) {
                m13791n = -m13791n;
            }
            interfaceC5122Z.setValue(Long.valueOf(AbstractC3487a.m6303G(longValue + m13791n, 0L, this.f34878m)));
        } else if (C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51934g) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51946s) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51927I)) {
            Long l9 = (Long) interfaceC5122Z.getValue();
            if (l9 != null) {
                long longValue2 = l9.longValue();
                InterfaceC5042c interfaceC5042c = this.f34882q;
                if (interfaceC5042c != null) {
                    interfaceC5042c.mo350c(Long.valueOf(longValue2));
                }
            }
            interfaceC5122Z.setValue(null);
            AbstractC8197p6.m13781d(c5130d0, 0);
        } else {
            z8 = false;
        }
        return Boolean.valueOf(z8);
    }
}
