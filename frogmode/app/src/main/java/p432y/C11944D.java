package p432y;

import p009B0.AbstractC0277H;
import p009B0.C0305v;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p350o0.C10333c;

/* renamed from: y.D */
/* loaded from: classes3.dex */
public final class C11944D extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f50463n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5044e f50464o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11944D(InterfaceC5044e interfaceC5044e, int i8) {
        super(1);
        this.f50463n = i8;
        this.f50464o = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f50463n) {
            case 0:
                C0305v c0305v = (C0305v) obj;
                this.f50464o.mo3i(c0305v, new C10333c(AbstractC0277H.m607l(c0305v, false)));
                c0305v.m695a();
                break;
            default:
                C0305v c0305v2 = (C0305v) obj;
                this.f50464o.mo3i(c0305v2, Float.valueOf(C10333c.m16533f(AbstractC0277H.m607l(c0305v2, false))));
                c0305v2.m695a();
                break;
        }
        return C0900B.f3255a;
    }
}
