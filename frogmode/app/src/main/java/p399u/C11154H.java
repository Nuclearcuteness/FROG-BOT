package p399u;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p359p0.C10516Y;

/* renamed from: u.H */
/* loaded from: classes.dex */
public final class C11154H extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ boolean f47473n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f47474o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11154H(InterfaceC5040a interfaceC5040a, boolean z8) {
        super(1);
        this.f47473n = z8;
        this.f47474o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        ((C10516Y) obj).m16924f(!this.f47473n && ((Boolean) this.f47474o.mo15a()).booleanValue());
        return C0900B.f3255a;
    }
}
