package p141Q4;

import android.view.KeyEvent;
import p041E6.C0907f;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: Q4.l */
/* loaded from: classes.dex */
public final class C3688l implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ boolean f13393m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f13394n;

    /* renamed from: o */
    public final /* synthetic */ C3691o f13395o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f13396p;

    public C3688l(boolean z8, InterfaceC5040a interfaceC5040a, C3691o c3691o, InterfaceC5040a interfaceC5040a2) {
        this.f13393m = z8;
        this.f13394n = interfaceC5040a;
        this.f13395o = c3691o;
        this.f13396p = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        if (!this.f13393m) {
            return Boolean.FALSE;
        }
        boolean contains = AbstractC3689m.f13398b.contains(new C12293a(AbstractC10108l.m16107J(keyEvent.getKeyCode())));
        InterfaceC5040a interfaceC5040a = this.f13394n;
        if (contains) {
            if (AbstractC12295c.m19546w(keyEvent) == 1) {
                interfaceC5040a.mo15a();
            }
            return Boolean.TRUE;
        }
        if (!AbstractC3689m.f13397a.contains(new C12293a(AbstractC10108l.m16107J(keyEvent.getKeyCode())))) {
            return Boolean.FALSE;
        }
        long eventTime = keyEvent.getEventTime() - keyEvent.getDownTime();
        int m19546w = AbstractC12295c.m19546w(keyEvent);
        C3691o c3691o = this.f13395o;
        if (m19546w == 2) {
            if (eventTime >= c3691o.f13402a) {
                c3691o.f13403b = true;
            }
        } else {
            if (m19546w != 1) {
                return Boolean.FALSE;
            }
            boolean z8 = c3691o.f13403b || eventTime >= c3691o.f13402a;
            c3691o.f13403b = false;
            int ordinal = (z8 ? EnumC3690n.f13400n : EnumC3690n.f13399m).ordinal();
            if (ordinal == 0) {
                this.f13396p.mo15a();
            } else {
                if (ordinal != 1) {
                    throw new C0907f();
                }
                interfaceC5040a.mo15a();
            }
        }
        return Boolean.TRUE;
    }
}
