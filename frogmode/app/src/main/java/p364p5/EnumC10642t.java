package p364p5;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: p5.t */
/* loaded from: classes3.dex */
public final class EnumC10642t {

    /* renamed from: m */
    public static final SparseArray f45369m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC10642t[] f45370n;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC10642t EF5;

    static {
        EnumC10642t enumC10642t = new EnumC10642t("UNKNOWN_MOBILE_SUBTYPE", 0);
        EnumC10642t enumC10642t2 = new EnumC10642t("GPRS", 1);
        EnumC10642t enumC10642t3 = new EnumC10642t("EDGE", 2);
        EnumC10642t enumC10642t4 = new EnumC10642t("UMTS", 3);
        EnumC10642t enumC10642t5 = new EnumC10642t("CDMA", 4);
        EnumC10642t enumC10642t6 = new EnumC10642t("EVDO_0", 5);
        EnumC10642t enumC10642t7 = new EnumC10642t("EVDO_A", 6);
        EnumC10642t enumC10642t8 = new EnumC10642t("RTT", 7);
        EnumC10642t enumC10642t9 = new EnumC10642t("HSDPA", 8);
        EnumC10642t enumC10642t10 = new EnumC10642t("HSUPA", 9);
        EnumC10642t enumC10642t11 = new EnumC10642t("HSPA", 10);
        EnumC10642t enumC10642t12 = new EnumC10642t("IDEN", 11);
        EnumC10642t enumC10642t13 = new EnumC10642t("EVDO_B", 12);
        EnumC10642t enumC10642t14 = new EnumC10642t("LTE", 13);
        EnumC10642t enumC10642t15 = new EnumC10642t("EHRPD", 14);
        EnumC10642t enumC10642t16 = new EnumC10642t("HSPAP", 15);
        EnumC10642t enumC10642t17 = new EnumC10642t("GSM", 16);
        EnumC10642t enumC10642t18 = new EnumC10642t("TD_SCDMA", 17);
        EnumC10642t enumC10642t19 = new EnumC10642t("IWLAN", 18);
        EnumC10642t enumC10642t20 = new EnumC10642t("LTE_CA", 19);
        f45370n = new EnumC10642t[]{enumC10642t, enumC10642t2, enumC10642t3, enumC10642t4, enumC10642t5, enumC10642t6, enumC10642t7, enumC10642t8, enumC10642t9, enumC10642t10, enumC10642t11, enumC10642t12, enumC10642t13, enumC10642t14, enumC10642t15, enumC10642t16, enumC10642t17, enumC10642t18, enumC10642t19, enumC10642t20, new EnumC10642t("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        f45369m = sparseArray;
        sparseArray.put(0, enumC10642t);
        sparseArray.put(1, enumC10642t2);
        sparseArray.put(2, enumC10642t3);
        sparseArray.put(3, enumC10642t4);
        sparseArray.put(4, enumC10642t5);
        sparseArray.put(5, enumC10642t6);
        sparseArray.put(6, enumC10642t7);
        sparseArray.put(7, enumC10642t8);
        sparseArray.put(8, enumC10642t9);
        sparseArray.put(9, enumC10642t10);
        sparseArray.put(10, enumC10642t11);
        sparseArray.put(11, enumC10642t12);
        sparseArray.put(12, enumC10642t13);
        sparseArray.put(13, enumC10642t14);
        sparseArray.put(14, enumC10642t15);
        sparseArray.put(15, enumC10642t16);
        sparseArray.put(16, enumC10642t17);
        sparseArray.put(17, enumC10642t18);
        sparseArray.put(18, enumC10642t19);
        sparseArray.put(19, enumC10642t20);
    }

    public static EnumC10642t valueOf(String str) {
        return (EnumC10642t) Enum.valueOf(EnumC10642t.class, str);
    }

    public static EnumC10642t[] values() {
        return (EnumC10642t[]) f45370n.clone();
    }
}
