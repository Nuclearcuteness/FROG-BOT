package p166T3;

import android.os.Build;
import java.util.concurrent.ExecutorService;
import p009B0.C0307x;
import p129P.AbstractC3487a;
import p293h7.AbstractC7655P;
import p357o7.C10363e;

/* renamed from: T3.a */
/* loaded from: classes.dex */
public final class C4500a {

    /* renamed from: a */
    public final ExecutorService f17418a = AbstractC3487a.m6346n(false);

    /* renamed from: b */
    public final C10363e f17419b = AbstractC7655P.f31475a;

    /* renamed from: c */
    public final ExecutorService f17420c = AbstractC3487a.m6346n(true);

    /* renamed from: d */
    public final C4491G f17421d = new C4491G();

    /* renamed from: e */
    public final C4491G f17422e = C4491G.f17385a;

    /* renamed from: f */
    public final C4491G f17423f = C4491G.f17386b;

    /* renamed from: g */
    public final C0307x f17424g = new C0307x(8);

    /* renamed from: h */
    public final int f17425h = 4;

    /* renamed from: i */
    public final int f17426i = Integer.MAX_VALUE;

    /* renamed from: j */
    public final int f17427j;

    /* renamed from: k */
    public final int f17428k;

    /* renamed from: l */
    public final boolean f17429l;

    /* renamed from: m */
    public final C4491G f17430m;

    public C4500a(C4491G c4491g) {
        this.f17428k = Build.VERSION.SDK_INT == 23 ? 10 : 20;
        this.f17427j = 8;
        this.f17429l = true;
        this.f17430m = new C4491G();
    }
}
