package p180V0;

import p195W6.AbstractC5444k;

/* renamed from: V0.C */
/* loaded from: classes.dex */
public final class C4848C {

    /* renamed from: a */
    public final AbstractC4860i f19423a;

    /* renamed from: b */
    public final C4871t f19424b;

    /* renamed from: c */
    public final int f19425c;

    /* renamed from: d */
    public final int f19426d;

    /* renamed from: e */
    public final Object f19427e;

    public C4848C(AbstractC4860i abstractC4860i, C4871t c4871t, int i8, int i9, Object obj) {
        this.f19423a = abstractC4860i;
        this.f19424b = c4871t;
        this.f19425c = i8;
        this.f19426d = i9;
        this.f19427e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4848C)) {
            return false;
        }
        C4848C c4848c = (C4848C) obj;
        return AbstractC5444k.m9023c(this.f19423a, c4848c.f19423a) && AbstractC5444k.m9023c(this.f19424b, c4848c.f19424b) && this.f19425c == c4848c.f19425c && this.f19426d == c4848c.f19426d && AbstractC5444k.m9023c(this.f19427e, c4848c.f19427e);
    }

    public final int hashCode() {
        AbstractC4860i abstractC4860i = this.f19423a;
        int hashCode = (((((((abstractC4860i == null ? 0 : abstractC4860i.hashCode()) * 31) + this.f19424b.f19477m) * 31) + this.f19425c) * 31) + this.f19426d) * 31;
        Object obj = this.f19427e;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.f19423a);
        sb.append(", fontWeight=");
        sb.append(this.f19424b);
        sb.append(", fontStyle=");
        String str = "Invalid";
        int i8 = this.f19425c;
        sb.append((Object) (i8 == 0 ? "Normal" : i8 == 1 ? "Italic" : "Invalid"));
        sb.append(", fontSynthesis=");
        int i9 = this.f19426d;
        if (i9 == 0) {
            str = "None";
        } else if (i9 == 1) {
            str = "All";
        } else if (i9 == 2) {
            str = "Weight";
        } else if (i9 == 3) {
            str = "Style";
        }
        sb.append((Object) str);
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.f19427e);
        sb.append(')');
        return sb.toString();
    }
}
