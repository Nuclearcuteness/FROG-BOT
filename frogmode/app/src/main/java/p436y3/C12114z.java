package p436y3;

import android.content.ComponentName;
import java.util.ArrayList;
import p011B2.C0320d;
import p419w3.C11728C;

/* renamed from: y3.z */
/* loaded from: classes3.dex */
public final class C12114z {

    /* renamed from: a */
    public final AbstractC12103o f51116a;

    /* renamed from: b */
    public final ArrayList f51117b = new ArrayList();

    /* renamed from: c */
    public final boolean f51118c;

    /* renamed from: d */
    public final C11728C f51119d;

    /* renamed from: e */
    public C0320d f51120e;

    public C12114z(AbstractC12103o abstractC12103o, boolean z8) {
        this.f51116a = abstractC12103o;
        this.f51119d = abstractC12103o.f51052n;
        this.f51118c = z8;
    }

    /* renamed from: a */
    public final C12066A m19354a(String str) {
        ArrayList arrayList = this.f51117b;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C12066A) arrayList.get(i8)).f50908b.equals(str)) {
                return (C12066A) arrayList.get(i8);
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.f51119d.f49597n).getPackageName() + " }";
    }
}
