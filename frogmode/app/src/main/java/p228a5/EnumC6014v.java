package p228a5;

import p359p0.AbstractC10513V;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a5.v */
/* loaded from: classes3.dex */
public final class EnumC6014v {

    /* renamed from: o */
    public static final EnumC6014v f23913o;

    /* renamed from: p */
    public static final EnumC6014v f23914p;

    /* renamed from: q */
    public static final EnumC6014v f23915q;

    /* renamed from: r */
    public static final EnumC6014v f23916r;

    /* renamed from: s */
    public static final EnumC6014v f23917s;

    /* renamed from: t */
    public static final /* synthetic */ EnumC6014v[] f23918t;

    /* renamed from: m */
    public final String f23919m;

    /* renamed from: n */
    public final long f23920n;

    static {
        EnumC6014v enumC6014v = new EnumC6014v(0, AbstractC10513V.m16895e(4281960421L), "WATCHING", "Watching");
        f23913o = enumC6014v;
        EnumC6014v enumC6014v2 = new EnumC6014v(1, AbstractC10513V.m16895e(4292434214L), "COMPLETED", "Completed");
        f23914p = enumC6014v2;
        EnumC6014v enumC6014v3 = new EnumC6014v(2, AbstractC10513V.m16895e(4279869040L), "PLANNING", "Planned");
        f23915q = enumC6014v3;
        EnumC6014v enumC6014v4 = new EnumC6014v(3, AbstractC10513V.m16895e(4291396864L), "PAUSED", "Paused");
        f23916r = enumC6014v4;
        EnumC6014v enumC6014v5 = new EnumC6014v(4, AbstractC10513V.m16895e(4292170113L), "DROPPED", "Dropped");
        f23917s = enumC6014v5;
        EnumC6014v[] enumC6014vArr = {enumC6014v, enumC6014v2, enumC6014v3, enumC6014v4, enumC6014v5};
        f23918t = enumC6014vArr;
        AbstractC12295c.m19540q(enumC6014vArr);
    }

    public EnumC6014v(int i8, long j8, String str, String str2) {
        this.f23919m = str2;
        this.f23920n = j8;
    }

    public static EnumC6014v valueOf(String str) {
        return (EnumC6014v) Enum.valueOf(EnumC6014v.class, str);
    }

    public static EnumC6014v[] values() {
        return (EnumC6014v[]) f23918t.clone();
    }
}
