package p109M4;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: M4.A0 */
/* loaded from: classes.dex */
public final class C3003A0 {

    /* renamed from: a */
    public final String f10836a;

    /* renamed from: b */
    public final String f10837b;

    /* renamed from: c */
    public final long f10838c;

    public C3003A0(long j8, String str, String str2) {
        this.f10836a = str;
        this.f10837b = str2;
        this.f10838c = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3003A0)) {
            return false;
        }
        C3003A0 c3003a0 = (C3003A0) obj;
        return AbstractC5444k.m9023c(this.f10836a, c3003a0.f10836a) && AbstractC5444k.m9023c(this.f10837b, c3003a0.f10837b) && this.f10838c == c3003a0.f10838c;
    }

    public final int hashCode() {
        String str = this.f10836a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f10837b;
        return AbstractC7166j.m12518l(this.f10838c) + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemWebViewProvider(packageName=");
        sb.append(this.f10836a);
        sb.append(", versionName=");
        sb.append(this.f10837b);
        sb.append(", versionCode=");
        return AbstractC4069E1.m7230p(this.f10838c, ")", sb);
    }
}
