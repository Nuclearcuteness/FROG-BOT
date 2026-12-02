package p257d5;

import java.util.Comparator;
import p442z0.AbstractC12295c;

/* renamed from: d5.C */
/* loaded from: classes3.dex */
public final class C6857C implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long l8 = ((C6871i) obj).f27517h;
        Long valueOf = Long.valueOf(l8 != null ? l8.longValue() : Long.MAX_VALUE);
        Long l9 = ((C6871i) obj2).f27517h;
        return AbstractC12295c.m19535l(valueOf, Long.valueOf(l9 != null ? l9.longValue() : Long.MAX_VALUE));
    }
}
