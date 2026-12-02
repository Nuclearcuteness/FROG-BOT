package p039E4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: E4.U */
/* loaded from: classes3.dex */
public final class C0817U {

    /* renamed from: a */
    public final String f2956a;

    /* renamed from: b */
    public final String f2957b;

    /* renamed from: c */
    public final int f2958c;

    /* renamed from: d */
    public final int f2959d;

    public C0817U(int i8, int i9, String str, String str2) {
        AbstractC5444k.m9028h(str, "fileName");
        AbstractC5444k.m9028h(str2, "xml");
        this.f2956a = str;
        this.f2957b = str2;
        this.f2958c = i8;
        this.f2959d = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0817U)) {
            return false;
        }
        C0817U c0817u = (C0817U) obj;
        return AbstractC5444k.m9023c(this.f2956a, c0817u.f2956a) && AbstractC5444k.m9023c(this.f2957b, c0817u.f2957b) && this.f2958c == c0817u.f2958c && this.f2959d == c0817u.f2959d;
    }

    public final int hashCode() {
        return ((AbstractC0203L.m503d(this.f2956a.hashCode() * 31, 31, this.f2957b) + this.f2958c) * 31) + this.f2959d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalExportFile(fileName=");
        sb.append(this.f2956a);
        sb.append(", xml=");
        sb.append(this.f2957b);
        sb.append(", exportedCount=");
        sb.append(this.f2958c);
        sb.append(", skippedCount=");
        return AbstractC0203L.m514o(sb, this.f2959d, ")");
    }
}
