package p032D5;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: D5.a */
/* loaded from: classes3.dex */
public final class C0638a {

    /* renamed from: c */
    public static final ReentrantLock f2259c = new ReentrantLock();

    /* renamed from: d */
    public static C0638a f2260d;

    /* renamed from: a */
    public final ReentrantLock f2261a = new ReentrantLock();

    /* renamed from: b */
    public final SharedPreferences f2262b;

    public C0638a(Context context) {
        this.f2262b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* renamed from: a */
    public final String m1495a(String str) {
        ReentrantLock reentrantLock = this.f2261a;
        reentrantLock.lock();
        try {
            return this.f2262b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
