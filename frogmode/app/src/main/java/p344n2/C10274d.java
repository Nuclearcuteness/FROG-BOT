package p344n2;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: n2.d */
/* loaded from: classes3.dex */
public final class C10274d extends LinkedHashMap {
    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        return size() > 4;
    }
}
