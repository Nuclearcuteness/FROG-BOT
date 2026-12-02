package p091K4;

import java.util.Set;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.Hc */
/* loaded from: classes3.dex */
public final class C2104Hc {

    /* renamed from: a */
    public final int f7624a;

    /* renamed from: b */
    public final String f7625b;

    /* renamed from: c */
    public final Set f7626c;

    public C2104Hc(int i8, String str, Set set) {
        this.f7624a = i8;
        this.f7625b = str;
        this.f7626c = set;
    }

    /* renamed from: a */
    public final int m4251a() {
        return this.f7624a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2104Hc)) {
            return false;
        }
        C2104Hc c2104Hc = (C2104Hc) obj;
        return this.f7624a == c2104Hc.f7624a && AbstractC5444k.m9023c(this.f7625b, c2104Hc.f7625b) && AbstractC5444k.m9023c(this.f7626c, c2104Hc.f7626c);
    }

    public final int hashCode() {
        return this.f7626c.hashCode() + AbstractC0203L.m503d(this.f7624a * 31, 31, this.f7625b);
    }

    public final String toString() {
        return "Episode(number=" + this.f7624a + ", contentId=" + this.f7625b + ", audioLocales=" + this.f7626c + ")";
    }
}
