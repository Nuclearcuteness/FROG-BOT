package p058G5;

import android.util.LruCache;
import java.util.ArrayList;
import p134P5.AbstractC3556s;

/* renamed from: G5.y */
/* loaded from: classes3.dex */
public final class C1322y extends LruCache {

    /* renamed from: a */
    public final /* synthetic */ C1300c f4557a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1322y(C1300c c1300c) {
        super(20);
        this.f4557a = c1300c;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z8, Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) obj;
        if (z8) {
            C1300c c1300c = this.f4557a;
            AbstractC3556s.m6544e((ArrayList) c1300c.f4448e);
            ((ArrayList) c1300c.f4448e).add(num);
        }
    }
}
