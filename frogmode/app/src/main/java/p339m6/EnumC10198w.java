package p339m6;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: m6.w */
/* loaded from: classes3.dex */
public final class EnumC10198w implements Executor {

    /* renamed from: m */
    public static final EnumC10198w f43564m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC10198w[] f43565n;

    static {
        EnumC10198w enumC10198w = new EnumC10198w("INSTANCE", 0);
        f43564m = enumC10198w;
        f43565n = new EnumC10198w[]{enumC10198w};
    }

    public static EnumC10198w valueOf(String str) {
        return (EnumC10198w) Enum.valueOf(EnumC10198w.class, str);
    }

    public static EnumC10198w[] values() {
        return (EnumC10198w[]) f43565n.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
