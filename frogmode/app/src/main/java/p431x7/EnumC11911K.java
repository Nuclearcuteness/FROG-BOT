package p431x7;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: x7.K */
/* loaded from: classes.dex */
public final class EnumC11911K {

    /* renamed from: o */
    public static final EnumC11911K f50347o;

    /* renamed from: p */
    public static final EnumC11911K f50348p;

    /* renamed from: q */
    public static final EnumC11911K f50349q;

    /* renamed from: r */
    public static final EnumC11911K f50350r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC11911K[] f50351s;

    /* renamed from: t */
    public static final /* synthetic */ C3208b f50352t;

    /* renamed from: m */
    public final char f50353m;

    /* renamed from: n */
    public final char f50354n;

    static {
        EnumC11911K enumC11911K = new EnumC11911K("OBJ", 0, '{', '}');
        f50347o = enumC11911K;
        EnumC11911K enumC11911K2 = new EnumC11911K("LIST", 1, '[', ']');
        f50348p = enumC11911K2;
        EnumC11911K enumC11911K3 = new EnumC11911K("MAP", 2, '{', '}');
        f50349q = enumC11911K3;
        EnumC11911K enumC11911K4 = new EnumC11911K("POLY_OBJ", 3, '[', ']');
        f50350r = enumC11911K4;
        EnumC11911K[] enumC11911KArr = {enumC11911K, enumC11911K2, enumC11911K3, enumC11911K4};
        f50351s = enumC11911KArr;
        f50352t = AbstractC12295c.m19540q(enumC11911KArr);
    }

    public EnumC11911K(String str, int i8, char c6, char c8) {
        this.f50353m = c6;
        this.f50354n = c8;
    }

    public static EnumC11911K valueOf(String str) {
        return (EnumC11911K) Enum.valueOf(EnumC11911K.class, str);
    }

    public static EnumC11911K[] values() {
        return (EnumC11911K[]) f50351s.clone();
    }
}
