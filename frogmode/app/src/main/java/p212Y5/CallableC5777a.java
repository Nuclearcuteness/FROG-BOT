package p212Y5;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* renamed from: Y5.a */
/* loaded from: classes3.dex */
public final class CallableC5777a implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f22885a;

    /* renamed from: b */
    public final /* synthetic */ SharedPreferences f22886b;

    /* renamed from: c */
    public final /* synthetic */ String f22887c;

    /* renamed from: d */
    public final /* synthetic */ Object f22888d;

    public /* synthetic */ CallableC5777a(SharedPreferences sharedPreferences, String str, Object obj, int i8) {
        this.f22885a = i8;
        this.f22886b = sharedPreferences;
        this.f22887c = str;
        this.f22888d = obj;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        switch (this.f22885a) {
            case 0:
                return Boolean.valueOf(this.f22886b.getBoolean(this.f22887c, ((Boolean) this.f22888d).booleanValue()));
            case 1:
                return Integer.valueOf(this.f22886b.getInt(this.f22887c, ((Integer) this.f22888d).intValue()));
            case 2:
                return Long.valueOf(this.f22886b.getLong(this.f22887c, ((Long) this.f22888d).longValue()));
            default:
                return this.f22886b.getString(this.f22887c, (String) this.f22888d);
        }
    }
}
