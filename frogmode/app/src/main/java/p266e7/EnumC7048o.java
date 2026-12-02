package p266e7;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: e7.o */
/* loaded from: classes.dex */
public final class EnumC7048o implements InterfaceC7037d {

    /* renamed from: n */
    public static final EnumC7048o f28389n;

    /* renamed from: o */
    public static final EnumC7048o f28390o;

    /* renamed from: p */
    public static final EnumC7048o f28391p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC7048o[] f28392q;

    /* renamed from: m */
    public final int f28393m;

    static {
        EnumC7048o enumC7048o = new EnumC7048o(0, 2, "IGNORE_CASE");
        f28389n = enumC7048o;
        EnumC7048o enumC7048o2 = new EnumC7048o(1, 8, "MULTILINE");
        f28390o = enumC7048o2;
        EnumC7048o enumC7048o3 = new EnumC7048o(2, 16, "LITERAL");
        EnumC7048o enumC7048o4 = new EnumC7048o(3, 1, "UNIX_LINES");
        EnumC7048o enumC7048o5 = new EnumC7048o(4, 4, "COMMENTS");
        EnumC7048o enumC7048o6 = new EnumC7048o(5, 32, "DOT_MATCHES_ALL");
        f28391p = enumC7048o6;
        EnumC7048o[] enumC7048oArr = {enumC7048o, enumC7048o2, enumC7048o3, enumC7048o4, enumC7048o5, enumC7048o6, new EnumC7048o(6, 128, "CANON_EQ")};
        f28392q = enumC7048oArr;
        AbstractC12295c.m19540q(enumC7048oArr);
    }

    public EnumC7048o(int i8, int i9, String str) {
        this.f28393m = i9;
    }

    public static EnumC7048o valueOf(String str) {
        return (EnumC7048o) Enum.valueOf(EnumC7048o.class, str);
    }

    public static EnumC7048o[] values() {
        return (EnumC7048o[]) f28392q.clone();
    }
}
