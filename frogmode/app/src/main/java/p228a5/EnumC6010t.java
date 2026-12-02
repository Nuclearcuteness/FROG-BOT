package p228a5;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a5.t */
/* loaded from: classes3.dex */
public final class EnumC6010t {

    /* renamed from: n */
    public static final EnumC6010t f23887n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC6010t[] f23888o;

    /* renamed from: p */
    public static final /* synthetic */ C3208b f23889p;

    /* renamed from: m */
    public final String f23890m;

    static {
        EnumC6010t enumC6010t = new EnumC6010t("LAST_MODIFIED", 0, "Last modified");
        f23887n = enumC6010t;
        EnumC6010t[] enumC6010tArr = {enumC6010t, new EnumC6010t("TITLE", 1, "Title (A–Z)"), new EnumC6010t("SCORE", 2, "Highest score"), new EnumC6010t("PROGRESS", 3, "Most progress"), new EnumC6010t("DEFAULT", 4, "Default")};
        f23888o = enumC6010tArr;
        f23889p = AbstractC12295c.m19540q(enumC6010tArr);
    }

    public EnumC6010t(String str, int i8, String str2) {
        this.f23890m = str2;
    }

    /* renamed from: a */
    public static C3208b m9884a() {
        return f23889p;
    }

    public static EnumC6010t valueOf(String str) {
        return (EnumC6010t) Enum.valueOf(EnumC6010t.class, str);
    }

    public static EnumC6010t[] values() {
        return (EnumC6010t[]) f23888o.clone();
    }
}
