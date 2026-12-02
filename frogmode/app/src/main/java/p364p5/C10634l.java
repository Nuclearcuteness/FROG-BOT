package p364p5;

import java.util.ArrayList;

/* renamed from: p5.l */
/* loaded from: classes3.dex */
public final class C10634l extends AbstractC10641s {

    /* renamed from: a */
    public final long f45358a;

    /* renamed from: b */
    public final long f45359b;

    /* renamed from: c */
    public final C10632j f45360c;

    /* renamed from: d */
    public final Integer f45361d;

    /* renamed from: e */
    public final String f45362e;

    /* renamed from: f */
    public final ArrayList f45363f;

    public C10634l(long j8, long j9, C10632j c10632j, Integer num, String str, ArrayList arrayList) {
        EnumC10645w enumC10645w = EnumC10645w.f45373m;
        this.f45358a = j8;
        this.f45359b = j9;
        this.f45360c = c10632j;
        this.f45361d = num;
        this.f45362e = str;
        this.f45363f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC10641s)) {
            return false;
        }
        C10634l c10634l = (C10634l) ((AbstractC10641s) obj);
        if (this.f45358a != c10634l.f45358a) {
            return false;
        }
        if (this.f45359b != c10634l.f45359b) {
            return false;
        }
        if (!this.f45360c.equals(c10634l.f45360c)) {
            return false;
        }
        Integer num = c10634l.f45361d;
        Integer num2 = this.f45361d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str = c10634l.f45362e;
        String str2 = this.f45362e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f45363f.equals(c10634l.f45363f)) {
            return false;
        }
        Object obj2 = EnumC10645w.f45373m;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        long j8 = this.f45358a;
        long j9 = this.f45359b;
        int hashCode = (((((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ this.f45360c.hashCode()) * 1000003;
        Integer num = this.f45361d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f45362e;
        return EnumC10645w.f45373m.hashCode() ^ ((((hashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f45363f.hashCode()) * 1000003);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f45358a + ", requestUptimeMs=" + this.f45359b + ", clientInfo=" + this.f45360c + ", logSource=" + this.f45361d + ", logSourceName=" + this.f45362e + ", logEvents=" + this.f45363f + ", qosTier=" + EnumC10645w.f45373m + "}";
    }
}
