package p138Q1;

import android.os.Build;
import android.text.TextUtils;
import p028D1.AbstractC0526F;

/* renamed from: Q1.a */
/* loaded from: classes3.dex */
public final class C3646a {

    /* renamed from: a */
    public C3648c f13234a;

    public C3646a(int i8, int i9, String str) {
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.f13234a = new C3648c(i8, i9, str);
            return;
        }
        C3647b c3647b = new C3647b(i8, i9, str);
        AbstractC0526F.m1301p(i8, i9, str);
        this.f13234a = c3647b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3646a)) {
            return false;
        }
        return this.f13234a.equals(((C3646a) obj).f13234a);
    }

    public final int hashCode() {
        return this.f13234a.hashCode();
    }
}
