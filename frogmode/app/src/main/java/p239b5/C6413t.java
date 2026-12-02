package p239b5;

import android.view.KeyEvent;
import java.util.List;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p333m0.AbstractC10108l;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: b5.t */
/* loaded from: classes3.dex */
public final class C6413t implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f25884m = 0;

    /* renamed from: n */
    public final /* synthetic */ int f25885n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f25886o;

    /* renamed from: p */
    public final /* synthetic */ Object f25887p;

    public C6413t(int i8, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z) {
        this.f25885n = i8;
        this.f25886o = interfaceC5042c;
        this.f25887p = interfaceC5122Z;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8;
        switch (this.f25884m) {
            case 0:
                KeyEvent keyEvent = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent, "event");
                if (AbstractC12295c.m19546w(keyEvent) != 2) {
                    break;
                } else {
                    Character ch = (Character) AbstractC6419w.f25915a.get(new C12293a(AbstractC10108l.m16107J(keyEvent.getKeyCode())));
                    boolean z8 = true;
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f25887p;
                    if (ch != null) {
                        AbstractC6419w.m10974g(this.f25885n, this.f25886o, interfaceC5122Z, ch.charValue());
                    } else if (C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51947t)) {
                        interfaceC5122Z.setValue(AbstractC7049p.m12344S0(1, (String) interfaceC5122Z.getValue()));
                    } else {
                        z8 = false;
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
                    boolean m19504a = C12293a.m19504a(m16107J, C12293a.f51932e);
                    int i9 = this.f25885n;
                    boolean z9 = true;
                    if (!m19504a) {
                        if (!C12293a.m19504a(m16107J, C12293a.f51933f)) {
                            break;
                        } else {
                            i8 = i9 + 1;
                        }
                    } else {
                        i8 = i9 - 1;
                    }
                    if (i8 >= 0) {
                        List list = (List) this.f25887p;
                        if (i8 < list.size()) {
                            this.f25886o.mo350c(list.get(i8));
                            break;
                        }
                    }
                    z9 = false;
                }
        }
        return Boolean.FALSE;
    }

    public C6413t(int i8, InterfaceC5042c interfaceC5042c, List list) {
        this.f25885n = i8;
        this.f25887p = list;
        this.f25886o = interfaceC5042c;
    }
}
