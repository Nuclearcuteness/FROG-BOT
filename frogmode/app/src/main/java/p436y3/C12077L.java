package p436y3;

import android.os.Bundle;
import android.util.Log;

/* renamed from: y3.L */
/* loaded from: classes3.dex */
public final class C12077L {

    /* renamed from: a */
    public final /* synthetic */ C12078M f50949a;

    public C12077L(C12078M c12078m) {
        this.f50949a = c12078m;
    }

    /* renamed from: a */
    public static void m19263a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    /* renamed from: b */
    public final void m19264b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        C12078M c12078m = this.f50949a;
        c12078m.f50951g = string;
        c12078m.f50952h = bundle.getString("transferableTitle");
    }
}
