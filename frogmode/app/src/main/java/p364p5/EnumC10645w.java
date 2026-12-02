package p364p5;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: p5.w */
/* loaded from: classes3.dex */
public final class EnumC10645w {

    /* renamed from: m */
    public static final EnumC10645w f45373m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC10645w[] f45374n;

    static {
        EnumC10645w enumC10645w = new EnumC10645w("DEFAULT", 0);
        f45373m = enumC10645w;
        EnumC10645w enumC10645w2 = new EnumC10645w("UNMETERED_ONLY", 1);
        EnumC10645w enumC10645w3 = new EnumC10645w("UNMETERED_OR_DAILY", 2);
        EnumC10645w enumC10645w4 = new EnumC10645w("FAST_IF_RADIO_AWAKE", 3);
        EnumC10645w enumC10645w5 = new EnumC10645w("NEVER", 4);
        EnumC10645w enumC10645w6 = new EnumC10645w("UNRECOGNIZED", 5);
        f45374n = new EnumC10645w[]{enumC10645w, enumC10645w2, enumC10645w3, enumC10645w4, enumC10645w5, enumC10645w6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, enumC10645w);
        sparseArray.put(1, enumC10645w2);
        sparseArray.put(2, enumC10645w3);
        sparseArray.put(3, enumC10645w4);
        sparseArray.put(4, enumC10645w5);
        sparseArray.put(-1, enumC10645w6);
    }

    public static EnumC10645w valueOf(String str) {
        return (EnumC10645w) Enum.valueOf(EnumC10645w.class, str);
    }

    public static EnumC10645w[] values() {
        return (EnumC10645w[]) f45374n.clone();
    }
}
