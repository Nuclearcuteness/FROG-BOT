package p329l5;

import android.graphics.Bitmap;
import android.util.LruCache;
import p195W6.AbstractC5444k;
import p359p0.C10532h;

/* renamed from: l5.q0 */
/* loaded from: classes3.dex */
public final class C9970q0 extends LruCache {
    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        ((Number) obj).longValue();
        C10532h c10532h = (C10532h) obj2;
        AbstractC5444k.m9028h(c10532h, "value");
        Bitmap bitmap = c10532h.f44691a;
        return bitmap.getHeight() * bitmap.getWidth() * 4;
    }
}
