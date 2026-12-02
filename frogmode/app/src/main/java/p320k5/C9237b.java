package p320k5;

import java.util.ArrayList;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.b */
/* loaded from: classes3.dex */
public final class C9237b {

    /* renamed from: a */
    public final String f38938a;

    /* renamed from: b */
    public final String f38939b;

    /* renamed from: c */
    public final String f38940c;

    /* renamed from: d */
    public final int f38941d;

    /* renamed from: e */
    public final ArrayList f38942e;

    /* renamed from: f */
    public final int f38943f;

    /* renamed from: g */
    public final boolean f38944g;

    /* renamed from: h */
    public final String f38945h;

    /* renamed from: i */
    public final String f38946i;

    /* renamed from: j */
    public final String f38947j;

    public C9237b(String str, String str2, String str3, int i8, ArrayList arrayList, int i9, boolean z8, String str4, String str5, String str6) {
        AbstractC5444k.m9028h(str, "displayName");
        AbstractC5444k.m9028h(str2, "handle");
        AbstractC5444k.m9028h(str3, "serviceLabel");
        AbstractC5444k.m9028h(str4, "headerUrl");
        AbstractC5444k.m9028h(str5, "avatarUrl");
        AbstractC5444k.m9028h(str6, "bio");
        this.f38938a = str;
        this.f38939b = str2;
        this.f38940c = str3;
        this.f38941d = i8;
        this.f38942e = arrayList;
        this.f38943f = i9;
        this.f38944g = z8;
        this.f38945h = str4;
        this.f38946i = str5;
        this.f38947j = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9237b)) {
            return false;
        }
        C9237b c9237b = (C9237b) obj;
        return AbstractC5444k.m9023c(this.f38938a, c9237b.f38938a) && AbstractC5444k.m9023c(this.f38939b, c9237b.f38939b) && AbstractC5444k.m9023c(this.f38940c, c9237b.f38940c) && this.f38941d == c9237b.f38941d && this.f38942e.equals(c9237b.f38942e) && this.f38943f == c9237b.f38943f && this.f38944g == c9237b.f38944g && AbstractC5444k.m9023c(this.f38945h, c9237b.f38945h) && AbstractC5444k.m9023c(this.f38946i, c9237b.f38946i) && AbstractC5444k.m9023c(this.f38947j, c9237b.f38947j);
    }

    public final int hashCode() {
        return this.f38947j.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d((((((this.f38942e.hashCode() + ((AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38938a.hashCode() * 31, 31, this.f38939b), 31, this.f38940c) + this.f38941d) * 31)) * 31) + this.f38943f) * 31) + (this.f38944g ? 1231 : 1237)) * 31, 31, this.f38945h), 31, this.f38946i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdultCreatorPage(displayName=");
        sb.append(this.f38938a);
        sb.append(", handle=");
        sb.append(this.f38939b);
        sb.append(", serviceLabel=");
        sb.append(this.f38940c);
        sb.append(", totalPosts=");
        sb.append(this.f38941d);
        sb.append(", posts=");
        sb.append(this.f38942e);
        sb.append(", nextOffset=");
        sb.append(this.f38943f);
        sb.append(", hasMore=");
        sb.append(this.f38944g);
        sb.append(", headerUrl=");
        sb.append(this.f38945h);
        sb.append(", avatarUrl=");
        sb.append(this.f38946i);
        sb.append(", bio=");
        return AbstractC5147m.m8448s(sb, this.f38947j, ")");
    }
}
