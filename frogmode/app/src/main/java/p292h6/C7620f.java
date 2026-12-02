package p292h6;

import java.io.Serializable;
import java.util.List;

/* renamed from: h6.f */
/* loaded from: classes3.dex */
public final class C7620f implements InterfaceC7619e, Serializable {

    /* renamed from: m */
    public final List f31422m;

    public C7620f(List list) {
        this.f31422m = list;
    }

    @Override // p292h6.InterfaceC7619e
    public final boolean apply(Object obj) {
        int i8 = 0;
        while (true) {
            List list = this.f31422m;
            if (i8 >= list.size()) {
                return true;
            }
            if (!((InterfaceC7619e) list.get(i8)).apply(obj)) {
                return false;
            }
            i8++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7620f) {
            return this.f31422m.equals(((C7620f) obj).f31422m);
        }
        return false;
    }

    public final int hashCode() {
        return this.f31422m.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z8 = true;
        for (Object obj : this.f31422m) {
            if (!z8) {
                sb.append(',');
            }
            sb.append(obj);
            z8 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
