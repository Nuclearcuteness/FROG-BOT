package p364p5;

import java.util.ArrayList;

/* renamed from: p5.i */
/* loaded from: classes3.dex */
public final class C10631i extends AbstractC10637o {

    /* renamed from: a */
    public final ArrayList f45349a;

    public C10631i(ArrayList arrayList) {
        this.f45349a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC10637o)) {
            return false;
        }
        return this.f45349a.equals(((C10631i) ((AbstractC10637o) obj)).f45349a);
    }

    public final int hashCode() {
        return this.f45349a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f45349a + "}";
    }
}
