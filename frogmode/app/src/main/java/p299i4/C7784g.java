package p299i4;

import android.graphics.drawable.BitmapDrawable;
import p395t2.AbstractC10980c;

/* renamed from: i4.g */
/* loaded from: classes.dex */
public final class C7784g {

    /* renamed from: a */
    public final BitmapDrawable f31904a;

    /* renamed from: b */
    public final boolean f31905b;

    public C7784g(BitmapDrawable bitmapDrawable, boolean z8) {
        this.f31904a = bitmapDrawable;
        this.f31905b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7784g)) {
            return false;
        }
        C7784g c7784g = (C7784g) obj;
        return this.f31904a.equals(c7784g.f31904a) && this.f31905b == c7784g.f31905b;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f31905b) + (this.f31904a.hashCode() * 31);
    }
}
