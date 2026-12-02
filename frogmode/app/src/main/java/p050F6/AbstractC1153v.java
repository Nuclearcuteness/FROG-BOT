package p050F6;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: F6.v */
/* loaded from: classes.dex */
public abstract class AbstractC1153v extends AbstractC1152u {
    /* renamed from: s0 */
    public static void m2356s0(List list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    /* renamed from: t0 */
    public static void m2357t0(Comparator comparator, List list) {
        AbstractC5444k.m9028h(list, "<this>");
        AbstractC5444k.m9028h(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
