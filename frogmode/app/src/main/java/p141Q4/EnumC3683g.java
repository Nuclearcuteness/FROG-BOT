package p141Q4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Q4.g */
/* loaded from: classes.dex */
public final class EnumC3683g {

    /* renamed from: m */
    public static final EnumC3683g f13380m;

    /* renamed from: n */
    public static final EnumC3683g f13381n;

    /* renamed from: o */
    public static final EnumC3683g f13382o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC3683g[] f13383p;

    static {
        EnumC3683g enumC3683g = new EnumC3683g("PHONE", 0);
        f13380m = enumC3683g;
        EnumC3683g enumC3683g2 = new EnumC3683g("TABLET", 1);
        f13381n = enumC3683g2;
        EnumC3683g enumC3683g3 = new EnumC3683g("TV", 2);
        f13382o = enumC3683g3;
        EnumC3683g[] enumC3683gArr = {enumC3683g, enumC3683g2, enumC3683g3};
        f13383p = enumC3683gArr;
        AbstractC12295c.m19540q(enumC3683gArr);
    }

    public static EnumC3683g valueOf(String str) {
        return (EnumC3683g) Enum.valueOf(EnumC3683g.class, str);
    }

    public static EnumC3683g[] values() {
        return (EnumC3683g[]) f13383p.clone();
    }
}
