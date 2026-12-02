package p091K4;

import java.util.ArrayList;
import p271f3.AbstractC7166j;

/* renamed from: K4.f7 */
/* loaded from: classes3.dex */
public final class C2427f7 implements InterfaceC2455h7 {

    /* renamed from: a */
    public final ArrayList f8790a;

    /* renamed from: b */
    public final boolean f8791b;

    public C2427f7(ArrayList arrayList, boolean z8) {
        this.f8790a = arrayList;
        this.f8791b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2427f7)) {
            return false;
        }
        C2427f7 c2427f7 = (C2427f7) obj;
        return this.f8790a.equals(c2427f7.f8790a) && this.f8791b == c2427f7.f8791b;
    }

    public final int hashCode() {
        return (this.f8790a.hashCode() * 31) + (this.f8791b ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Run(seasons=");
        sb.append(this.f8790a);
        sb.append(", partial=");
        return AbstractC7166j.m12520n(")", sb, this.f8791b);
    }
}
