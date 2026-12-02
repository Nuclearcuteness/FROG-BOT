package androidx.lifecycle;

import java.lang.reflect.Method;

/* renamed from: androidx.lifecycle.c */
/* loaded from: classes3.dex */
public final class C6207c {

    /* renamed from: a */
    public final int f24858a;

    /* renamed from: b */
    public final Method f24859b;

    public C6207c(int i8, Method method) {
        this.f24858a = i8;
        this.f24859b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6207c)) {
            return false;
        }
        C6207c c6207c = (C6207c) obj;
        return this.f24858a == c6207c.f24858a && this.f24859b.getName().equals(c6207c.f24859b.getName());
    }

    public final int hashCode() {
        return this.f24859b.getName().hashCode() + (this.f24858a * 31);
    }
}
