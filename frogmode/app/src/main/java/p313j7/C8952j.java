package p313j7;

import p195W6.AbstractC5444k;

/* renamed from: j7.j */
/* loaded from: classes.dex */
public final class C8952j extends C8953k {

    /* renamed from: a */
    public final Throwable f37514a;

    public C8952j(Throwable th) {
        this.f37514a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8952j) {
            return AbstractC5444k.m9023c(this.f37514a, ((C8952j) obj).f37514a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f37514a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p313j7.C8953k
    public final String toString() {
        return "Closed(" + this.f37514a + ')';
    }
}
