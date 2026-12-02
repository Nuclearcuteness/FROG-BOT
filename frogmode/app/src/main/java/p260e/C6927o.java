package p260e;

import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: e.o */
/* loaded from: classes.dex */
public final class C6927o extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ boolean f27759n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5044e f27760o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6927o(int i8, InterfaceC5044e interfaceC5044e, boolean z8) {
        super(2);
        this.f27759n = z8;
        this.f27760o = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        AbstractC3487a.m6336i(this.f27759n, this.f27760o, (C5155q) obj, 1);
        return C0900B.f3255a;
    }
}
