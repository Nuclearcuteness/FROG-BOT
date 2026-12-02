package p040E5;

import android.os.Bundle;
import android.support.v4.media.session.C6062z;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.Set;
import java.util.UUID;
import p049F5.C1092H;
import p110M5.InterfaceC3083b;
import p134P5.AbstractC3556s;

/* renamed from: E5.e */
/* loaded from: classes3.dex */
public final class C0877e implements InterfaceC3083b {

    /* renamed from: b */
    public final CastDevice f3136b;

    /* renamed from: c */
    public final C1092H f3137c;

    /* renamed from: d */
    public final Bundle f3138d;

    /* renamed from: e */
    public final String f3139e = UUID.randomUUID().toString();

    public /* synthetic */ C0877e(C6062z c6062z) {
        this.f3136b = (CastDevice) c6062z.f24121n;
        this.f3137c = (C1092H) c6062z.f24122o;
        this.f3138d = (Bundle) c6062z.f24123p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r1 == r3) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0877e)) {
            return false;
        }
        C0877e c0877e = (C0877e) obj;
        if (AbstractC3556s.m6547h(this.f3136b, c0877e.f3136b)) {
            Bundle bundle = this.f3138d;
            Bundle bundle2 = c0877e.f3138d;
            if (bundle != null && bundle2 != null) {
                if (bundle.size() == bundle2.size()) {
                    Set<String> keySet = bundle.keySet();
                    if (keySet.containsAll(bundle2.keySet())) {
                        for (String str : keySet) {
                            if (!AbstractC3556s.m6547h(bundle.get(str), bundle2.get(str))) {
                                break;
                            }
                        }
                        if (AbstractC3556s.m6547h(this.f3139e, c0877e.f3139e)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3136b, this.f3138d, 0, this.f3139e});
    }
}
