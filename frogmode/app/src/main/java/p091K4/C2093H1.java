package p091K4;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: K4.H1 */
/* loaded from: classes.dex */
public final class C2093H1 extends LinkedHashMap {

    /* renamed from: m */
    public final /* synthetic */ int f7592m;

    /* renamed from: n */
    public final /* synthetic */ int f7593n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2093H1(int i8, int i9) {
        super(i8, 0.75f, true);
        this.f7592m = i9;
        this.f7593n = i8;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.f7592m) {
            case 0:
                if (super.size() > this.f7593n) {
                }
                break;
            case 1:
                if (super.size() > this.f7593n) {
                }
                break;
            case 2:
                if (super.size() > this.f7593n) {
                }
                break;
            case 3:
                if (super.size() > this.f7593n) {
                }
                break;
            case 4:
                if (super.size() > this.f7593n) {
                }
                break;
            default:
                if (super.size() > this.f7593n) {
                }
                break;
        }
        return false;
    }
}
