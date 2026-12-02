package p273f5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p408v0.C11428g;

/* renamed from: f5.t1 */
/* loaded from: classes3.dex */
public final class C7301t1 {

    /* renamed from: a */
    public final String f29986a;

    /* renamed from: b */
    public final String f29987b;

    /* renamed from: c */
    public final C11428g f29988c;

    /* renamed from: d */
    public final String f29989d;

    public C7301t1(String str, String str2, C11428g c11428g, String str3) {
        this.f29986a = str;
        this.f29987b = str2;
        this.f29988c = c11428g;
        this.f29989d = str3;
    }

    /* renamed from: a */
    public final String m12655a() {
        return this.f29986a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7301t1)) {
            return false;
        }
        C7301t1 c7301t1 = (C7301t1) obj;
        return AbstractC5444k.m9023c(this.f29986a, c7301t1.f29986a) && AbstractC5444k.m9023c(this.f29987b, c7301t1.f29987b) && AbstractC5444k.m9023c(this.f29988c, c7301t1.f29988c) && AbstractC5444k.m9023c(this.f29989d, c7301t1.f29989d);
    }

    public final int hashCode() {
        return this.f29989d.hashCode() + ((this.f29988c.hashCode() + AbstractC0203L.m503d(this.f29986a.hashCode() * 31, 31, this.f29987b)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SettingsSectionTile(id=");
        sb.append(this.f29986a);
        sb.append(", title=");
        sb.append(this.f29987b);
        sb.append(", icon=");
        sb.append(this.f29988c);
        sb.append(", summary=");
        return AbstractC5147m.m8448s(sb, this.f29989d, ")");
    }
}
