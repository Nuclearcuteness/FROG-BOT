package p260e;

import p041E6.C0900B;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: e.e */
/* loaded from: classes3.dex */
public final class C6917e extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ boolean f27739n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f27740o;

    /* renamed from: p */
    public final /* synthetic */ int f27741p;

    /* renamed from: q */
    public final /* synthetic */ int f27742q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6917e(boolean z8, InterfaceC5040a interfaceC5040a, int i8, int i9) {
        super(2);
        this.f27739n = z8;
        this.f27740o = interfaceC5040a;
        this.f27741p = i8;
        this.f27742q = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i8 = this.f27741p | 1;
        InterfaceC5040a interfaceC5040a = this.f27740o;
        int i9 = this.f27742q;
        AbstractC3489c.m6447a(this.f27739n, interfaceC5040a, (C5155q) obj, i8, i9);
        return C0900B.f3255a;
    }
}
