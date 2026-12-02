package p188W;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: W.q0 */
/* loaded from: classes.dex */
public final class EnumC5156q0 {

    /* renamed from: m */
    public static final EnumC5156q0 f20767m;

    /* renamed from: n */
    public static final EnumC5156q0 f20768n;

    /* renamed from: o */
    public static final EnumC5156q0 f20769o;

    /* renamed from: p */
    public static final EnumC5156q0 f20770p;

    /* renamed from: q */
    public static final EnumC5156q0 f20771q;

    /* renamed from: r */
    public static final EnumC5156q0 f20772r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC5156q0[] f20773s;

    static {
        EnumC5156q0 enumC5156q0 = new EnumC5156q0("ShutDown", 0);
        f20767m = enumC5156q0;
        EnumC5156q0 enumC5156q02 = new EnumC5156q0("ShuttingDown", 1);
        f20768n = enumC5156q02;
        EnumC5156q0 enumC5156q03 = new EnumC5156q0("Inactive", 2);
        f20769o = enumC5156q03;
        EnumC5156q0 enumC5156q04 = new EnumC5156q0("InactivePendingWork", 3);
        f20770p = enumC5156q04;
        EnumC5156q0 enumC5156q05 = new EnumC5156q0("Idle", 4);
        f20771q = enumC5156q05;
        EnumC5156q0 enumC5156q06 = new EnumC5156q0("PendingWork", 5);
        f20772r = enumC5156q06;
        f20773s = new EnumC5156q0[]{enumC5156q0, enumC5156q02, enumC5156q03, enumC5156q04, enumC5156q05, enumC5156q06};
    }

    public static EnumC5156q0 valueOf(String str) {
        return (EnumC5156q0) Enum.valueOf(EnumC5156q0.class, str);
    }

    public static EnumC5156q0[] values() {
        return (EnumC5156q0[]) f20773s.clone();
    }
}
