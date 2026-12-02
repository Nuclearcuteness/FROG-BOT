package p141Q4;

import android.view.KeyEvent;
import p041E6.C0900B;
import p041E6.C0914m;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10108l;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: Q4.x */
/* loaded from: classes3.dex */
public final class C3700x implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ long f13425m;

    /* renamed from: n */
    public final /* synthetic */ C3699w f13426n;

    public C3700x(long j8, C3699w c3699w, InterfaceC7738q interfaceC7738q) {
        this.f13425m = j8;
        this.f13426n = c3699w;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object m7903z;
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        if (AbstractC12295c.m19546w(keyEvent) != 2 || !C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), this.f13425m)) {
            return Boolean.FALSE;
        }
        C3699w c3699w = this.f13426n;
        if (!c3699w.m6868a()) {
            return Boolean.FALSE;
        }
        try {
            c3699w.f13422a.m16366b();
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("TV focus hand-off has no target to move to", m1988a);
        }
        return Boolean.valueOf(c3699w.f13424c.m8389f() > 0);
    }
}
