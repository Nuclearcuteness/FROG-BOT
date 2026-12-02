package p445z3;

import java.util.List;
import java.util.ListIterator;
import p013B4.C0340b;
import p050F6.AbstractC1147p;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p259d7.C6898i;
import p322k7.C9528m0;

/* renamed from: z3.S */
/* loaded from: classes.dex */
public abstract class AbstractC12377S {

    /* renamed from: a */
    public C12393o f52263a;

    /* renamed from: b */
    public boolean f52264b;

    /* renamed from: a */
    public abstract AbstractC12403y mo361a();

    /* renamed from: b */
    public final C12393o m19616b() {
        C12393o c12393o = this.f52263a;
        if (c12393o != null) {
            return c12393o;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    /* renamed from: d */
    public void mo363d(List list, C12366G c12366g) {
        C6897h c6897h = new C6897h(new C6898i(AbstractC6904o.m12210w0(AbstractC1147p.m2292D0(list), new C12402x(this, c12366g)), false, new C0340b(21)));
        while (c6897h.hasNext()) {
            m19616b().m19639f((C12391m) c6897h.next());
        }
    }

    /* renamed from: e */
    public void mo364e(C12391m c12391m, boolean z8) {
        AbstractC5444k.m9028h(c12391m, "popUpTo");
        List list = (List) ((C9528m0) m19616b().f52309e.f40064m).getValue();
        if (!list.contains(c12391m)) {
            throw new IllegalStateException(("popBackStack was called with " + c12391m + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        C12391m c12391m2 = null;
        while (mo19618f()) {
            c12391m2 = (C12391m) listIterator.previous();
            if (AbstractC5444k.m9023c(c12391m2, c12391m)) {
                break;
            }
        }
        if (c12391m2 != null) {
            m19616b().m19636c(c12391m2, z8);
        }
    }

    /* renamed from: f */
    public boolean mo19618f() {
        return true;
    }

    /* renamed from: c */
    public AbstractC12403y mo19617c(AbstractC12403y abstractC12403y) {
        return abstractC12403y;
    }
}
