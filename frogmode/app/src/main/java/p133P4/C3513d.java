package p133P4;

import android.view.KeyEvent;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p350o0.C10333c;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: P4.d */
/* loaded from: classes3.dex */
public final class C3513d implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f12774m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f12775n;

    public /* synthetic */ C3513d(int i8, InterfaceC5040a interfaceC5040a) {
        this.f12774m = i8;
        this.f12775n = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean z8;
        InterfaceC5040a interfaceC5040a;
        boolean z9;
        boolean z10;
        boolean z11;
        switch (this.f12774m) {
            case 0:
                KeyEvent keyEvent = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent, "event");
                boolean z12 = true;
                boolean z13 = C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51929b) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51948u);
                if (z13 && AbstractC12295c.m19546w(keyEvent) == 1) {
                    this.f12775n.mo15a();
                } else {
                    z12 = z13;
                }
                return Boolean.valueOf(z12);
            case 1:
                KeyEvent keyEvent2 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent2, "event");
                boolean z14 = true;
                boolean z15 = C12293a.m19504a(AbstractC10108l.m16107J(keyEvent2.getKeyCode()), C12293a.f51929b) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent2.getKeyCode()), C12293a.f51948u);
                if (z15 && AbstractC12295c.m19546w(keyEvent2) == 1) {
                    this.f12775n.mo15a();
                } else {
                    z14 = z15;
                }
                return Boolean.valueOf(z14);
            case 2:
                KeyEvent keyEvent3 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent3, "event");
                int keyCode = keyEvent3.getKeyCode();
                if (keyCode == 23 || keyCode == 66 || keyCode == 160) {
                    if (AbstractC12295c.m19546w(keyEvent3) == 1) {
                        this.f12775n.mo15a();
                    }
                    z8 = true;
                } else {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            case 3:
                KeyEvent keyEvent4 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent4, "event");
                return Boolean.valueOf((AbstractC12295c.m19546w(keyEvent4) == 2 && C12293a.m19504a(AbstractC10108l.m16107J(keyEvent4.getKeyCode()), C12293a.f51930c) && (interfaceC5040a = this.f12775n) != null) ? ((Boolean) interfaceC5040a.mo15a()).booleanValue() : false);
            case 4:
                KeyEvent keyEvent5 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent5, "event");
                boolean z16 = C12293a.m19504a(AbstractC10108l.m16107J(keyEvent5.getKeyCode()), C12293a.f51929b) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent5.getKeyCode()), C12293a.f51948u);
                if (z16 && AbstractC12295c.m19546w(keyEvent5) == 1) {
                    this.f12775n.mo15a();
                }
                return Boolean.valueOf(z16);
            case 5:
                KeyEvent keyEvent6 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent6, "event");
                if (!C12293a.m19504a(AbstractC10108l.m16107J(keyEvent6.getKeyCode()), C12293a.f51929b)) {
                    return Boolean.FALSE;
                }
                if (AbstractC12295c.m19546w(keyEvent6) == 1) {
                    this.f12775n.mo15a();
                }
                return Boolean.TRUE;
            case 6:
                KeyEvent keyEvent7 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent7, "event");
                if (keyEvent7.getKeyCode() != 19) {
                    return Boolean.FALSE;
                }
                if (AbstractC12295c.m19546w(keyEvent7) == 2) {
                    this.f12775n.mo15a();
                }
                return Boolean.TRUE;
            case 7:
                if (((Boolean) obj).booleanValue()) {
                    this.f12775n.mo15a();
                }
                return C0900B.f3255a;
            case 8:
                KeyEvent keyEvent8 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent8, "event");
                boolean z17 = true;
                boolean z18 = C12293a.m19504a(AbstractC10108l.m16107J(keyEvent8.getKeyCode()), C12293a.f51929b) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent8.getKeyCode()), C12293a.f51948u);
                if (z18 && AbstractC12295c.m19546w(keyEvent8) == 1) {
                    this.f12775n.mo15a();
                } else {
                    z17 = z18;
                }
                return Boolean.valueOf(z17);
            case 9:
                KeyEvent keyEvent9 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent9, "event");
                int keyCode2 = keyEvent9.getKeyCode();
                if (keyCode2 == 23 || keyCode2 == 66 || keyCode2 == 160) {
                    if (AbstractC12295c.m19546w(keyEvent9) == 1) {
                        this.f12775n.mo15a();
                    }
                    z9 = true;
                } else {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 10:
                KeyEvent keyEvent10 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent10, "event");
                int keyCode3 = keyEvent10.getKeyCode();
                if (keyCode3 == 23 || keyCode3 == 66 || keyCode3 == 160) {
                    if (AbstractC12295c.m19546w(keyEvent10) == 1) {
                        this.f12775n.mo15a();
                    }
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 11:
                KeyEvent keyEvent11 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent11, "event");
                int keyCode4 = keyEvent11.getKeyCode();
                if (keyCode4 == 23 || keyCode4 == 66 || keyCode4 == 160) {
                    if (AbstractC12295c.m19546w(keyEvent11) == 1) {
                        this.f12775n.mo15a();
                    }
                    z11 = true;
                } else {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            default:
                long j8 = ((C10333c) obj).f44133a;
                this.f12775n.mo15a();
                return C0900B.f3255a;
        }
    }
}
