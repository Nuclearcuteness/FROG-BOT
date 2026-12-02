package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.K6 */
/* loaded from: classes3.dex */
public final class C2140K6 {
    public static final C2126J6 Companion = new C2126J6();

    /* renamed from: a */
    public final String f7753a;

    /* renamed from: b */
    public final String f7754b;

    /* renamed from: c */
    public final Integer f7755c;

    /* renamed from: d */
    public final String f7756d;

    public /* synthetic */ C2140K6(int i8, Integer num, String str, String str2, String str3) {
        if ((i8 & 1) == 0) {
            this.f7753a = "";
        } else {
            this.f7753a = str;
        }
        if ((i8 & 2) == 0) {
            this.f7754b = "";
        } else {
            this.f7754b = str2;
        }
        if ((i8 & 4) == 0) {
            this.f7755c = null;
        } else {
            this.f7755c = num;
        }
        if ((i8 & 8) == 0) {
            this.f7756d = null;
        } else {
            this.f7756d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2140K6)) {
            return false;
        }
        C2140K6 c2140k6 = (C2140K6) obj;
        return AbstractC5444k.m9023c(this.f7753a, c2140k6.f7753a) && AbstractC5444k.m9023c(this.f7754b, c2140k6.f7754b) && AbstractC5444k.m9023c(this.f7755c, c2140k6.f7755c) && AbstractC5444k.m9023c(this.f7756d, c2140k6.f7756d);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f7753a.hashCode() * 31, 31, this.f7754b);
        Integer num = this.f7755c;
        int hashCode = (m503d + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f7756d;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchRow(_id=");
        sb.append(this.f7753a);
        sb.append(", title=");
        sb.append(this.f7754b);
        sb.append(", releaseYear=");
        sb.append(this.f7755c);
        sb.append(", category=");
        return AbstractC5147m.m8448s(sb, this.f7756d, ")");
    }
}
