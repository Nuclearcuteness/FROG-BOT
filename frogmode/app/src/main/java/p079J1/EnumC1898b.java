package p079J1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: J1.b */
/* loaded from: classes3.dex */
public final class EnumC1898b {

    /* renamed from: m */
    public static final EnumC1898b f6851m;

    /* renamed from: n */
    public static final EnumC1898b f6852n;

    /* renamed from: o */
    public static final EnumC1898b f6853o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC1898b[] f6854p;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1898b EF9;

    static {
        EnumC1898b enumC1898b = new EnumC1898b("PENALTY_LOG", 0);
        EnumC1898b enumC1898b2 = new EnumC1898b("PENALTY_DEATH", 1);
        EnumC1898b enumC1898b3 = new EnumC1898b("DETECT_FRAGMENT_REUSE", 2);
        f6851m = enumC1898b3;
        EnumC1898b enumC1898b4 = new EnumC1898b("DETECT_FRAGMENT_TAG_USAGE", 3);
        f6852n = enumC1898b4;
        EnumC1898b enumC1898b5 = new EnumC1898b("DETECT_WRONG_NESTED_HIERARCHY", 4);
        EnumC1898b enumC1898b6 = new EnumC1898b("DETECT_RETAIN_INSTANCE_USAGE", 5);
        EnumC1898b enumC1898b7 = new EnumC1898b("DETECT_SET_USER_VISIBLE_HINT", 6);
        EnumC1898b enumC1898b8 = new EnumC1898b("DETECT_TARGET_FRAGMENT_USAGE", 7);
        EnumC1898b enumC1898b9 = new EnumC1898b("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
        f6853o = enumC1898b9;
        f6854p = new EnumC1898b[]{enumC1898b, enumC1898b2, enumC1898b3, enumC1898b4, enumC1898b5, enumC1898b6, enumC1898b7, enumC1898b8, enumC1898b9};
    }

    public static EnumC1898b valueOf(String str) {
        return (EnumC1898b) Enum.valueOf(EnumC1898b.class, str);
    }

    public static EnumC1898b[] values() {
        return (EnumC1898b[]) f6854p.clone();
    }
}
