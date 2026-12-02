package p304j$.time.chrono;

import p304j$.time.temporal.EnumC8476a;

/* renamed from: j$.time.chrono.E */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC8394E {

    /* renamed from: a */
    public static final /* synthetic */ int[] f36102a;

    static {
        int[] iArr = new int[EnumC8476a.values().length];
        f36102a = iArr;
        try {
            iArr[EnumC8476a.PROLEPTIC_MONTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f36102a[EnumC8476a.YEAR_OF_ERA.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f36102a[EnumC8476a.YEAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
