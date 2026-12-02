package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.C */
/* loaded from: classes.dex */
public final class EnumC2798C {

    /* renamed from: p */
    public static final C2792A f9877p;

    /* renamed from: q */
    public static final EnumC2798C f9878q;

    /* renamed from: r */
    public static final EnumC2798C f9879r;

    /* renamed from: s */
    public static final EnumC2798C f9880s;

    /* renamed from: t */
    public static final EnumC2798C f9881t;

    /* renamed from: u */
    public static final EnumC2798C f9882u;

    /* renamed from: v */
    public static final /* synthetic */ EnumC2798C[] f9883v;

    /* renamed from: w */
    public static final /* synthetic */ C3208b f9884w;

    /* renamed from: m */
    public final String f9885m;

    /* renamed from: n */
    public final String f9886n;

    /* renamed from: o */
    public final String f9887o;

    static {
        EnumC2798C enumC2798C = new EnumC2798C("AUTOMATIC", 0, "", "Automatic", "");
        f9878q = enumC2798C;
        EnumC2798C enumC2798C2 = new EnumC2798C("JAPANESE", 1, "jpn", "Japanese", "ja");
        f9879r = enumC2798C2;
        EnumC2798C enumC2798C3 = new EnumC2798C("ENGLISH", 2, "eng", "English", "en");
        f9880s = enumC2798C3;
        EnumC2798C enumC2798C4 = new EnumC2798C("HINDI", 3, "hin", "Hindi", "hi");
        EnumC2798C enumC2798C5 = new EnumC2798C("TAMIL", 4, "tam", "Tamil", "ta");
        EnumC2798C enumC2798C6 = new EnumC2798C("TELUGU", 5, "tel", "Telugu", "te");
        EnumC2798C enumC2798C7 = new EnumC2798C("BENGALI", 6, "ben", "Bengali", "bn");
        EnumC2798C enumC2798C8 = new EnumC2798C("MALAYALAM", 7, "mal", "Malayalam", "ml");
        EnumC2798C enumC2798C9 = new EnumC2798C("KANNADA", 8, "kan", "Kannada", "kn");
        EnumC2798C enumC2798C10 = new EnumC2798C("MARATHI", 9, "mar", "Marathi", "mr");
        EnumC2798C enumC2798C11 = new EnumC2798C("KOREAN", 10, "kor", "Korean", "ko");
        f9881t = enumC2798C11;
        EnumC2798C enumC2798C12 = new EnumC2798C("CHINESE", 11, "zho", "Chinese", "zh");
        f9882u = enumC2798C12;
        EnumC2798C[] enumC2798CArr = {enumC2798C, enumC2798C2, enumC2798C3, enumC2798C4, enumC2798C5, enumC2798C6, enumC2798C7, enumC2798C8, enumC2798C9, enumC2798C10, enumC2798C11, enumC2798C12, new EnumC2798C("SPANISH", 12, "spa", "Spanish", "es"), new EnumC2798C("PORTUGUESE", 13, "por", "Portuguese", "pt"), new EnumC2798C("ARABIC", 14, "ara", "Arabic", "ar"), new EnumC2798C("FRENCH", 15, "fra", "French", "fr"), new EnumC2798C("GERMAN", 16, "deu", "German", "de")};
        f9883v = enumC2798CArr;
        f9884w = AbstractC12295c.m19540q(enumC2798CArr);
        f9877p = new C2792A(1);
    }

    public EnumC2798C(String str, int i8, String str2, String str3, String str4) {
        this.f9885m = str2;
        this.f9886n = str3;
        this.f9887o = str4;
    }

    public static EnumC2798C valueOf(String str) {
        return (EnumC2798C) Enum.valueOf(EnumC2798C.class, str);
    }

    public static EnumC2798C[] values() {
        return (EnumC2798C[]) f9883v.clone();
    }
}
