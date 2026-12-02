package p445z3;

import android.os.Bundle;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: z3.x */
/* loaded from: classes3.dex */
public final class C12402x extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f52352n = 0;

    /* renamed from: o */
    public final /* synthetic */ Object f52353o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12402x(Bundle bundle) {
        super(1);
        this.f52353o = bundle;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f52352n) {
            case 0:
                AbstractC5444k.m9028h((String) obj, "key");
                return Boolean.valueOf(!((Bundle) this.f52353o).containsKey(r5));
            default:
                C12391m c12391m = (C12391m) obj;
                AbstractC5444k.m9028h(c12391m, "backStackEntry");
                AbstractC12403y abstractC12403y = c12391m.f52290n;
                if (!(abstractC12403y != null)) {
                    abstractC12403y = null;
                }
                if (abstractC12403y != null) {
                    c12391m.m19630c();
                    AbstractC12377S abstractC12377S = (AbstractC12377S) this.f52353o;
                    AbstractC12403y mo19617c = abstractC12377S.mo19617c(abstractC12403y);
                    if (mo19617c != null) {
                        if (mo19617c.equals(abstractC12403y)) {
                            return c12391m;
                        }
                        C12393o m19616b = abstractC12377S.m19616b();
                        Bundle m19648a = mo19617c.m19648a(c12391m.m19630c());
                        C12363D c12363d = m19616b.f52312h;
                        return C12387i.m19627a(c12363d.f52198a, mo19617c, m19648a, c12363d.m19589j(), c12363d.f52213p);
                    }
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12402x(AbstractC12377S abstractC12377S, C12366G c12366g) {
        super(1);
        this.f52353o = abstractC12377S;
    }
}
