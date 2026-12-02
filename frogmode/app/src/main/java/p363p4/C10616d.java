package p363p4;

import android.graphics.Bitmap;
import java.util.Map;
import p195W6.AbstractC5444k;

/* renamed from: p4.d */
/* loaded from: classes.dex */
public final class C10616d {

    /* renamed from: a */
    public final Bitmap f45288a;

    /* renamed from: b */
    public final Map f45289b;

    public C10616d(Bitmap bitmap, Map map) {
        this.f45288a = bitmap;
        this.f45289b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10616d)) {
            return false;
        }
        C10616d c10616d = (C10616d) obj;
        return AbstractC5444k.m9023c(this.f45288a, c10616d.f45288a) && AbstractC5444k.m9023c(this.f45289b, c10616d.f45289b);
    }

    public final int hashCode() {
        return this.f45289b.hashCode() + (this.f45288a.hashCode() * 31);
    }

    public final String toString() {
        return "Value(bitmap=" + this.f45288a + ", extras=" + this.f45289b + ')';
    }
}
