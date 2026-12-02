package p394t1;

import android.view.DisplayCutout;
import p304j$.util.Objects;

/* renamed from: t1.i */
/* loaded from: classes.dex */
public final class C10946i {

    /* renamed from: a */
    public final DisplayCutout f46577a;

    public C10946i(DisplayCutout displayCutout) {
        this.f46577a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C10946i.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f46577a, ((C10946i) obj).f46577a);
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f46577a.hashCode();
        return hashCode;
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f46577a + "}";
    }
}
