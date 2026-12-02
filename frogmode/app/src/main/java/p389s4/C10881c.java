package p389s4;

import android.content.Context;
import android.util.DisplayMetrics;
import p195W6.AbstractC5444k;
import p281g4.C7491h;

/* renamed from: s4.c */
/* loaded from: classes3.dex */
public final class C10881c implements InterfaceC10887i {

    /* renamed from: m */
    public final Context f46283m;

    public C10881c(Context context) {
        this.f46283m = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10881c) {
            return AbstractC5444k.m9023c(this.f46283m, ((C10881c) obj).f46283m);
        }
        return false;
    }

    public final int hashCode() {
        return this.f46283m.hashCode();
    }

    @Override // p389s4.InterfaceC10887i
    /* renamed from: i */
    public final Object mo8661i(C7491h c7491h) {
        DisplayMetrics displayMetrics = this.f46283m.getResources().getDisplayMetrics();
        C10879a c10879a = new C10879a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new C10886h(c10879a, c10879a);
    }
}
