package androidx.media3.cast;

import android.content.Context;
import com.google.android.gms.internal.cast.C6693f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p040E5.C0881i;
import p049F5.C1095c;
import p058G5.C1298a;

/* loaded from: classes3.dex */
public final class DefaultCastOptionsProvider {
    public List<C6693f> getAdditionalSessionProviders(Context context) {
        return Collections.EMPTY_LIST;
    }

    public C1095c getCastOptions(Context context) {
        ArrayList arrayList = new ArrayList();
        C0881i c0881i = new C0881i();
        ArrayList arrayList2 = new ArrayList();
        C1298a c1298a = C1095c.f3871E;
        if (c1298a != null) {
            return new C1095c("A12D4273", arrayList, true, c0881i, false, c1298a, false, 0.05000000074505806d, false, false, false, arrayList2, true, false, C1095c.f3869C, C1095c.f3870D);
        }
        throw new NullPointerException("use Optional.orNull() instead of Optional.or(null)");
    }
}
