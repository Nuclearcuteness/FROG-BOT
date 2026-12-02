package p125O4;

import java.util.Comparator;
import org.json.JSONObject;
import p320k5.C9005B1;
import p442z0.AbstractC12295c;

/* renamed from: O4.T2 */
/* loaded from: classes3.dex */
public final class C3328T2 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f11966m;

    /* renamed from: n */
    public final /* synthetic */ long f11967n;

    public /* synthetic */ C3328T2(int i8, long j8) {
        this.f11966m = i8;
        this.f11967n = j8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11966m) {
            case 0:
                long j8 = ((C3324S2) obj).f11959a;
                long j9 = this.f11967n;
                return AbstractC12295c.m19535l(Long.valueOf(Math.abs(j8 - j9)), Long.valueOf(Math.abs(((C3324S2) obj2).f11959a - j9)));
            default:
                JSONObject jSONObject = (JSONObject) obj;
                long j10 = this.f11967n;
                boolean z8 = true;
                Boolean valueOf = Boolean.valueOf(!C9005B1.m15099e(j10, jSONObject) || C9005B1.m15100f(jSONObject, "syncedLyrics").length() == 0);
                JSONObject jSONObject2 = (JSONObject) obj2;
                if (C9005B1.m15099e(j10, jSONObject2) && C9005B1.m15100f(jSONObject2, "syncedLyrics").length() != 0) {
                    z8 = false;
                }
                return AbstractC12295c.m19535l(valueOf, Boolean.valueOf(z8));
        }
    }
}
