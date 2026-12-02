package p161S6;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: S6.b */
/* loaded from: classes3.dex */
public final class EnumC4210b {

    /* renamed from: m */
    public static final /* synthetic */ EnumC4210b[] f15788m;

    static {
        EnumC4210b[] enumC4210bArr = {new EnumC4210b("PRESENT", 0), new EnumC4210b("ABSENT", 1), new EnumC4210b("PRESENT_OPTIONAL", 2), new EnumC4210b("ABSENT_OPTIONAL", 3)};
        f15788m = enumC4210bArr;
        AbstractC12295c.m19540q(enumC4210bArr);
    }

    public static EnumC4210b valueOf(String str) {
        return (EnumC4210b) Enum.valueOf(EnumC4210b.class, str);
    }

    public static EnumC4210b[] values() {
        return (EnumC4210b[]) f15788m.clone();
    }
}
