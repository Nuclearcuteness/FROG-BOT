package p320k5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: k5.i */
/* loaded from: classes3.dex */
public final class C9307i {

    /* renamed from: a */
    public final String f39224a;

    /* renamed from: b */
    public final String f39225b;

    /* renamed from: c */
    public final String f39226c;

    /* renamed from: d */
    public final String f39227d;

    /* renamed from: e */
    public final int f39228e;

    public C9307i(String str, int i8, String str2, String str3, String str4) {
        AbstractC5444k.m9028h(str, "id");
        this.f39224a = str;
        this.f39225b = str2;
        this.f39226c = str3;
        this.f39227d = str4;
        this.f39228e = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9307i)) {
            return false;
        }
        C9307i c9307i = (C9307i) obj;
        return AbstractC5444k.m9023c(this.f39224a, c9307i.f39224a) && AbstractC5444k.m9023c(this.f39225b, c9307i.f39225b) && AbstractC5444k.m9023c(this.f39226c, c9307i.f39226c) && AbstractC5444k.m9023c(this.f39227d, c9307i.f39227d) && this.f39228e == c9307i.f39228e;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f39224a.hashCode() * 31, 31, this.f39225b), 31, this.f39226c), 31, this.f39227d) + this.f39228e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoCard(id=");
        sb.append(this.f39224a);
        sb.append(", path=");
        sb.append(this.f39225b);
        sb.append(", image=");
        sb.append(this.f39226c);
        sb.append(", title=");
        sb.append(this.f39227d);
        sb.append(", minutes=");
        return AbstractC0203L.m514o(sb, this.f39228e, ")");
    }
}
