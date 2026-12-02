package p320k5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: k5.o4 */
/* loaded from: classes3.dex */
public final class C9370o4 {

    /* renamed from: a */
    public final String f39535a;

    /* renamed from: b */
    public final String f39536b;

    /* renamed from: c */
    public final String f39537c;

    /* renamed from: d */
    public final String f39538d;

    /* renamed from: e */
    public final String f39539e;

    /* renamed from: f */
    public final boolean f39540f;

    public C9370o4(String str, String str2, String str3, String str4, String str5, boolean z8) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str3, "url");
        AbstractC5444k.m9028h(str4, "country");
        AbstractC5444k.m9028h(str5, "category");
        this.f39535a = str;
        this.f39536b = str2;
        this.f39537c = str3;
        this.f39538d = str4;
        this.f39539e = str5;
        this.f39540f = z8;
    }

    /* renamed from: a */
    public static C9370o4 m15589a(C9370o4 c9370o4, String str, String str2, String str3, int i8) {
        String str4 = (i8 & 2) != 0 ? c9370o4.f39536b : "DaddyLive artwork metadata";
        if ((i8 & 4) != 0) {
            str2 = c9370o4.f39537c;
        }
        String str5 = str2;
        if ((i8 & 8) != 0) {
            str3 = c9370o4.f39538d;
        }
        String str6 = str3;
        String str7 = c9370o4.f39539e;
        boolean z8 = c9370o4.f39540f;
        c9370o4.getClass();
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str4, "name");
        AbstractC5444k.m9028h(str5, "url");
        AbstractC5444k.m9028h(str6, "country");
        AbstractC5444k.m9028h(str7, "category");
        return new C9370o4(str, str4, str5, str6, str7, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9370o4)) {
            return false;
        }
        C9370o4 c9370o4 = (C9370o4) obj;
        return AbstractC5444k.m9023c(this.f39535a, c9370o4.f39535a) && AbstractC5444k.m9023c(this.f39536b, c9370o4.f39536b) && AbstractC5444k.m9023c(this.f39537c, c9370o4.f39537c) && AbstractC5444k.m9023c(this.f39538d, c9370o4.f39538d) && AbstractC5444k.m9023c(this.f39539e, c9370o4.f39539e) && this.f39540f == c9370o4.f39540f;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f39535a.hashCode() * 31, 31, this.f39536b), 31, this.f39537c), 31, this.f39538d), 31, this.f39539e) + (this.f39540f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Definition(id=");
        sb.append(this.f39535a);
        sb.append(", name=");
        sb.append(this.f39536b);
        sb.append(", url=");
        sb.append(this.f39537c);
        sb.append(", country=");
        sb.append(this.f39538d);
        sb.append(", category=");
        sb.append(this.f39539e);
        sb.append(", builtIn=");
        return AbstractC7166j.m12520n(")", sb, this.f39540f);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C9370o4(String str, int i8, String str2, String str3, String str4) {
        this(str, str2, str3, r4, r12, (i8 & 32) != 0);
        String str5;
        String str6 = (i8 & 8) != 0 ? "Worldwide" : str4;
        if ((i8 & 16) != 0) {
            str5 = "";
        } else {
            str5 = "Sports";
        }
    }
}
