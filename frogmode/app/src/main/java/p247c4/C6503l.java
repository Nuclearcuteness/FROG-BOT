package p247c4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: c4.l */
/* loaded from: classes.dex */
public final class C6503l {

    /* renamed from: a */
    public final String f26241a;

    /* renamed from: b */
    public final int f26242b;

    public C6503l(String str, int i8) {
        AbstractC5444k.m9028h(str, "workSpecId");
        this.f26241a = str;
        this.f26242b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6503l)) {
            return false;
        }
        C6503l c6503l = (C6503l) obj;
        return AbstractC5444k.m9023c(this.f26241a, c6503l.f26241a) && this.f26242b == c6503l.f26242b;
    }

    public final int hashCode() {
        return (this.f26241a.hashCode() * 31) + this.f26242b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb.append(this.f26241a);
        sb.append(", generation=");
        return AbstractC5147m.m8446q(sb, this.f26242b, ')');
    }
}
