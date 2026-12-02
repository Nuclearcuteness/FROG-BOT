package p449z7;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import p008B.AbstractC0203L;
import p051F7.AbstractC1161d;
import p195W6.AbstractC5444k;

/* renamed from: z7.o */
/* loaded from: classes3.dex */
public final class C12494o {

    /* renamed from: j */
    public static final Pattern f52699j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k */
    public static final Pattern f52700k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l */
    public static final Pattern f52701l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m */
    public static final Pattern f52702m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a */
    public final String f52703a;

    /* renamed from: b */
    public final String f52704b;

    /* renamed from: c */
    public final long f52705c;

    /* renamed from: d */
    public final String f52706d;

    /* renamed from: e */
    public final String f52707e;

    /* renamed from: f */
    public final boolean f52708f;

    /* renamed from: g */
    public final boolean f52709g;

    /* renamed from: h */
    public final boolean f52710h;

    /* renamed from: i */
    public final boolean f52711i;

    public C12494o(String str, String str2, long j8, String str3, String str4, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.f52703a = str;
        this.f52704b = str2;
        this.f52705c = j8;
        this.f52706d = str3;
        this.f52707e = str4;
        this.f52708f = z8;
        this.f52709g = z9;
        this.f52710h = z10;
        this.f52711i = z11;
    }

    /* renamed from: a */
    public final String m19764a() {
        return this.f52703a;
    }

    /* renamed from: b */
    public final String m19765b() {
        return this.f52704b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12494o)) {
            return false;
        }
        C12494o c12494o = (C12494o) obj;
        return AbstractC5444k.m9023c(c12494o.f52703a, this.f52703a) && AbstractC5444k.m9023c(c12494o.f52704b, this.f52704b) && c12494o.f52705c == this.f52705c && AbstractC5444k.m9023c(c12494o.f52706d, this.f52706d) && AbstractC5444k.m9023c(c12494o.f52707e, this.f52707e) && c12494o.f52708f == this.f52708f && c12494o.f52709g == this.f52709g && c12494o.f52710h == this.f52710h && c12494o.f52711i == this.f52711i;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(527, 31, this.f52703a), 31, this.f52704b);
        long j8 = this.f52705c;
        return ((((((AbstractC0203L.m503d(AbstractC0203L.m503d((m503d + ((int) (j8 ^ (j8 >>> 32)))) * 31, 31, this.f52706d), 31, this.f52707e) + (this.f52708f ? 1231 : 1237)) * 31) + (this.f52709g ? 1231 : 1237)) * 31) + (this.f52710h ? 1231 : 1237)) * 31) + (this.f52711i ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f52703a);
        sb.append('=');
        sb.append(this.f52704b);
        if (this.f52710h) {
            long j8 = this.f52705c;
            if (j8 == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String format = ((DateFormat) AbstractC1161d.f3964a.get()).format(new Date(j8));
                AbstractC5444k.m9027g(format, "STANDARD_DATE_FORMAT.get().format(this)");
                sb.append(format);
            }
        }
        if (!this.f52711i) {
            sb.append("; domain=");
            sb.append(this.f52706d);
        }
        sb.append("; path=");
        sb.append(this.f52707e);
        if (this.f52708f) {
            sb.append("; secure");
        }
        if (this.f52709g) {
            sb.append("; httponly");
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString()");
        return sb2;
    }
}
