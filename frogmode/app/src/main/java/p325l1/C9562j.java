package p325l1;

import android.content.res.Resources;
import p304j$.util.Objects;

/* renamed from: l1.j */
/* loaded from: classes3.dex */
public final class C9562j {

    /* renamed from: a */
    public final Resources f40293a;

    /* renamed from: b */
    public final Resources.Theme f40294b;

    public C9562j(Resources resources, Resources.Theme theme) {
        this.f40293a = resources;
        this.f40294b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9562j.class == obj.getClass()) {
            C9562j c9562j = (C9562j) obj;
            if (this.f40293a.equals(c9562j.f40293a) && Objects.equals(this.f40294b, c9562j.f40294b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f40293a, this.f40294b);
    }
}
