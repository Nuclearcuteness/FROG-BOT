package p184V4;

import android.view.KeyEvent;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p342n0.InterfaceC10248g;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: V4.W */
/* loaded from: classes.dex */
public final class C4951W implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ C3679c f19895m;

    /* renamed from: n */
    public final /* synthetic */ boolean f19896n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f19897o;

    /* renamed from: p */
    public final /* synthetic */ boolean f19898p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f19899q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f19900r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC10248g f19901s;

    public C4951W(C3679c c3679c, boolean z8, InterfaceC5040a interfaceC5040a, boolean z9, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, InterfaceC10248g interfaceC10248g) {
        this.f19895m = c3679c;
        this.f19896n = z8;
        this.f19897o = interfaceC5040a;
        this.f19898p = z9;
        this.f19899q = interfaceC5040a2;
        this.f19900r = interfaceC5040a3;
        this.f19901s = interfaceC10248g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        if (((java.lang.Boolean) r8.mo15a()).booleanValue() == true) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
    
        if (((androidx.compose.p231ui.focus.C6094b) r7.f19901s).m10262d(6) != false) goto L13;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        if (!this.f19895m.m6847i() || AbstractC12295c.m19546w(keyEvent) != 2) {
            return Boolean.FALSE;
        }
        long m16107J = AbstractC10108l.m16107J(keyEvent.getKeyCode());
        boolean z8 = false;
        if (C12293a.m19504a(m16107J, C12293a.f51932e)) {
            if (keyEvent.getRepeatCount() <= 0) {
                if (this.f19896n) {
                    this.f19897o.mo15a();
                }
            }
            z8 = true;
        } else if (C12293a.m19504a(m16107J, C12293a.f51933f)) {
            if (keyEvent.getRepeatCount() <= 0) {
                if (this.f19898p) {
                    this.f19899q.mo15a();
                }
            }
            z8 = true;
        } else if (C12293a.m19504a(m16107J, C12293a.f51931d)) {
            InterfaceC5040a interfaceC5040a = this.f19900r;
            if (interfaceC5040a != null) {
            }
        }
        return Boolean.valueOf(z8);
    }
}
