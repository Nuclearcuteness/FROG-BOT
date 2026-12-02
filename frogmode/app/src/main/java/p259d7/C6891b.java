package p259d7;

import java.util.HashSet;
import java.util.Iterator;
import p050F6.AbstractC1133b;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: d7.b */
/* loaded from: classes.dex */
public final class C6891b extends AbstractC1133b {

    /* renamed from: o */
    public final Iterator f27677o;

    /* renamed from: p */
    public final InterfaceC5042c f27678p;

    /* renamed from: q */
    public final HashSet f27679q;

    public C6891b(Iterator it, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(it, "source");
        AbstractC5444k.m9028h(interfaceC5042c, "keySelector");
        this.f27677o = it;
        this.f27678p = interfaceC5042c;
        this.f27679q = new HashSet();
    }

    @Override // p050F6.AbstractC1133b
    /* renamed from: a */
    public final void mo2238a() {
        Object next;
        do {
            Iterator it = this.f27677o;
            if (!it.hasNext()) {
                this.f3937m = 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.f27679q.add(this.f27678p.mo350c(next)));
        this.f3938n = next;
        this.f3937m = 1;
    }
}
