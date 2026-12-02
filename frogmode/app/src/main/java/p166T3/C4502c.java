package p166T3;

import android.net.Uri;
import p195W6.AbstractC5444k;

/* renamed from: T3.c */
/* loaded from: classes3.dex */
public final class C4502c {

    /* renamed from: a */
    public final Uri f17433a;

    /* renamed from: b */
    public final boolean f17434b;

    public C4502c(boolean z8, Uri uri) {
        this.f17433a = uri;
        this.f17434b = z8;
    }

    /* renamed from: a */
    public final Uri m7555a() {
        return this.f17433a;
    }

    /* renamed from: b */
    public final boolean m7556b() {
        return this.f17434b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C4502c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        C4502c c4502c = (C4502c) obj;
        return AbstractC5444k.m9023c(this.f17433a, c4502c.f17433a) && this.f17434b == c4502c.f17434b;
    }

    public final int hashCode() {
        return (this.f17433a.hashCode() * 31) + (this.f17434b ? 1231 : 1237);
    }
}
