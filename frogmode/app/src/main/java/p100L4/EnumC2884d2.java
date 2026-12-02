package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.d2 */
/* loaded from: classes.dex */
public final class EnumC2884d2 {

    /* renamed from: p */
    public static final C2792A f10362p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC2884d2[] f10363q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f10364r;

    /* renamed from: m */
    public final String f10365m;

    /* renamed from: n */
    public final String f10366n;

    /* renamed from: o */
    public final String f10367o;

    static {
        EnumC2884d2[] enumC2884d2Arr = {new EnumC2884d2("ARABIC", 0, "ara", "Arabic", "AR"), new EnumC2884d2("BENGALI", 1, "ben", "Bengali", "BN"), new EnumC2884d2("CHINESE", 2, "zho", "Chinese", "ZH"), new EnumC2884d2("DUTCH", 3, "nld", "Dutch", "NL"), new EnumC2884d2("ENGLISH", 4, "eng", "English", "EN"), new EnumC2884d2("FRENCH", 5, "fra", "French", "FR"), new EnumC2884d2("GERMAN", 6, "deu", "German", "DE"), new EnumC2884d2("HINDI", 7, "hin", "Hindi", "HI"), new EnumC2884d2("INDONESIAN", 8, "ind", "Indonesian", "ID"), new EnumC2884d2("ITALIAN", 9, "ita", "Italian", "IT"), new EnumC2884d2("JAPANESE", 10, "jpn", "Japanese", "JA"), new EnumC2884d2("KANNADA", 11, "kan", "Kannada", "KN"), new EnumC2884d2("KOREAN", 12, "kor", "Korean", "KO"), new EnumC2884d2("MALAYALAM", 13, "mal", "Malayalam", "ML"), new EnumC2884d2("MARATHI", 14, "mar", "Marathi", "MR"), new EnumC2884d2("PERSIAN", 15, "fas", "Persian", "FA"), new EnumC2884d2("POLISH", 16, "pol", "Polish", "PL"), new EnumC2884d2("PORTUGUESE", 17, "por", "Portuguese", "PT"), new EnumC2884d2("RUSSIAN", 18, "rus", "Russian", "RU"), new EnumC2884d2("SPANISH", 19, "spa", "Spanish", "ES"), new EnumC2884d2("TAGALOG", 20, "tgl", "Tagalog", "TL"), new EnumC2884d2("TAMIL", 21, "tam", "Tamil", "TA"), new EnumC2884d2("TELUGU", 22, "tel", "Telugu", "TE"), new EnumC2884d2("THAI", 23, "tha", "Thai", "TH"), new EnumC2884d2("TURKISH", 24, "tur", "Turkish", "TR"), new EnumC2884d2("UKRAINIAN", 25, "ukr", "Ukrainian", "UK"), new EnumC2884d2("VIETNAMESE", 26, "vie", "Vietnamese", "VI")};
        f10363q = enumC2884d2Arr;
        f10364r = AbstractC12295c.m19540q(enumC2884d2Arr);
        f10362p = new C2792A(3);
    }

    public EnumC2884d2(String str, int i8, String str2, String str3, String str4) {
        this.f10365m = str2;
        this.f10366n = str3;
        this.f10367o = str4;
    }

    public static EnumC2884d2 valueOf(String str) {
        return (EnumC2884d2) Enum.valueOf(EnumC2884d2.class, str);
    }

    public static EnumC2884d2[] values() {
        return (EnumC2884d2[]) f10363q.clone();
    }
}
