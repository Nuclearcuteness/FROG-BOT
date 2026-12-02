package p325l1;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* renamed from: l1.i */
/* loaded from: classes3.dex */
public final class C9561i {

    /* renamed from: a */
    public final ColorStateList f40290a;

    /* renamed from: b */
    public final Configuration f40291b;

    /* renamed from: c */
    public final int f40292c;

    public C9561i(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f40290a = colorStateList;
        this.f40291b = configuration;
        this.f40292c = theme == null ? 0 : theme.hashCode();
    }
}
