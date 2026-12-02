package p320k5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k5.x0 */
/* loaded from: classes3.dex */
public final class EnumC9447x0 {

    /* renamed from: m */
    public static final EnumC9447x0 f39899m;

    /* renamed from: n */
    public static final EnumC9447x0 f39900n;

    /* renamed from: o */
    public static final EnumC9447x0 f39901o;

    /* renamed from: p */
    public static final EnumC9447x0 f39902p;

    /* renamed from: q */
    public static final EnumC9447x0 f39903q;

    /* renamed from: r */
    public static final EnumC9447x0 f39904r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC9447x0[] f39905s;

    static {
        EnumC9447x0 enumC9447x0 = new EnumC9447x0("IDLE", 0);
        f39899m = enumC9447x0;
        EnumC9447x0 enumC9447x02 = new EnumC9447x0("DOWNLOADING", 1);
        f39900n = enumC9447x02;
        EnumC9447x0 enumC9447x03 = new EnumC9447x0("PERMISSION_REQUIRED", 2);
        f39901o = enumC9447x03;
        EnumC9447x0 enumC9447x04 = new EnumC9447x0("READY", 3);
        f39902p = enumC9447x04;
        EnumC9447x0 enumC9447x05 = new EnumC9447x0("OPENING_INSTALLER", 4);
        f39903q = enumC9447x05;
        EnumC9447x0 enumC9447x06 = new EnumC9447x0("FAILED", 5);
        f39904r = enumC9447x06;
        EnumC9447x0[] enumC9447x0Arr = {enumC9447x0, enumC9447x02, enumC9447x03, enumC9447x04, enumC9447x05, enumC9447x06};
        f39905s = enumC9447x0Arr;
        AbstractC12295c.m19540q(enumC9447x0Arr);
    }

    public static EnumC9447x0 valueOf(String str) {
        return (EnumC9447x0) Enum.valueOf(EnumC9447x0.class, str);
    }

    public static EnumC9447x0[] values() {
        return (EnumC9447x0[]) f39905s.clone();
    }
}
