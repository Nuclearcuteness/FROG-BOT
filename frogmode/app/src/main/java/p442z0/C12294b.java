package p442z0;

import android.view.KeyEvent;
import p195W6.AbstractC5444k;

/* renamed from: z0.b */
/* loaded from: classes.dex */
public final class C12294b {

    /* renamed from: a */
    public final KeyEvent f51955a;

    public final boolean equals(Object obj) {
        if (obj instanceof C12294b) {
            return AbstractC5444k.m9023c(this.f51955a, ((C12294b) obj).f51955a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f51955a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f51955a + ')';
    }
}
