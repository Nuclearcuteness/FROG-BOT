package p125O4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.g */
/* loaded from: classes3.dex */
public final class EnumC3383g {

    /* renamed from: n */
    public static final EnumC3383g f12217n;

    /* renamed from: o */
    public static final EnumC3383g f12218o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC3383g[] f12219p;

    /* renamed from: m */
    public final String f12220m;

    static {
        EnumC3383g enumC3383g = new EnumC3383g("DECODED", 0, "decoded on this device");
        f12217n = enumC3383g;
        EnumC3383g enumC3383g2 = new EnumC3383g("PASSTHROUGH", 1, "passed through to your receiver");
        f12218o = enumC3383g2;
        EnumC3383g[] enumC3383gArr = {enumC3383g, enumC3383g2};
        f12219p = enumC3383gArr;
        AbstractC12295c.m19540q(enumC3383gArr);
    }

    public EnumC3383g(String str, int i8, String str2) {
        this.f12220m = str2;
    }

    public static EnumC3383g valueOf(String str) {
        return (EnumC3383g) Enum.valueOf(EnumC3383g.class, str);
    }

    public static EnumC3383g[] values() {
        return (EnumC3383g[]) f12219p.clone();
    }
}
