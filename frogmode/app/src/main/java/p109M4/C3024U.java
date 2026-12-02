package p109M4;

import android.net.Uri;
import p195W6.AbstractC5444k;

/* renamed from: M4.U */
/* loaded from: classes3.dex */
public final class C3024U {

    /* renamed from: a */
    public final String f10901a;

    /* renamed from: b */
    public final Uri f10902b;

    public /* synthetic */ C3024U() {
        this(null, "");
    }

    /* renamed from: a */
    public final Uri m5314a() {
        return this.f10902b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3024U)) {
            return false;
        }
        C3024U c3024u = (C3024U) obj;
        return AbstractC5444k.m9023c(this.f10901a, c3024u.f10901a) && AbstractC5444k.m9023c(this.f10902b, c3024u.f10902b);
    }

    public final int hashCode() {
        int hashCode = this.f10901a.hashCode() * 31;
        Uri uri = this.f10902b;
        return hashCode + (uri == null ? 0 : uri.hashCode());
    }

    public final String toString() {
        return "DiagnosticSubmissionInput(description=" + this.f10901a + ", screenshotUri=" + this.f10902b + ")";
    }

    public C3024U(Uri uri, String str) {
        AbstractC5444k.m9028h(str, "description");
        this.f10901a = str;
        this.f10902b = uri;
    }
}
