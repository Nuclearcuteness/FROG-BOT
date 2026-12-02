package p301i6;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p129P.AbstractC3487a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i6.b0 */
/* loaded from: classes3.dex */
public final class EnumC8330b0 implements Iterator {

    /* renamed from: m */
    public static final EnumC8330b0 f35931m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC8330b0[] f35932n;

    static {
        EnumC8330b0 enumC8330b0 = new EnumC8330b0("INSTANCE", 0);
        f35931m = enumC8330b0;
        f35932n = new EnumC8330b0[]{enumC8330b0};
    }

    public static EnumC8330b0 valueOf(String str) {
        return (EnumC8330b0) Enum.valueOf(EnumC8330b0.class, str);
    }

    public static EnumC8330b0[] values() {
        return (EnumC8330b0[]) f35932n.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractC3487a.m6358y("no calls to next() since the last call to remove()", false);
    }
}
