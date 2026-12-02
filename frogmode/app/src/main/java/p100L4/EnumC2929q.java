package p100L4;

import p101L5.C2967i;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.q */
/* loaded from: classes3.dex */
public final class EnumC2929q {

    /* renamed from: o */
    public static final C2967i f10580o;

    /* renamed from: p */
    public static final EnumC2929q f10581p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC2929q[] f10582q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f10583r;

    /* renamed from: m */
    public final String f10584m;

    /* renamed from: n */
    public final String f10585n;

    static {
        EnumC2929q enumC2929q = new EnumC2929q(0, "ONLINE", "online", "Online");
        f10581p = enumC2929q;
        EnumC2929q[] enumC2929qArr = {enumC2929q, new EnumC2929q(1, "IDLE", "idle", "Idle"), new EnumC2929q(2, "DO_NOT_DISTURB", "dnd", "Do Not Disturb")};
        f10582q = enumC2929qArr;
        f10583r = AbstractC12295c.m19540q(enumC2929qArr);
        f10580o = new C2967i(21);
    }

    public EnumC2929q(int i8, String str, String str2, String str3) {
        this.f10584m = str2;
        this.f10585n = str3;
    }

    /* renamed from: a */
    public static C3208b m5219a() {
        return f10583r;
    }

    public static EnumC2929q valueOf(String str) {
        return (EnumC2929q) Enum.valueOf(EnumC2929q.class, str);
    }

    public static EnumC2929q[] values() {
        return (EnumC2929q[]) f10582q.clone();
    }

    /* renamed from: b */
    public final String m5220b() {
        return this.f10584m;
    }
}
