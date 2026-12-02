package p423w7;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: w7.b */
/* loaded from: classes3.dex */
public final class EnumC11845b {

    /* renamed from: m */
    public static final /* synthetic */ EnumC11845b[] f50141m;

    static {
        EnumC11845b[] enumC11845bArr = {new EnumC11845b("WHITESPACE_SEPARATED", 0), new EnumC11845b("ARRAY_WRAPPED", 1), new EnumC11845b("AUTO_DETECT", 2)};
        f50141m = enumC11845bArr;
        AbstractC12295c.m19540q(enumC11845bArr);
    }

    public static EnumC11845b valueOf(String str) {
        return (EnumC11845b) Enum.valueOf(EnumC11845b.class, str);
    }

    public static EnumC11845b[] values() {
        return (EnumC11845b[]) f50141m.clone();
    }
}
