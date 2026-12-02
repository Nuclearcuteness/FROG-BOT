package p184V4;

import android.media.AudioManager;
import android.view.KeyEvent;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p300i5.AbstractC8134j3;
import p333m0.AbstractC10108l;
import p342n0.C10257p;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: V4.k1 */
/* loaded from: classes3.dex */
public final class C4991k1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f20158m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f20159n;

    /* renamed from: o */
    public final /* synthetic */ Object f20160o;

    /* renamed from: p */
    public final /* synthetic */ Object f20161p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f20162q;

    public C4991k1(InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, List list, C5130d0 c5130d0) {
        this.f20159n = interfaceC5040a;
        this.f20160o = interfaceC5122Z;
        this.f20161p = list;
        this.f20162q = c5130d0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object m7903z;
        float f8;
        InterfaceC5040a interfaceC5040a = this.f20159n;
        Object obj2 = this.f20160o;
        InterfaceC5122Z interfaceC5122Z = this.f20162q;
        Object obj3 = this.f20161p;
        switch (this.f20158m) {
            case 0:
                KeyEvent keyEvent = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent, "event");
                if (AbstractC12295c.m19546w(keyEvent) != 2 || !C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51930c)) {
                    break;
                } else {
                    float f9 = AbstractC4925I1.f19757a;
                    if (!((Boolean) ((InterfaceC5122Z) obj2).getValue()).booleanValue()) {
                        try {
                            ((C10257p) ((List) obj3).get(((C5130d0) interfaceC5122Z).m8389f())).m16366b();
                            m7903z = C0900B.f3255a;
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (!(m7903z instanceof C0913l)) {
                            break;
                        }
                    }
                    break;
                }
            default:
                KeyEvent keyEvent2 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent2, "event");
                if (AbstractC12295c.m19546w(keyEvent2) != 2) {
                    break;
                } else {
                    long m16107J = AbstractC10108l.m16107J(keyEvent2.getKeyCode());
                    if (!C12293a.m19504a(m16107J, C12293a.f51932e)) {
                        if (!C12293a.m19504a(m16107J, C12293a.f51933f)) {
                            break;
                        } else {
                            f8 = 0.05f;
                        }
                    } else {
                        f8 = -0.05f;
                    }
                    C5128c0 c5128c0 = (C5128c0) obj3;
                    float m6300D = AbstractC3487a.m6300D(c5128c0.m8386f() + f8, 0.0f, 1.0f);
                    if (m6300D != c5128c0.m8386f()) {
                        ((C5132e0) interfaceC5122Z).m8392g(System.currentTimeMillis());
                        AbstractC8134j3.m13763c(c5128c0, m6300D);
                        AbstractC8134j3.m13768h((AudioManager) obj2, m6300D);
                        interfaceC5040a.mo15a();
                        r3 = true;
                    }
                    break;
                }
        }
        return Boolean.FALSE;
    }

    public C4991k1(AudioManager audioManager, InterfaceC5040a interfaceC5040a, C5128c0 c5128c0, C5132e0 c5132e0) {
        this.f20160o = audioManager;
        this.f20159n = interfaceC5040a;
        this.f20161p = c5128c0;
        this.f20162q = c5132e0;
    }
}
