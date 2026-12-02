package p320k5;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k5.A4 */
/* loaded from: classes3.dex */
public final class EnumC8999A4 {

    /* renamed from: n */
    public static final C9005B1 f37676n;

    /* renamed from: o */
    public static final EnumC8999A4 f37677o;

    /* renamed from: p */
    public static final EnumC8999A4 f37678p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC8999A4[] f37679q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f37680r;

    /* renamed from: m */
    public final String f37681m;

    static {
        EnumC8999A4 enumC8999A4 = new EnumC8999A4("VERTICAL", 0, "Vertical scroll");
        f37677o = enumC8999A4;
        EnumC8999A4 enumC8999A42 = new EnumC8999A4("RIGHT_TO_LEFT", 1, "Right to left");
        f37678p = enumC8999A42;
        EnumC8999A4[] enumC8999A4Arr = {enumC8999A4, enumC8999A42, new EnumC8999A4("LEFT_TO_RIGHT", 2, "Left to right")};
        f37679q = enumC8999A4Arr;
        f37680r = AbstractC12295c.m19540q(enumC8999A4Arr);
        f37676n = new C9005B1();
    }

    public EnumC8999A4(String str, int i8, String str2) {
        this.f37681m = str2;
    }

    public static EnumC8999A4 valueOf(String str) {
        return (EnumC8999A4) Enum.valueOf(EnumC8999A4.class, str);
    }

    public static EnumC8999A4[] values() {
        return (EnumC8999A4[]) f37679q.clone();
    }
}
