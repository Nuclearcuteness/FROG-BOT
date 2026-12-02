package p320k5;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k5.k8 */
/* loaded from: classes3.dex */
public final class EnumC9336k8 {

    /* renamed from: n */
    public static final EnumC9336k8 f39327n;

    /* renamed from: o */
    public static final EnumC9336k8 f39328o;

    /* renamed from: p */
    public static final EnumC9336k8 f39329p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC9336k8[] f39330q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f39331r;

    /* renamed from: m */
    public final String f39332m;

    static {
        EnumC9336k8 enumC9336k8 = new EnumC9336k8("HOME", 0, "Home");
        f39327n = enumC9336k8;
        EnumC9336k8 enumC9336k82 = new EnumC9336k8("SEARCH", 1, "Search");
        f39328o = enumC9336k82;
        EnumC9336k8 enumC9336k83 = new EnumC9336k8("DOWNLOADS", 2, "Downloads");
        EnumC9336k8 enumC9336k84 = new EnumC9336k8("LIST", 3, "My List");
        EnumC9336k8 enumC9336k85 = new EnumC9336k8("SETTINGS", 4, "Settings");
        f39329p = enumC9336k85;
        EnumC9336k8[] enumC9336k8Arr = {enumC9336k8, enumC9336k82, enumC9336k83, enumC9336k84, enumC9336k85};
        f39330q = enumC9336k8Arr;
        f39331r = AbstractC12295c.m19540q(enumC9336k8Arr);
    }

    public EnumC9336k8(String str, int i8, String str2) {
        this.f39332m = str2;
    }

    public static EnumC9336k8 valueOf(String str) {
        return (EnumC9336k8) Enum.valueOf(EnumC9336k8.class, str);
    }

    public static EnumC9336k8[] values() {
        return (EnumC9336k8[]) f39330q.clone();
    }
}
