package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.o */
/* loaded from: classes.dex */
public final class EnumC6222o {
    private static final /* synthetic */ EnumC6222o[] $VALUES;
    public static final C6220m Companion;
    public static final EnumC6222o ON_ANY;
    public static final EnumC6222o ON_CREATE;
    public static final EnumC6222o ON_DESTROY;
    public static final EnumC6222o ON_PAUSE;
    public static final EnumC6222o ON_RESUME;
    public static final EnumC6222o ON_START;
    public static final EnumC6222o ON_STOP;

    static {
        EnumC6222o enumC6222o = new EnumC6222o("ON_CREATE", 0);
        ON_CREATE = enumC6222o;
        EnumC6222o enumC6222o2 = new EnumC6222o("ON_START", 1);
        ON_START = enumC6222o2;
        EnumC6222o enumC6222o3 = new EnumC6222o("ON_RESUME", 2);
        ON_RESUME = enumC6222o3;
        EnumC6222o enumC6222o4 = new EnumC6222o("ON_PAUSE", 3);
        ON_PAUSE = enumC6222o4;
        EnumC6222o enumC6222o5 = new EnumC6222o("ON_STOP", 4);
        ON_STOP = enumC6222o5;
        EnumC6222o enumC6222o6 = new EnumC6222o("ON_DESTROY", 5);
        ON_DESTROY = enumC6222o6;
        EnumC6222o enumC6222o7 = new EnumC6222o("ON_ANY", 6);
        ON_ANY = enumC6222o7;
        $VALUES = new EnumC6222o[]{enumC6222o, enumC6222o2, enumC6222o3, enumC6222o4, enumC6222o5, enumC6222o6, enumC6222o7};
        Companion = new C6220m();
    }

    public static EnumC6222o valueOf(String str) {
        return (EnumC6222o) Enum.valueOf(EnumC6222o.class, str);
    }

    public static EnumC6222o[] values() {
        return (EnumC6222o[]) $VALUES.clone();
    }

    /* renamed from: a */
    public final EnumC6223p m10599a() {
        switch (AbstractC6221n.f24875a[ordinal()]) {
            case 1:
            case 2:
                return EnumC6223p.f24878o;
            case 3:
            case 4:
                return EnumC6223p.f24879p;
            case 5:
                return EnumC6223p.f24880q;
            case 6:
                return EnumC6223p.f24876m;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
