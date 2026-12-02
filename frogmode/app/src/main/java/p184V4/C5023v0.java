package p184V4;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p150R4.AbstractC3823R1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p295i0.C7735n;

/* renamed from: V4.v0 */
/* loaded from: classes.dex */
public final class C5023v0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ boolean f20375m;

    /* renamed from: n */
    public final /* synthetic */ boolean f20376n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f20377o;

    public C5023v0(boolean z8, boolean z9, InterfaceC5040a interfaceC5040a) {
        this.f20375m = z8;
        this.f20376n = z9;
        this.f20377o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else if (this.f20375m) {
            AbstractC3823R1.m7053a(AbstractC6079e.m10216g(C7735n.f31624m, 24), this.f20376n, this.f20377o, c5155q, 6, 0);
        }
        return C0900B.f3255a;
    }
}
