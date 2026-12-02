package p320k5;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k5.U2 */
/* loaded from: classes3.dex */
public final class EnumC9176U2 {

    /* renamed from: n */
    public static final EnumC9176U2 f38596n;

    /* renamed from: o */
    public static final EnumC9176U2 f38597o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC9176U2[] f38598p;

    /* renamed from: q */
    public static final /* synthetic */ C3208b f38599q;

    /* renamed from: m */
    public final String f38600m;

    static {
        EnumC9176U2 enumC9176U2 = new EnumC9176U2("JELLYFIN", 0, "Jellyfin");
        f38596n = enumC9176U2;
        EnumC9176U2 enumC9176U22 = new EnumC9176U2("EMBY", 1, "Emby");
        EnumC9176U2 enumC9176U23 = new EnumC9176U2("PLEX", 2, "Plex");
        f38597o = enumC9176U23;
        EnumC9176U2[] enumC9176U2Arr = {enumC9176U2, enumC9176U22, enumC9176U23};
        f38598p = enumC9176U2Arr;
        f38599q = AbstractC12295c.m19540q(enumC9176U2Arr);
    }

    public EnumC9176U2(String str, int i8, String str2) {
        this.f38600m = str2;
    }

    public static EnumC9176U2 valueOf(String str) {
        return (EnumC9176U2) Enum.valueOf(EnumC9176U2.class, str);
    }

    public static EnumC9176U2[] values() {
        return (EnumC9176U2[]) f38598p.clone();
    }
}
