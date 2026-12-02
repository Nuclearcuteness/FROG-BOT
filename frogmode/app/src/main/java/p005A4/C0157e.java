package p005A4;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: A4.e */
/* loaded from: classes3.dex */
public final class C0157e {
    public static final C0156d Companion = new C0156d();

    /* renamed from: a */
    public final String f563a;

    /* renamed from: b */
    public final String f564b;

    /* renamed from: c */
    public final String f565c;

    /* renamed from: d */
    public final String f566d;

    /* renamed from: e */
    public final String f567e;

    /* renamed from: f */
    public final long f568f;

    public /* synthetic */ C0157e(int i8, String str, String str2, String str3, String str4, String str5, long j8) {
        if ((i8 & 1) == 0) {
            this.f563a = null;
        } else {
            this.f563a = str;
        }
        if ((i8 & 2) == 0) {
            this.f564b = null;
        } else {
            this.f564b = str2;
        }
        if ((i8 & 4) == 0) {
            this.f565c = null;
        } else {
            this.f565c = str3;
        }
        if ((i8 & 8) == 0) {
            this.f566d = null;
        } else {
            this.f566d = str4;
        }
        if ((i8 & 16) == 0) {
            this.f567e = null;
        } else {
            this.f567e = str5;
        }
        if ((i8 & 32) == 0) {
            this.f568f = 0L;
        } else {
            this.f568f = j8;
        }
    }

    /* renamed from: a */
    public final boolean m372a() {
        String str;
        String str2 = this.f566d;
        return (str2 == null || AbstractC7049p.m12354c1(str2) || (str = this.f567e) == null || AbstractC7049p.m12354c1(str)) ? false : true;
    }

    /* renamed from: b */
    public final boolean m373b() {
        String str;
        String str2 = this.f564b;
        return (str2 == null || AbstractC7049p.m12354c1(str2) || (str = this.f565c) == null || AbstractC7049p.m12354c1(str)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0157e)) {
            return false;
        }
        C0157e c0157e = (C0157e) obj;
        return AbstractC5444k.m9023c(this.f563a, c0157e.f563a) && AbstractC5444k.m9023c(this.f564b, c0157e.f564b) && AbstractC5444k.m9023c(this.f565c, c0157e.f565c) && AbstractC5444k.m9023c(this.f566d, c0157e.f566d) && AbstractC5444k.m9023c(this.f567e, c0157e.f567e) && this.f568f == c0157e.f568f;
    }

    public final int hashCode() {
        String str = this.f563a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f564b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f565c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f566d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f567e;
        int hashCode5 = str5 != null ? str5.hashCode() : 0;
        long j8 = this.f568f;
        return ((hashCode4 + hashCode5) * 31) + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackupCredentials(aniListToken=");
        sb.append(this.f563a);
        sb.append(", openSubtitlesUsername=");
        sb.append(this.f564b);
        sb.append(", openSubtitlesPassword=");
        sb.append(this.f565c);
        sb.append(", malCode=");
        sb.append(this.f566d);
        sb.append(", malVerifier=");
        sb.append(this.f567e);
        sb.append(", malIssuedAt=");
        return AbstractC4069E1.m7230p(this.f568f, ")", sb);
    }

    public C0157e(String str, String str2, String str3, String str4, String str5, long j8) {
        this.f563a = str;
        this.f564b = str2;
        this.f565c = str3;
        this.f566d = str4;
        this.f567e = str5;
        this.f568f = j8;
    }
}
