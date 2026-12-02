package p264e5;

import android.view.KeyEvent;
import p026D.C0511s;
import p041E6.C0900B;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p342n0.C10257p;
import p442z0.AbstractC12295c;
import p442z0.C12294b;

/* renamed from: e5.Z */
/* loaded from: classes3.dex */
public final class C6979Z implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f28026m;

    /* renamed from: n */
    public final /* synthetic */ int f28027n;

    /* renamed from: o */
    public final /* synthetic */ C7012q f28028o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f28029p;

    /* renamed from: q */
    public final /* synthetic */ C10257p f28030q;

    public C6979Z(int i8, int i9, C7012q c7012q, C0511s c0511s, InterfaceC5040a interfaceC5040a, C10257p c10257p) {
        this.f28026m = i8;
        this.f28027n = i9;
        this.f28028o = c7012q;
        this.f28029p = interfaceC5040a;
        this.f28030q = c10257p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if ((r4 instanceof p041E6.C0913l) == false) goto L23;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        Object m7903z;
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        if (keyEvent.getKeyCode() == 19) {
            float f8 = AbstractC7027x0.f28337a;
            int i8 = this.f28026m;
            if (i8 >= 0) {
                int i9 = this.f28027n;
                if (i9 < 1) {
                    i9 = 1;
                }
                if (i8 < i9) {
                    if (AbstractC12295c.m19546w(keyEvent) == 2) {
                        if (this.f28028o != null) {
                            try {
                                this.f28030q.m16366b();
                                m7903z = C0900B.f3255a;
                            } catch (Throwable th) {
                                m7903z = AbstractC4759u.m7903z(th);
                            }
                        }
                        this.f28029p.mo15a();
                    }
                    return Boolean.TRUE;
                }
            }
        }
        return Boolean.FALSE;
    }
}
