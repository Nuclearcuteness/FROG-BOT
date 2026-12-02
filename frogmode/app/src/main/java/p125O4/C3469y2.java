package p125O4;

import android.net.Uri;
import p195W6.AbstractC5444k;

/* renamed from: O4.y2 */
/* loaded from: classes3.dex */
public final class C3469y2 {

    /* renamed from: a */
    public final Uri f12567a;

    /* renamed from: b */
    public final String f12568b;

    public C3469y2(Uri uri, String str) {
        AbstractC5444k.m9028h(str, "fileName");
        this.f12567a = uri;
        this.f12568b = str;
    }

    /* renamed from: a */
    public final String m6280a() {
        return this.f12568b;
    }

    /* renamed from: b */
    public final Uri m6281b() {
        return this.f12567a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3469y2)) {
            return false;
        }
        C3469y2 c3469y2 = (C3469y2) obj;
        return AbstractC5444k.m9023c(this.f12567a, c3469y2.f12567a) && AbstractC5444k.m9023c(this.f12568b, c3469y2.f12568b);
    }

    public final int hashCode() {
        return this.f12568b.hashCode() + (this.f12567a.hashCode() * 31);
    }

    public final String toString() {
        return "PublishedFile(uri=" + this.f12567a + ", fileName=" + this.f12568b + ")";
    }
}
