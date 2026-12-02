package p026D;

import p035E.InterfaceC0711v;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p261e0.C6928a;

/* renamed from: D.j */
/* loaded from: classes3.dex */
public final class C0502j implements InterfaceC0711v {

    /* renamed from: a */
    public final InterfaceC5042c f1779a;

    /* renamed from: b */
    public final InterfaceC5044e f1780b;

    /* renamed from: c */
    public final InterfaceC5042c f1781c;

    /* renamed from: d */
    public final C6928a f1782d;

    public C0502j(InterfaceC5042c interfaceC5042c, InterfaceC5044e interfaceC5044e, InterfaceC5042c interfaceC5042c2, C6928a c6928a) {
        this.f1779a = interfaceC5042c;
        this.f1780b = interfaceC5044e;
        this.f1781c = interfaceC5042c2;
        this.f1782d = c6928a;
    }

    @Override // p035E.InterfaceC0711v
    public final InterfaceC5042c getKey() {
        return this.f1779a;
    }

    @Override // p035E.InterfaceC0711v
    public final InterfaceC5042c getType() {
        return this.f1781c;
    }
}
