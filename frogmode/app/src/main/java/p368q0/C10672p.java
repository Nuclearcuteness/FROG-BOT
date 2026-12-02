package p368q0;

import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: q0.p */
/* loaded from: classes.dex */
public final class C10672p extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f45462n;

    /* renamed from: o */
    public final /* synthetic */ C10673q f45463o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10672p(C10673q c10673q, int i8) {
        super(1);
        this.f45462n = i8;
        this.f45463o = c10673q;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f45462n) {
            case 0:
                double doubleValue = ((Number) obj).doubleValue();
                return Double.valueOf(this.f45463o.f45475n.mo928c(AbstractC3487a.m6299C(doubleValue, r10.f45466e, r10.f45467f)));
            default:
                return Double.valueOf(AbstractC3487a.m6299C(this.f45463o.f45472k.mo928c(((Number) obj).doubleValue()), r10.f45466e, r10.f45467f));
        }
    }
}
