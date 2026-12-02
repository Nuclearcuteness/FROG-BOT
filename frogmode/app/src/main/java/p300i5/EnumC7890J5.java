package p300i5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.J5 */
/* loaded from: classes3.dex */
public final class EnumC7890J5 {

    /* renamed from: n */
    public static final EnumC7890J5 f32539n;

    /* renamed from: o */
    public static final EnumC7890J5 f32540o;

    /* renamed from: p */
    public static final EnumC7890J5 f32541p;

    /* renamed from: q */
    public static final EnumC7890J5 f32542q;

    /* renamed from: r */
    public static final EnumC7890J5 f32543r;

    /* renamed from: s */
    public static final EnumC7890J5 f32544s;

    /* renamed from: t */
    public static final /* synthetic */ EnumC7890J5[] f32545t;

    /* renamed from: m */
    public final String f32546m;

    static {
        EnumC7890J5 enumC7890J5 = new EnumC7890J5("PROVIDER", 0, "Skip timing supplied by this server");
        f32539n = enumC7890J5;
        EnumC7890J5 enumC7890J52 = new EnumC7890J5("WAITING_FOR_DURATION", 1, "Skip timing will be checked when playback starts");
        f32540o = enumC7890J52;
        EnumC7890J5 enumC7890J53 = new EnumC7890J5("CHECKING", 2, "Checking skip timing for this video…");
        f32541p = enumC7890J53;
        EnumC7890J5 enumC7890J54 = new EnumC7890J5("ANISKIP", 3, "Skip timing matched by AniSkip");
        f32542q = enumC7890J54;
        EnumC7890J5 enumC7890J55 = new EnumC7890J5("UNAVAILABLE", 4, "Skip timing is unavailable for this episode");
        f32543r = enumC7890J55;
        EnumC7890J5 enumC7890J56 = new EnumC7890J5("SERVICE_ERROR", 5, "Skip timing service is temporarily unavailable");
        f32544s = enumC7890J56;
        EnumC7890J5[] enumC7890J5Arr = {enumC7890J5, enumC7890J52, enumC7890J53, enumC7890J54, enumC7890J55, enumC7890J56};
        f32545t = enumC7890J5Arr;
        AbstractC12295c.m19540q(enumC7890J5Arr);
    }

    public EnumC7890J5(String str, int i8, String str2) {
        this.f32546m = str2;
    }

    public static EnumC7890J5 valueOf(String str) {
        return (EnumC7890J5) Enum.valueOf(EnumC7890J5.class, str);
    }

    public static EnumC7890J5[] values() {
        return (EnumC7890J5[]) f32545t.clone();
    }
}
