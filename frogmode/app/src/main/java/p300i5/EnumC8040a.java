package p300i5;

import com.anilili.data.model.Category;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.a */
/* loaded from: classes3.dex */
public final class EnumC8040a {

    /* renamed from: o */
    public static final EnumC8040a f33825o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC8040a[] f33826p;

    /* renamed from: q */
    public static final /* synthetic */ C3208b f33827q;

    /* renamed from: m */
    public final String f33828m;

    /* renamed from: n */
    public final Category f33829n;

    static {
        EnumC8040a enumC8040a = new EnumC8040a("ANY", 0, "All", null);
        f33825o = enumC8040a;
        EnumC8040a[] enumC8040aArr = {enumC8040a, new EnumC8040a("SUB", 1, "Sub", Category.SUB), new EnumC8040a("DUB", 2, "Dub", Category.DUB)};
        f33826p = enumC8040aArr;
        f33827q = AbstractC12295c.m19540q(enumC8040aArr);
    }

    public EnumC8040a(String str, int i8, String str2, Category category) {
        this.f33828m = str2;
        this.f33829n = category;
    }

    public static EnumC8040a valueOf(String str) {
        return (EnumC8040a) Enum.valueOf(EnumC8040a.class, str);
    }

    public static EnumC8040a[] values() {
        return (EnumC8040a[]) f33826p.clone();
    }
}
