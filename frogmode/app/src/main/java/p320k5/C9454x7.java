package p320k5;

import java.util.Comparator;
import org.json.JSONObject;
import p125O4.C3328T2;
import p442z0.AbstractC12295c;

/* renamed from: k5.x7 */
/* loaded from: classes3.dex */
public final class C9454x7 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ C3328T2 f39922m;

    /* renamed from: n */
    public final /* synthetic */ long f39923n;

    public C9454x7(C3328T2 c3328t2, long j8) {
        this.f39922m = c3328t2;
        this.f39923n = j8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare = this.f39922m.compare(obj, obj2);
        if (compare != 0) {
            return compare;
        }
        long j8 = this.f39923n;
        return AbstractC12295c.m19535l(Double.valueOf(C9005B1.m15098d(j8, (JSONObject) obj)), Double.valueOf(C9005B1.m15098d(j8, (JSONObject) obj2)));
    }
}
