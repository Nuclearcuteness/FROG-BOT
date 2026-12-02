package p039E4;

import com.anilili.data.model.WatchedFilter;

/* renamed from: E4.l0 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0846l0 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f3023a;

    static {
        int[] iArr = new int[WatchedFilter.values().length];
        try {
            iArr[WatchedFilter.OFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WatchedFilter.COMPLETED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[WatchedFilter.STARTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f3023a = iArr;
    }
}
