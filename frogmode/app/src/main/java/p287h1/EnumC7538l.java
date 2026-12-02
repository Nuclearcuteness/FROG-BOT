package p287h1;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: h1.l */
/* loaded from: classes3.dex */
public final class EnumC7538l implements Executor {

    /* renamed from: m */
    public static final EnumC7538l f31027m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC7538l[] f31028n;

    static {
        EnumC7538l enumC7538l = new EnumC7538l("INSTANCE", 0);
        f31027m = enumC7538l;
        f31028n = new EnumC7538l[]{enumC7538l};
    }

    public static EnumC7538l valueOf(String str) {
        return (EnumC7538l) Enum.valueOf(EnumC7538l.class, str);
    }

    public static EnumC7538l[] values() {
        return (EnumC7538l[]) f31028n.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
