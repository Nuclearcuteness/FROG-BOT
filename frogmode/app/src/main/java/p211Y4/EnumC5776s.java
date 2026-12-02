package p211Y4;

import com.anilili.data.model.AppNotification;
import p041E6.C0907f;
import p119N6.C3208b;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Y4.s */
/* loaded from: classes3.dex */
public final class EnumC5776s {

    /* renamed from: n */
    public static final EnumC5776s f22881n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC5776s[] f22882o;

    /* renamed from: p */
    public static final /* synthetic */ C3208b f22883p;

    /* renamed from: m */
    public final String f22884m;

    static {
        EnumC5776s enumC5776s = new EnumC5776s("ALL", 0, "All");
        f22881n = enumC5776s;
        EnumC5776s[] enumC5776sArr = {enumC5776s, new EnumC5776s("AIRING", 1, "Airing"), new EnumC5776s("SOCIAL", 2, "Social"), new EnumC5776s("MEDIA", 3, "Media")};
        f22882o = enumC5776sArr;
        f22883p = AbstractC12295c.m19540q(enumC5776sArr);
    }

    public EnumC5776s(String str, int i8, String str2) {
        this.f22884m = str2;
    }

    public static EnumC5776s valueOf(String str) {
        return (EnumC5776s) Enum.valueOf(EnumC5776s.class, str);
    }

    public static EnumC5776s[] values() {
        return (EnumC5776s[]) f22882o.clone();
    }

    /* renamed from: a */
    public final boolean m9559a(AppNotification appNotification) {
        AbstractC5444k.m9028h(appNotification, "item");
        int ordinal = ordinal();
        if (ordinal == 0) {
            return true;
        }
        if (ordinal == 1) {
            return appNotification.getKind() == AppNotification.Kind.AIRING;
        }
        if (ordinal == 2) {
            return appNotification.getKind() == AppNotification.Kind.SOCIAL;
        }
        if (ordinal == 3) {
            return appNotification.getKind() == AppNotification.Kind.MEDIA;
        }
        throw new C0907f();
    }
}
