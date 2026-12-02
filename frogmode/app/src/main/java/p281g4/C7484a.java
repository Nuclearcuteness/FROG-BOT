package p281g4;

import android.content.Context;
import com.anilili.MiruroApp;
import p247c4.AbstractC6513v;

/* renamed from: g4.a */
/* loaded from: classes.dex */
public final class C7484a {

    /* renamed from: a */
    public static final C7484a f30877a = new C7484a();

    /* renamed from: b */
    public static C7494k f30878b;

    /* renamed from: a */
    public static final C7494k m13007a(Context context) {
        C7494k c7494k = f30878b;
        if (c7494k != null) {
            return c7494k;
        }
        synchronized (f30877a) {
            try {
                C7494k c7494k2 = f30878b;
                if (c7494k2 != null) {
                    return c7494k2;
                }
                Object applicationContext = context.getApplicationContext();
                InterfaceC7488e interfaceC7488e = applicationContext instanceof InterfaceC7488e ? (InterfaceC7488e) applicationContext : null;
                C7494k m11539b = interfaceC7488e != null ? ((MiruroApp) interfaceC7488e).m11539b() : AbstractC6513v.m11430y(context);
                f30878b = m11539b;
                return m11539b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
