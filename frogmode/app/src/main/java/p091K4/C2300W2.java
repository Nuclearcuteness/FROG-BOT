package p091K4;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: K4.W2 */
/* loaded from: classes.dex */
public final class C2300W2 extends LinkedHashMap {

    /* renamed from: m */
    public final /* synthetic */ int f8331m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2300W2(int i8, float f8, boolean z8, int i9) {
        super(i8, f8, z8);
        this.f8331m = i9;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.f8331m) {
            case 0:
                if (super.size() > 100) {
                }
                break;
            default:
                if (super.size() > 64) {
                }
                break;
        }
        return false;
    }
}
