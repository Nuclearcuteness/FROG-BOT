package p091K4;

import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.s0 */
/* loaded from: classes3.dex */
public final class C2602s0 {

    /* renamed from: a */
    public final int f9350a;

    /* renamed from: b */
    public final String f9351b;

    /* renamed from: c */
    public final boolean f9352c;

    /* renamed from: d */
    public final List f9353d;

    public C2602s0(int i8, String str, boolean z8, List list) {
        this.f9350a = i8;
        this.f9351b = str;
        this.f9352c = z8;
        this.f9353d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2602s0)) {
            return false;
        }
        C2602s0 c2602s0 = (C2602s0) obj;
        return this.f9350a == c2602s0.f9350a && AbstractC5444k.m9023c(this.f9351b, c2602s0.f9351b) && this.f9352c == c2602s0.f9352c && AbstractC5444k.m9023c(this.f9353d, c2602s0.f9353d);
    }

    public final int hashCode() {
        return this.f9353d.hashCode() + ((AbstractC0203L.m503d(this.f9350a * 31, 31, this.f9351b) + (this.f9352c ? 1231 : 1237)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomListEntry(id=");
        sb.append(this.f9350a);
        sb.append(", status=");
        sb.append(this.f9351b);
        sb.append(", hidden=");
        sb.append(this.f9352c);
        sb.append(", lists=");
        return AbstractC0165m.m379B(sb, this.f9353d, ")");
    }
}
