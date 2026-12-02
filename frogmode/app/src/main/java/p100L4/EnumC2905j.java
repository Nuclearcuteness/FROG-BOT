package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.j */
/* loaded from: classes.dex */
public final class EnumC2905j {

    /* renamed from: o */
    public static final C0027a f10463o;

    /* renamed from: p */
    public static final EnumC2905j f10464p;

    /* renamed from: q */
    public static final EnumC2905j f10465q;

    /* renamed from: r */
    public static final EnumC2905j f10466r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC2905j[] f10467s;

    /* renamed from: t */
    public static final /* synthetic */ C3208b f10468t;

    /* renamed from: m */
    public final String f10469m;

    /* renamed from: n */
    public final String f10470n;

    static {
        EnumC2905j enumC2905j = new EnumC2905j(0, "NONE", "none", "None");
        f10464p = enumC2905j;
        EnumC2905j enumC2905j2 = new EnumC2905j(1, "OUTLINE", "outline", "Outline");
        f10465q = enumC2905j2;
        EnumC2905j enumC2905j3 = new EnumC2905j(2, "DROP_SHADOW", "shadow", "Shadow");
        f10466r = enumC2905j3;
        EnumC2905j[] enumC2905jArr = {enumC2905j, enumC2905j2, enumC2905j3};
        f10467s = enumC2905jArr;
        f10468t = AbstractC12295c.m19540q(enumC2905jArr);
        f10463o = new C0027a(17);
    }

    public EnumC2905j(int i8, String str, String str2, String str3) {
        this.f10469m = str2;
        this.f10470n = str3;
    }

    public static EnumC2905j valueOf(String str) {
        return (EnumC2905j) Enum.valueOf(EnumC2905j.class, str);
    }

    public static EnumC2905j[] values() {
        return (EnumC2905j[]) f10467s.clone();
    }
}
