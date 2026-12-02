package p100L4;

import p101L5.C2967i;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.e2 */
/* loaded from: classes3.dex */
public final class EnumC2888e2 {

    /* renamed from: o */
    public static final C2967i f10377o;

    /* renamed from: p */
    public static final EnumC2888e2 f10378p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC2888e2[] f10379q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f10380r;

    /* renamed from: m */
    public final String f10381m;

    /* renamed from: n */
    public final String f10382n;

    static {
        EnumC2888e2 enumC2888e2 = new EnumC2888e2(0, "FOLLOW_DEVICE", "", "Follow device");
        f10378p = enumC2888e2;
        EnumC2888e2[] enumC2888e2Arr = {enumC2888e2, new EnumC2888e2(1, "ARABIC", "ar", "Arabic"), new EnumC2888e2(2, "ENGLISH", "en", "English"), new EnumC2888e2(3, "SPANISH", "es", "Spanish"), new EnumC2888e2(4, "PORTUGUESE", "pt", "Portuguese"), new EnumC2888e2(5, "FRENCH", "fr", "French"), new EnumC2888e2(6, "GERMAN", "de", "German"), new EnumC2888e2(7, "ITALIAN", "it", "Italian"), new EnumC2888e2(8, "TURKISH", "tr", "Turkish"), new EnumC2888e2(9, "RUSSIAN", "ru", "Russian"), new EnumC2888e2(10, "POLISH", "pl", "Polish"), new EnumC2888e2(11, "INDONESIAN", "id", "Indonesian"), new EnumC2888e2(12, "HINDI", "hi", "Hindi"), new EnumC2888e2(13, "CHINESE", "zh", "Chinese"), new EnumC2888e2(14, "KOREAN", "ko", "Korean"), new EnumC2888e2(15, "JAPANESE", "ja", "Japanese")};
        f10379q = enumC2888e2Arr;
        f10380r = AbstractC12295c.m19540q(enumC2888e2Arr);
        f10377o = new C2967i(24);
    }

    public EnumC2888e2(int i8, String str, String str2, String str3) {
        this.f10381m = str2;
        this.f10382n = str3;
    }

    /* renamed from: a */
    public static C3208b m5202a() {
        return f10380r;
    }

    public static EnumC2888e2 valueOf(String str) {
        return (EnumC2888e2) Enum.valueOf(EnumC2888e2.class, str);
    }

    public static EnumC2888e2[] values() {
        return (EnumC2888e2[]) f10379q.clone();
    }
}
