package p193W4;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import p050F6.AbstractC1125G;
import p442z0.AbstractC12295c;

/* renamed from: W4.I0 */
/* loaded from: classes3.dex */
public final class C5272I0 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f21295m;

    /* renamed from: n */
    public final /* synthetic */ LinkedHashMap f21296n;

    public /* synthetic */ C5272I0(LinkedHashMap linkedHashMap, int i8) {
        this.f21295m = i8;
        this.f21296n = linkedHashMap;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f21295m) {
            case 0:
                String str = ((C5387p2) obj).f21902b;
                LinkedHashMap linkedHashMap = this.f21296n;
                Long l8 = (Long) linkedHashMap.get(str);
                Long valueOf = Long.valueOf(l8 != null ? l8.longValue() : 0L);
                Long l9 = (Long) linkedHashMap.get(((C5387p2) obj2).f21902b);
                return AbstractC12295c.m19535l(valueOf, Long.valueOf(l9 != null ? l9.longValue() : 0L));
            default:
                LinkedHashMap linkedHashMap2 = this.f21296n;
                return AbstractC12295c.m19535l(Integer.valueOf(((List) AbstractC1125G.m2222a0((String) obj, linkedHashMap2)).size()), Integer.valueOf(((List) AbstractC1125G.m2222a0((String) obj2, linkedHashMap2)).size()));
        }
    }
}
