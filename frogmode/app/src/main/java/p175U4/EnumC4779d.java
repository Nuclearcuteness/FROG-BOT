package p175U4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: U4.d */
/* loaded from: classes3.dex */
public final class EnumC4779d {

    /* renamed from: n */
    public static final EnumC4779d f18942n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC4779d[] f18943o;

    /* renamed from: p */
    public static final /* synthetic */ C3208b f18944p;

    /* renamed from: m */
    public final String f18945m;

    static {
        EnumC4779d enumC4779d = new EnumC4779d("RECENT", 0, "Recently added");
        f18942n = enumC4779d;
        EnumC4779d[] enumC4779dArr = {enumC4779d, new EnumC4779d("TITLE", 1, "Title (A–Z)"), new EnumC4779d("LARGEST", 2, "Largest first"), new EnumC4779d("EPISODES", 3, "Most episodes")};
        f18943o = enumC4779dArr;
        f18944p = AbstractC12295c.m19540q(enumC4779dArr);
    }

    public EnumC4779d(String str, int i8, String str2) {
        this.f18945m = str2;
    }

    public static EnumC4779d valueOf(String str) {
        return (EnumC4779d) Enum.valueOf(EnumC4779d.class, str);
    }

    public static EnumC4779d[] values() {
        return (EnumC4779d[]) f18943o.clone();
    }
}
