package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.D */
/* loaded from: classes.dex */
public final class EnumC2801D {

    /* renamed from: o */
    public static final C2792A f9892o;

    /* renamed from: p */
    public static final EnumC2801D f9893p;

    /* renamed from: q */
    public static final EnumC2801D f9894q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC2801D[] f9895r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f9896s;

    /* renamed from: m */
    public final String f9897m;

    /* renamed from: n */
    public final String f9898n;

    static {
        EnumC2801D enumC2801D = new EnumC2801D(0, "AUTOMATIC", "", "Automatic");
        f9893p = enumC2801D;
        EnumC2801D enumC2801D2 = new EnumC2801D(1, "ENGLISH", "eng", "English");
        f9894q = enumC2801D2;
        EnumC2801D[] enumC2801DArr = {enumC2801D, enumC2801D2, new EnumC2801D(2, "JAPANESE", "jpn", "Japanese"), new EnumC2801D(3, "SPANISH", "spa", "Spanish"), new EnumC2801D(4, "PORTUGUESE", "por", "Portuguese"), new EnumC2801D(5, "ARABIC", "ara", "Arabic"), new EnumC2801D(6, "FRENCH", "fra", "French"), new EnumC2801D(7, "GERMAN", "deu", "German"), new EnumC2801D(8, "ITALIAN", "ita", "Italian"), new EnumC2801D(9, "TURKISH", "tur", "Turkish"), new EnumC2801D(10, "RUSSIAN", "rus", "Russian"), new EnumC2801D(11, "POLISH", "pol", "Polish"), new EnumC2801D(12, "INDONESIAN", "ind", "Indonesian"), new EnumC2801D(13, "HINDI", "hin", "Hindi"), new EnumC2801D(14, "CHINESE", "zho", "Chinese"), new EnumC2801D(15, "KOREAN", "kor", "Korean")};
        f9895r = enumC2801DArr;
        f9896s = AbstractC12295c.m19540q(enumC2801DArr);
        f9892o = new C2792A(2);
    }

    public EnumC2801D(int i8, String str, String str2, String str3) {
        this.f9897m = str2;
        this.f9898n = str3;
    }

    public static EnumC2801D valueOf(String str) {
        return (EnumC2801D) Enum.valueOf(EnumC2801D.class, str);
    }

    public static EnumC2801D[] values() {
        return (EnumC2801D[]) f9895r.clone();
    }
}
