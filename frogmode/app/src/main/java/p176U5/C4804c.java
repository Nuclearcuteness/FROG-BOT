package p176U5;

import android.content.Context;

/* renamed from: U5.c */
/* loaded from: classes3.dex */
public final class C4804c {

    /* renamed from: b */
    public static final C4804c f19060b;

    /* renamed from: a */
    public C4803b f19061a;

    static {
        C4804c c4804c = new C4804c();
        c4804c.f19061a = null;
        f19060b = c4804c;
    }

    /* renamed from: a */
    public static C4803b m7959a(Context context) {
        C4803b c4803b;
        C4804c c4804c = f19060b;
        synchronized (c4804c) {
            try {
                if (c4804c.f19061a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    c4804c.f19061a = new C4803b(context);
                }
                c4803b = c4804c.f19061a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4803b;
    }
}
