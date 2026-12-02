package p125O4;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p050F6.AbstractC1148q;
import p195W6.AbstractC5444k;

/* renamed from: O4.c2 */
/* loaded from: classes3.dex */
public final class C3366c2 {

    /* renamed from: a */
    public final int f12134a;

    /* renamed from: b */
    public final String f12135b;

    /* renamed from: c */
    public final String f12136c;

    /* renamed from: d */
    public final List f12137d;

    public C3366c2(int i8, String str, String str2, List list) {
        AbstractC5444k.m9028h(str, "title");
        this.f12134a = i8;
        this.f12135b = str;
        this.f12136c = str2;
        this.f12137d = list;
    }

    /* renamed from: a */
    public final int m6013a() {
        List list = this.f12137d;
        int i8 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C3356a2) it.next()).m5993e() && (i8 = i8 + 1) < 0) {
                AbstractC1148q.m2352o0();
                throw null;
            }
        }
        return i8;
    }

    /* renamed from: b */
    public final int m6014b() {
        List list = this.f12137d;
        int i8 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C3356a2) it.next()).m5994f() && (i8 = i8 + 1) < 0) {
                AbstractC1148q.m2352o0();
                throw null;
            }
        }
        return i8;
    }

    /* renamed from: c */
    public final long m6015c() {
        Iterator it = this.f12137d.iterator();
        long j8 = 0;
        while (it.hasNext()) {
            j8 += ((C3356a2) it.next()).m5991c();
        }
        return j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3366c2)) {
            return false;
        }
        C3366c2 c3366c2 = (C3366c2) obj;
        return this.f12134a == c3366c2.f12134a && AbstractC5444k.m9023c(this.f12135b, c3366c2.f12135b) && AbstractC5444k.m9023c(this.f12136c, c3366c2.f12136c) && AbstractC5444k.m9023c(this.f12137d, c3366c2.f12137d);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f12134a * 31, 31, this.f12135b);
        String str = this.f12136c;
        return this.f12137d.hashCode() + ((m503d + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfflineSeries(anilistId=");
        sb.append(this.f12134a);
        sb.append(", title=");
        sb.append(this.f12135b);
        sb.append(", artworkUrl=");
        sb.append(this.f12136c);
        sb.append(", episodes=");
        return AbstractC0165m.m379B(sb, this.f12137d, ")");
    }
}
