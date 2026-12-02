package p359p0;

import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p349o.AbstractC10303E;
import p350o0.C10334d;
import p350o0.C10335e;

/* renamed from: p0.Q */
/* loaded from: classes.dex */
public final class C10509Q extends AbstractC10510S {

    /* renamed from: a */
    public final C10335e f44624a;

    /* renamed from: b */
    public final C10535k f44625b;

    public C10509Q(C10335e c10335e) {
        C10535k c10535k;
        this.f44624a = c10335e;
        if (AbstractC8970b.m15008I(c10335e)) {
            c10535k = null;
        } else {
            c10535k = AbstractC10513V.m16899i();
            AbstractC10303E.m16450d(c10535k, c10335e);
        }
        this.f44625b = c10535k;
    }

    @Override // p359p0.AbstractC10510S
    /* renamed from: a */
    public final C10334d mo16879a() {
        C10335e c10335e = this.f44624a;
        return new C10334d(c10335e.f44139a, c10335e.f44140b, c10335e.f44141c, c10335e.f44142d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10509Q) {
            return AbstractC5444k.m9023c(this.f44624a, ((C10509Q) obj).f44624a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f44624a.hashCode();
    }
}
