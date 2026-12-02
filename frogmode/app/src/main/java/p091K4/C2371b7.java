package p091K4;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: K4.b7 */
/* loaded from: classes3.dex */
public final class C2371b7 extends LinkedHashMap {

    /* renamed from: m */
    public final /* synthetic */ int f8550m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2371b7(int i8) {
        super(i8, 0.75f, true);
        this.f8550m = i8;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        return super.size() > this.f8550m;
    }
}
