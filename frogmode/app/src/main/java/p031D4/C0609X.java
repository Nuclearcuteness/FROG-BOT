package p031D4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: D4.X */
/* loaded from: classes3.dex */
public final class C0609X {
    public static final C0608W Companion = new C0608W();

    /* renamed from: a */
    public final String f2156a;

    /* renamed from: b */
    public final String f2157b;

    /* renamed from: c */
    public final String f2158c;

    /* renamed from: d */
    public final String f2159d;

    /* renamed from: e */
    public final String f2160e;

    /* renamed from: f */
    public final String f2161f;

    /* renamed from: g */
    public final String f2162g;

    public /* synthetic */ C0609X(int i8, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if ((i8 & 1) == 0) {
            this.f2156a = null;
        } else {
            this.f2156a = str;
        }
        if ((i8 & 2) == 0) {
            this.f2157b = null;
        } else {
            this.f2157b = str2;
        }
        if ((i8 & 4) == 0) {
            this.f2158c = null;
        } else {
            this.f2158c = str3;
        }
        if ((i8 & 8) == 0) {
            this.f2159d = null;
        } else {
            this.f2159d = str4;
        }
        if ((i8 & 16) == 0) {
            this.f2160e = null;
        } else {
            this.f2160e = str5;
        }
        if ((i8 & 32) == 0) {
            this.f2161f = null;
        } else {
            this.f2161f = str6;
        }
        if ((i8 & 64) == 0) {
            this.f2162g = null;
        } else {
            this.f2162g = str7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0609X)) {
            return false;
        }
        C0609X c0609x = (C0609X) obj;
        return AbstractC5444k.m9023c(this.f2156a, c0609x.f2156a) && AbstractC5444k.m9023c(this.f2157b, c0609x.f2157b) && AbstractC5444k.m9023c(this.f2158c, c0609x.f2158c) && AbstractC5444k.m9023c(this.f2159d, c0609x.f2159d) && AbstractC5444k.m9023c(this.f2160e, c0609x.f2160e) && AbstractC5444k.m9023c(this.f2161f, c0609x.f2161f) && AbstractC5444k.m9023c(this.f2162g, c0609x.f2162g);
    }

    public final int hashCode() {
        String str = this.f2156a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f2157b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f2158c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f2159d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f2160e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f2161f;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f2162g;
        return hashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscordUserResponse(id=");
        sb.append(this.f2156a);
        sb.append(", sub=");
        sb.append(this.f2157b);
        sb.append(", username=");
        sb.append(this.f2158c);
        sb.append(", preferredUsername=");
        sb.append(this.f2159d);
        sb.append(", globalName=");
        sb.append(this.f2160e);
        sb.append(", nickname=");
        sb.append(this.f2161f);
        sb.append(", name=");
        return AbstractC5147m.m8448s(sb, this.f2162g, ")");
    }
}
