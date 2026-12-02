package p304j$.time.chrono;

import p304j$.time.temporal.EnumC8476a;

/* renamed from: j$.time.chrono.A */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC8390A {

    /* renamed from: a */
    public static final /* synthetic */ int[] f36097a;

    static {
        int[] iArr = new int[EnumC8476a.values().length];
        f36097a = iArr;
        try {
            iArr[EnumC8476a.DAY_OF_MONTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f36097a[EnumC8476a.DAY_OF_YEAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f36097a[EnumC8476a.ALIGNED_WEEK_OF_MONTH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f36097a[EnumC8476a.YEAR_OF_ERA.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f36097a[EnumC8476a.PROLEPTIC_MONTH.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f36097a[EnumC8476a.YEAR.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f36097a[EnumC8476a.ERA.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
