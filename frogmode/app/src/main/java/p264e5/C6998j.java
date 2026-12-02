package p264e5;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import p195W6.AbstractC5444k;
import p414v7.C11588d;
import p423w7.C11862s;

/* renamed from: e5.j */
/* loaded from: classes3.dex */
public final class C6998j {

    /* renamed from: a */
    public final SharedPreferences f28183a;

    public C6998j(Context context, boolean z8) {
        AbstractC5444k.m9028h(context, "context");
        this.f28183a = context.getSharedPreferences(z8 ? "frog_discovery_manga" : "frog_discovery_anime", 0);
    }

    /* renamed from: a */
    public final void m12284a(List list) {
        SharedPreferences.Editor edit = this.f28183a.edit();
        C11862s c11862s = AbstractC7000k.f28187a;
        c11862s.getClass();
        edit.putString("cartridges", c11862s.m19039c(new C11588d(C6996i.Companion.serializer(), 0), list)).apply();
    }
}
