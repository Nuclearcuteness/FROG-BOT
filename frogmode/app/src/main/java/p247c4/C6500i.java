package p247c4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: c4.i */
/* loaded from: classes.dex */
public final class C6500i {

    /* renamed from: a */
    public final String f26233a;

    /* renamed from: b */
    public final int f26234b;

    /* renamed from: c */
    public final int f26235c;

    public C6500i(int i8, int i9, String str) {
        AbstractC5444k.m9028h(str, "workSpecId");
        this.f26233a = str;
        this.f26234b = i8;
        this.f26235c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6500i)) {
            return false;
        }
        C6500i c6500i = (C6500i) obj;
        return AbstractC5444k.m9023c(this.f26233a, c6500i.f26233a) && this.f26234b == c6500i.f26234b && this.f26235c == c6500i.f26235c;
    }

    public final int hashCode() {
        return (((this.f26233a.hashCode() * 31) + this.f26234b) * 31) + this.f26235c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemIdInfo(workSpecId=");
        sb.append(this.f26233a);
        sb.append(", generation=");
        sb.append(this.f26234b);
        sb.append(", systemId=");
        return AbstractC5147m.m8446q(sb, this.f26235c, ')');
    }
}
