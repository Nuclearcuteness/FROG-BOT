package p301i6;

import java.io.Serializable;
import java.util.Arrays;
import p292h6.InterfaceC7618d;

/* renamed from: i6.t */
/* loaded from: classes3.dex */
public final class C8365t extends AbstractC8350l0 implements Serializable {

    /* renamed from: m */
    public final InterfaceC7618d f36003m;

    /* renamed from: n */
    public final AbstractC8350l0 f36004n;

    public C8365t(InterfaceC7618d interfaceC7618d, AbstractC8350l0 abstractC8350l0) {
        this.f36003m = interfaceC7618d;
        this.f36004n = abstractC8350l0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        InterfaceC7618d interfaceC7618d = this.f36003m;
        return this.f36004n.compare(interfaceC7618d.apply(obj), interfaceC7618d.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8365t) {
            C8365t c8365t = (C8365t) obj;
            if (this.f36003m.equals(c8365t.f36003m) && this.f36004n.equals(c8365t.f36004n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36003m, this.f36004n});
    }

    public final String toString() {
        return this.f36004n + ".onResultOf(" + this.f36003m + ")";
    }
}
