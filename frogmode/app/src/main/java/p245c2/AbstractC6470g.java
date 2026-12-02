package p245c2;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import p012B3.C0331a;
import p199X1.AbstractC5622e;

/* renamed from: c2.g */
/* loaded from: classes3.dex */
public abstract class AbstractC6470g {
    /* renamed from: a */
    public static CronetEngine m11212a(Context context) {
        ArrayList arrayList = new ArrayList(CronetProvider.getAllProviders(context));
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!((CronetProvider) arrayList.get(size)).isEnabled() || CronetProvider.PROVIDER_NAME_FALLBACK.equals(((CronetProvider) arrayList.get(size)).getName())) {
                arrayList.remove(size);
            }
        }
        Collections.sort(arrayList, new C0331a(11));
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            String name = ((CronetProvider) arrayList.get(i8)).getName();
            try {
                CronetEngine build = ((CronetProvider) arrayList.get(i8)).createBuilder().build();
                AbstractC5622e.m9355b("CronetUtil", "CronetEngine built using " + name);
                return build;
            } catch (SecurityException unused) {
                AbstractC5622e.m9364k("CronetUtil", "Failed to build CronetEngine. Please check that the process has android.permission.ACCESS_NETWORK_STATE.");
            } catch (UnsatisfiedLinkError unused2) {
                AbstractC5622e.m9364k("CronetUtil", "Failed to link Cronet binaries. Please check that native Cronet binaries arebundled into your app.");
            }
        }
        AbstractC5622e.m9364k("CronetUtil", "CronetEngine could not be built.");
        return null;
    }
}
