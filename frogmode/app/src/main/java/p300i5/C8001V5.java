package p300i5;

import java.util.ArrayList;
import java.util.List;
import p005A4.AbstractC0165m;
import p050F6.C1157z;
import p195W6.AbstractC5444k;

/* renamed from: i5.V5 */
/* loaded from: classes3.dex */
public final class C8001V5 {

    /* renamed from: a */
    public final boolean f33551a;

    /* renamed from: b */
    public final boolean f33552b;

    /* renamed from: c */
    public final String f33553c;

    /* renamed from: d */
    public final Long f33554d;

    /* renamed from: e */
    public final List f33555e;

    public C8001V5(boolean z8, boolean z9, String str, Long l8, List list) {
        AbstractC5444k.m9028h(list, "choices");
        this.f33551a = z8;
        this.f33552b = z9;
        this.f33553c = str;
        this.f33554d = l8;
        this.f33555e = list;
    }

    /* renamed from: a */
    public static C8001V5 m13694a(C8001V5 c8001v5, boolean z8) {
        boolean z9 = c8001v5.f33552b;
        String str = c8001v5.f33553c;
        Long l8 = c8001v5.f33554d;
        List list = c8001v5.f33555e;
        c8001v5.getClass();
        AbstractC5444k.m9028h(list, "choices");
        return new C8001V5(z8, z9, str, l8, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8001V5)) {
            return false;
        }
        C8001V5 c8001v5 = (C8001V5) obj;
        return this.f33551a == c8001v5.f33551a && this.f33552b == c8001v5.f33552b && AbstractC5444k.m9023c(this.f33553c, c8001v5.f33553c) && AbstractC5444k.m9023c(this.f33554d, c8001v5.f33554d) && AbstractC5444k.m9023c(this.f33555e, c8001v5.f33555e);
    }

    public final int hashCode() {
        int i8 = (((this.f33551a ? 1231 : 1237) * 31) + (this.f33552b ? 1231 : 1237)) * 31;
        String str = this.f33553c;
        int hashCode = (i8 + (str == null ? 0 : str.hashCode())) * 31;
        Long l8 = this.f33554d;
        return this.f33555e.hashCode() + ((hashCode + (l8 != null ? l8.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubtitleSyncState(available=");
        sb.append(this.f33551a);
        sb.append(", isLoading=");
        sb.append(this.f33552b);
        sb.append(", errorMessage=");
        sb.append(this.f33553c);
        sb.append(", capturedPositionMs=");
        sb.append(this.f33554d);
        sb.append(", choices=");
        return AbstractC0165m.m379B(sb, this.f33555e, ")");
    }

    public /* synthetic */ C8001V5(String str, Long l8, ArrayList arrayList, int i8) {
        this((i8 & 1) == 0, (i8 & 2) == 0, (i8 & 4) != 0 ? null : str, (i8 & 8) != 0 ? null : l8, (i8 & 16) != 0 ? C1157z.f3959m : arrayList);
    }
}
