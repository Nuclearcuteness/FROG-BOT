package p125O4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: O4.W1 */
/* loaded from: classes3.dex */
public final class C3339W1 {

    /* renamed from: a */
    public final String f12013a;

    /* renamed from: b */
    public final String f12014b;

    public C3339W1(String str, String str2) {
        AbstractC5444k.m9028h(str, "text");
        this.f12013a = str;
        this.f12014b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3339W1)) {
            return false;
        }
        C3339W1 c3339w1 = (C3339W1) obj;
        return AbstractC5444k.m9023c(this.f12013a, c3339w1.f12013a) && AbstractC5444k.m9023c(this.f12014b, c3339w1.f12014b);
    }

    public final int hashCode() {
        return this.f12014b.hashCode() + (this.f12013a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MergedSubtitle(text=");
        sb.append(this.f12013a);
        sb.append(", mimeType=");
        return AbstractC5147m.m8448s(sb, this.f12014b, ")");
    }
}
