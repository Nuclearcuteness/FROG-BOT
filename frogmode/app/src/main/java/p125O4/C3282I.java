package p125O4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: O4.I */
/* loaded from: classes3.dex */
public final class C3282I implements InterfaceC3294L {

    /* renamed from: a */
    public final String f11824a;

    /* renamed from: b */
    public final String f11825b;

    public C3282I(String str) {
        this.f11824a = str;
        this.f11825b = "tree:".concat(str);
    }

    @Override // p125O4.InterfaceC3294L
    /* renamed from: a */
    public final String mo5850a() {
        return this.f11825b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3282I) && AbstractC5444k.m9023c(this.f11824a, ((C3282I) obj).f11824a);
    }

    public final int hashCode() {
        return this.f11824a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("DocumentTree(treeUri="), this.f11824a, ")");
    }
}
