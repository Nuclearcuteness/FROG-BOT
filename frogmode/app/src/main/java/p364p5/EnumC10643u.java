package p364p5;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: p5.u */
/* loaded from: classes3.dex */
public final class EnumC10643u {

    /* renamed from: m */
    public static final SparseArray f45371m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC10643u[] f45372n;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC10643u EF3;

    static {
        EnumC10643u enumC10643u = new EnumC10643u("MOBILE", 0);
        EnumC10643u enumC10643u2 = new EnumC10643u("WIFI", 1);
        EnumC10643u enumC10643u3 = new EnumC10643u("MOBILE_MMS", 2);
        EnumC10643u enumC10643u4 = new EnumC10643u("MOBILE_SUPL", 3);
        EnumC10643u enumC10643u5 = new EnumC10643u("MOBILE_DUN", 4);
        EnumC10643u enumC10643u6 = new EnumC10643u("MOBILE_HIPRI", 5);
        EnumC10643u enumC10643u7 = new EnumC10643u("WIMAX", 6);
        EnumC10643u enumC10643u8 = new EnumC10643u("BLUETOOTH", 7);
        EnumC10643u enumC10643u9 = new EnumC10643u("DUMMY", 8);
        EnumC10643u enumC10643u10 = new EnumC10643u("ETHERNET", 9);
        EnumC10643u enumC10643u11 = new EnumC10643u("MOBILE_FOTA", 10);
        EnumC10643u enumC10643u12 = new EnumC10643u("MOBILE_IMS", 11);
        EnumC10643u enumC10643u13 = new EnumC10643u("MOBILE_CBS", 12);
        EnumC10643u enumC10643u14 = new EnumC10643u("WIFI_P2P", 13);
        EnumC10643u enumC10643u15 = new EnumC10643u("MOBILE_IA", 14);
        EnumC10643u enumC10643u16 = new EnumC10643u("MOBILE_EMERGENCY", 15);
        EnumC10643u enumC10643u17 = new EnumC10643u("PROXY", 16);
        EnumC10643u enumC10643u18 = new EnumC10643u("VPN", 17);
        EnumC10643u enumC10643u19 = new EnumC10643u("NONE", 18);
        f45372n = new EnumC10643u[]{enumC10643u, enumC10643u2, enumC10643u3, enumC10643u4, enumC10643u5, enumC10643u6, enumC10643u7, enumC10643u8, enumC10643u9, enumC10643u10, enumC10643u11, enumC10643u12, enumC10643u13, enumC10643u14, enumC10643u15, enumC10643u16, enumC10643u17, enumC10643u18, enumC10643u19};
        SparseArray sparseArray = new SparseArray();
        f45371m = sparseArray;
        sparseArray.put(0, enumC10643u);
        sparseArray.put(1, enumC10643u2);
        sparseArray.put(2, enumC10643u3);
        sparseArray.put(3, enumC10643u4);
        sparseArray.put(4, enumC10643u5);
        sparseArray.put(5, enumC10643u6);
        sparseArray.put(6, enumC10643u7);
        sparseArray.put(7, enumC10643u8);
        sparseArray.put(8, enumC10643u9);
        sparseArray.put(9, enumC10643u10);
        sparseArray.put(10, enumC10643u11);
        sparseArray.put(11, enumC10643u12);
        sparseArray.put(12, enumC10643u13);
        sparseArray.put(13, enumC10643u14);
        sparseArray.put(14, enumC10643u15);
        sparseArray.put(15, enumC10643u16);
        sparseArray.put(16, enumC10643u17);
        sparseArray.put(17, enumC10643u18);
        sparseArray.put(-1, enumC10643u19);
    }

    public static EnumC10643u valueOf(String str) {
        return (EnumC10643u) Enum.valueOf(EnumC10643u.class, str);
    }

    public static EnumC10643u[] values() {
        return (EnumC10643u[]) f45372n.clone();
    }
}
