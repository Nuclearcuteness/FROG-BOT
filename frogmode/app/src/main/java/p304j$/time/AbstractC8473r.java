package p304j$.time;

import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;

/* renamed from: j$.time.r */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC8473r {

    /* renamed from: a */
    public static final /* synthetic */ int[] f36296a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f36297b;

    static {
        int[] iArr = new int[ChronoUnit.values().length];
        f36297b = iArr;
        try {
            iArr[ChronoUnit.YEARS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f36297b[ChronoUnit.DECADES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f36297b[ChronoUnit.CENTURIES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f36297b[ChronoUnit.MILLENNIA.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f36297b[ChronoUnit.ERAS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[EnumC8476a.values().length];
        f36296a = iArr2;
        try {
            iArr2[EnumC8476a.YEAR_OF_ERA.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f36296a[EnumC8476a.YEAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f36296a[EnumC8476a.ERA.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
    }
}
