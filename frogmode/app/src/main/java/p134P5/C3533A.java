package p134P5;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;

/* renamed from: P5.A */
/* loaded from: classes3.dex */
public final class C3533A {

    /* renamed from: d */
    public static final Uri f12821d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* renamed from: a */
    public final String f12822a;

    /* renamed from: b */
    public final String f12823b;

    /* renamed from: c */
    public final boolean f12824c;

    public C3533A(String str, boolean z8) {
        AbstractC3556s.m6542c(str);
        this.f12822a = str;
        AbstractC3556s.m6542c("com.google.android.gms");
        this.f12823b = "com.google.android.gms";
        this.f12824c = z8;
    }

    /* renamed from: a */
    public final Intent m6511a(Context context) {
        Bundle bundle;
        String str = this.f12822a;
        if (str == null) {
            return new Intent().setComponent(null);
        }
        if (this.f12824c) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("serviceActionBundleKey", str);
            try {
                bundle = context.getContentResolver().call(f12821d, "serviceIntentCall", (String) null, bundle2);
            } catch (IllegalArgumentException e3) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e3.toString()));
                bundle = null;
            }
            r1 = bundle != null ? (Intent) bundle.getParcelable("serviceResponseIntentKey") : null;
            if (r1 == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
            }
        }
        return r1 == null ? new Intent(str).setPackage(this.f12823b) : r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3533A)) {
            return false;
        }
        C3533A c3533a = (C3533A) obj;
        return AbstractC3556s.m6547h(this.f12822a, c3533a.f12822a) && AbstractC3556s.m6547h(this.f12823b, c3533a.f12823b) && AbstractC3556s.m6547h(null, null) && this.f12824c == c3533a.f12824c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12822a, this.f12823b, null, 4225, Boolean.valueOf(this.f12824c)});
    }

    public final String toString() {
        String str = this.f12822a;
        if (str != null) {
            return str;
        }
        AbstractC3556s.m6544e(null);
        throw null;
    }
}
