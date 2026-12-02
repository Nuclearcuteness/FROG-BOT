package p100L4;

import java.util.ArrayList;
import java.util.List;
import p002A1.C0027a;
import p050F6.AbstractC1147p;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.p */
/* loaded from: classes.dex */
public final class EnumC2926p {

    /* renamed from: p */
    public static final C0027a f10567p;

    /* renamed from: q */
    public static final EnumC2926p f10568q;

    /* renamed from: r */
    public static final EnumC2926p f10569r;

    /* renamed from: s */
    public static final EnumC2926p f10570s;

    /* renamed from: t */
    public static final /* synthetic */ EnumC2926p[] f10571t;

    /* renamed from: u */
    public static final /* synthetic */ C3208b f10572u;

    /* renamed from: m */
    public final String f10573m;

    /* renamed from: n */
    public final String f10574n;

    /* renamed from: o */
    public final Integer f10575o;

    static {
        EnumC2926p enumC2926p = new EnumC2926p(0, null, "AUTO", "auto", "Auto");
        f10568q = enumC2926p;
        EnumC2926p enumC2926p2 = new EnumC2926p(1, null, "HIGHEST", "highest", "Highest");
        f10569r = enumC2926p2;
        EnumC2926p enumC2926p3 = new EnumC2926p(2, 1080, "P1080", "1080", "1080p");
        EnumC2926p enumC2926p4 = new EnumC2926p(3, 720, "P720", "720", "720p");
        EnumC2926p enumC2926p5 = new EnumC2926p(4, 480, "P480", "480", "480p");
        EnumC2926p enumC2926p6 = new EnumC2926p(5, 360, "P360", "360", "360p · Data Saver");
        f10570s = enumC2926p6;
        EnumC2926p[] enumC2926pArr = {enumC2926p, enumC2926p2, enumC2926p3, enumC2926p4, enumC2926p5, enumC2926p6};
        f10571t = enumC2926pArr;
        f10572u = AbstractC12295c.m19540q(enumC2926pArr);
        f10567p = new C0027a(22);
    }

    public EnumC2926p(int i8, Integer num, String str, String str2, String str3) {
        this.f10573m = str2;
        this.f10574n = str3;
        this.f10575o = num;
    }

    /* renamed from: a */
    public static C3208b m5217a() {
        return f10572u;
    }

    public static EnumC2926p valueOf(String str) {
        return (EnumC2926p) Enum.valueOf(EnumC2926p.class, str);
    }

    public static EnumC2926p[] values() {
        return (EnumC2926p[]) f10571t.clone();
    }

    /* renamed from: b */
    public final Integer m5218b(List list) {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return null;
        }
        if (ordinal == 1) {
            return (Integer) AbstractC1147p.m2309U0(list);
        }
        Integer num = this.f10575o;
        if (num == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int intValue = num.intValue();
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((Number) obj).intValue() <= intValue) {
                arrayList.add(obj);
            }
        }
        Integer num2 = (Integer) AbstractC1147p.m2309U0(arrayList);
        return num2 == null ? (Integer) AbstractC1147p.m2313Y0(list2) : num2;
    }
}
