package p300i5;

import android.view.KeyEvent;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;
import p442z0.AbstractC12295c;
import p442z0.C12294b;

/* renamed from: i5.G7 */
/* loaded from: classes3.dex */
public final class C7862G7 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC5040a f32361m;

    /* renamed from: n */
    public final /* synthetic */ boolean f32362n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7631D f32363o;

    /* renamed from: p */
    public final /* synthetic */ C10257p f32364p;

    /* renamed from: q */
    public final /* synthetic */ C10257p f32365q;

    public C7862G7(InterfaceC5040a interfaceC5040a, boolean z8, InterfaceC7631D interfaceC7631D, C10257p c10257p, C10257p c10257p2) {
        this.f32361m = interfaceC5040a;
        this.f32362n = z8;
        this.f32363o = interfaceC7631D;
        this.f32364p = c10257p;
        this.f32365q = c10257p2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C10257p c10257p;
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        int keyCode = keyEvent.getKeyCode();
        boolean z8 = true;
        if (keyCode == 23 || keyCode == 66 || keyCode == 160) {
            if (AbstractC12295c.m19546w(keyEvent) == 1) {
                this.f32361m.mo15a();
            }
            return Boolean.TRUE;
        }
        InterfaceC7631D interfaceC7631D = this.f32363o;
        if (keyCode == 19 && this.f32362n) {
            if (AbstractC12295c.m19546w(keyEvent) == 1) {
                AbstractC7635F.m13243x(interfaceC7631D, null, null, new C7842E7(this.f32365q, null), 3);
            }
        } else if (keyCode != 20 || (c10257p = this.f32364p) == null) {
            z8 = false;
        } else if (AbstractC12295c.m19546w(keyEvent) == 1) {
            AbstractC7635F.m13243x(interfaceC7631D, null, null, new C7852F7(c10257p, null), 3);
        }
        return Boolean.valueOf(z8);
    }
}
