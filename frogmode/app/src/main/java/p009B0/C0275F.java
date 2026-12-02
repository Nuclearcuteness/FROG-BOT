package p009B0;

import android.view.KeyEvent;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p125O4.C3433q;
import p141Q4.C3699w;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p320k5.C9137P7;
import p320k5.C9203X2;
import p333m0.AbstractC10108l;
import p342n0.InterfaceC10251j;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: B0.F */
/* loaded from: classes3.dex */
public final class C0275F implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f898m;

    /* renamed from: n */
    public Object f899n;

    public /* synthetic */ C0275F() {
        this.f898m = 0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8;
        switch (this.f898m) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C0272C c0272c = (C0272C) this.f899n;
                if (c0272c != null) {
                    c0272c.f893o = booleanValue;
                }
                return C0900B.f3255a;
            case 1:
                Object obj2 = ((C0914m) obj).f3271m;
                C7691l c7691l = (C7691l) this.f899n;
                if (c7691l.m13314z()) {
                    c7691l.mo13291g(Boolean.valueOf(!(obj2 instanceof C0913l)), C3433q.f12411m);
                }
                return C0900B.f3255a;
            case 2:
                KeyEvent keyEvent = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent, "event");
                if (AbstractC12295c.m19546w(keyEvent) != 2) {
                    return Boolean.FALSE;
                }
                long m16107J = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                if (C12293a.m19504a(m16107J, C12293a.f51932e)) {
                    i8 = -1;
                } else {
                    if (!C12293a.m19504a(m16107J, C12293a.f51933f)) {
                        return Boolean.FALSE;
                    }
                    i8 = 1;
                }
                int repeatCount = keyEvent.getRepeatCount();
                if (repeatCount < 12) {
                    return Boolean.FALSE;
                }
                if ((repeatCount - 12) % 3 != 0) {
                    return Boolean.TRUE;
                }
                return (Boolean) ((InterfaceC5042c) this.f899n).mo350c(Integer.valueOf(i8 * (repeatCount >= 27 ? repeatCount < 57 ? 8 : 20 : 3)));
            case 3:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3053b(((C3699w) this.f899n).f13422a);
                return C0900B.f3255a;
            default:
                C9203X2 c9203x2 = (C9203X2) obj;
                AbstractC5444k.m9028h(c9203x2, "it");
                return C9203X2.m15362a(c9203x2, null, AbstractC1147p.m2315a1(c9203x2.f38790c, (C9137P7) this.f899n), 3);
        }
    }

    public /* synthetic */ C0275F(int i8, Object obj) {
        this.f898m = i8;
        this.f899n = obj;
    }
}
