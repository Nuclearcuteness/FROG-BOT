package p300i5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.I5 */
/* loaded from: classes3.dex */
public final class EnumC7880I5 {

    /* renamed from: o */
    public static final EnumC7880I5 f32460o;

    /* renamed from: p */
    public static final EnumC7880I5 f32461p;

    /* renamed from: q */
    public static final EnumC7880I5 f32462q;

    /* renamed from: r */
    public static final EnumC7880I5 f32463r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC7880I5[] f32464s;

    /* renamed from: m */
    public final String f32465m;

    /* renamed from: n */
    public final String f32466n;

    static {
        EnumC7880I5 enumC7880I5 = new EnumC7880I5(0, "IDLE", "Report wrong skip timing", "Tells AniSkip this episode's window is off");
        f32460o = enumC7880I5;
        EnumC7880I5 enumC7880I52 = new EnumC7880I5(1, "SENDING", "Reporting…", null);
        f32461p = enumC7880I52;
        EnumC7880I5 enumC7880I53 = new EnumC7880I5(2, "SENT", "Reported", "Thanks — AniSkip has your vote");
        f32462q = enumC7880I53;
        EnumC7880I5 enumC7880I54 = new EnumC7880I5(3, "FAILED", "Report failed", "Could not reach AniSkip. Try again");
        f32463r = enumC7880I54;
        EnumC7880I5[] enumC7880I5Arr = {enumC7880I5, enumC7880I52, enumC7880I53, enumC7880I54};
        f32464s = enumC7880I5Arr;
        AbstractC12295c.m19540q(enumC7880I5Arr);
    }

    public EnumC7880I5(int i8, String str, String str2, String str3) {
        this.f32465m = str2;
        this.f32466n = str3;
    }

    public static EnumC7880I5 valueOf(String str) {
        return (EnumC7880I5) Enum.valueOf(EnumC7880I5.class, str);
    }

    public static EnumC7880I5[] values() {
        return (EnumC7880I5[]) f32464s.clone();
    }
}
