package p184V4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p408v0.C11428g;

/* renamed from: V4.e */
/* loaded from: classes.dex */
public final class C4971e {

    /* renamed from: a */
    public final C11428g f19995a;

    /* renamed from: b */
    public final String f19996b;

    /* renamed from: c */
    public final C10548x f19997c;

    public C4971e(C11428g c11428g, String str, C10548x c10548x) {
        AbstractC5444k.m9028h(str, "text");
        this.f19995a = c11428g;
        this.f19996b = str;
        this.f19997c = c10548x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4971e)) {
            return false;
        }
        C4971e c4971e = (C4971e) obj;
        return AbstractC5444k.m9023c(this.f19995a, c4971e.f19995a) && AbstractC5444k.m9023c(this.f19996b, c4971e.f19996b) && AbstractC5444k.m9023c(this.f19997c, c4971e.f19997c);
    }

    public final int hashCode() {
        C11428g c11428g = this.f19995a;
        int m503d = AbstractC0203L.m503d((c11428g == null ? 0 : c11428g.hashCode()) * 31, 31, this.f19996b);
        C10548x c10548x = this.f19997c;
        return m503d + (c10548x != null ? AbstractC7166j.m12518l(c10548x.f44723a) : 0);
    }

    public final String toString() {
        return "HeroMetaCell(icon=" + this.f19995a + ", text=" + this.f19996b + ", iconTint=" + this.f19997c + ")";
    }
}
