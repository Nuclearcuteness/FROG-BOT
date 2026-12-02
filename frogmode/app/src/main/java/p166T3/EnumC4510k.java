package p166T3;

import java.util.concurrent.Executor;
import p195W6.AbstractC5444k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: T3.k */
/* loaded from: classes.dex */
public final class EnumC4510k implements Executor {

    /* renamed from: m */
    public static final EnumC4510k f17455m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC4510k[] f17456n;

    static {
        EnumC4510k enumC4510k = new EnumC4510k("INSTANCE", 0);
        f17455m = enumC4510k;
        f17456n = new EnumC4510k[]{enumC4510k};
    }

    public static EnumC4510k valueOf(String str) {
        return (EnumC4510k) Enum.valueOf(EnumC4510k.class, str);
    }

    public static EnumC4510k[] values() {
        return (EnumC4510k[]) f17456n.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC5444k.m9028h(runnable, "command");
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
