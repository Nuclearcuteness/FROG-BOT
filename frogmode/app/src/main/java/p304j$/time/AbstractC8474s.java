package p304j$.time;

import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;

/* renamed from: j$.time.s */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC8474s {

    /* renamed from: a */
    public static final /* synthetic */ int[] f36298a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f36299b;

    static {
        int[] iArr = new int[ChronoUnit.values().length];
        f36299b = iArr;
        try {
            iArr[ChronoUnit.MONTHS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f36299b[ChronoUnit.YEARS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f36299b[ChronoUnit.DECADES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f36299b[ChronoUnit.CENTURIES.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f36299b[ChronoUnit.MILLENNIA.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f36299b[ChronoUnit.ERAS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr2 = new int[EnumC8476a.values().length];
        f36298a = iArr2;
        try {
            iArr2[EnumC8476a.MONTH_OF_YEAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f36298a[EnumC8476a.PROLEPTIC_MONTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f36298a[EnumC8476a.YEAR_OF_ERA.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f36298a[EnumC8476a.YEAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f36298a[EnumC8476a.ERA.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
