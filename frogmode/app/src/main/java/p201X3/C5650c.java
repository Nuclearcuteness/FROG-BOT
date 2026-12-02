package p201X3;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import p166T3.C4491G;
import p166T3.C4521v;

/* renamed from: X3.c */
/* loaded from: classes.dex */
public final class C5650c {

    /* renamed from: d */
    public static final String f22557d = C4521v.m7576g("SystemJobInfoConverter");

    /* renamed from: a */
    public final ComponentName f22558a;

    /* renamed from: b */
    public final C4491G f22559b;

    /* renamed from: c */
    public final boolean f22560c;

    public C5650c(Context context, C4491G c4491g, boolean z8) {
        this.f22559b = c4491g;
        this.f22558a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f22560c = z8;
    }
}
