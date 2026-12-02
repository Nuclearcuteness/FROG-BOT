package p125O4;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6223p;
import com.anilili.MainActivity;
import java.util.LinkedHashMap;
import p003A2.C0061c;
import p071I1.C1670H;
import p117N4.C3173d;
import p195W6.AbstractC5444k;
import p251d.C6801k;
import p276g.C7332c;
import p276g.C7334e;
import p276g.C7336g;
import p333m0.AbstractC10102f;
import p423w7.C11862s;

/* renamed from: O4.o1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3425o1 {

    /* renamed from: a */
    public static final C11862s f12384a = AbstractC10102f.m16041H(new C3173d(15));

    /* renamed from: b */
    public static C7336g f12385b;

    /* renamed from: c */
    public static Context f12386c;

    /* renamed from: a */
    public static boolean m6108a(Intent intent, C3440r1 c3440r1) {
        AbstractC5444k.m9028h(c3440r1, "session");
        C7336g c7336g = f12385b;
        if (c7336g == null) {
            return false;
        }
        m6109b().edit().putString("session", f12384a.m19039c(C3440r1.Companion.serializer(), c3440r1)).apply();
        try {
            c7336g.m12666t0(intent);
            return true;
        } catch (Exception e3) {
            m6109b().edit().remove("session").apply();
            throw e3;
        }
    }

    /* renamed from: b */
    public static SharedPreferences m6109b() {
        Context context = f12386c;
        if (context != null) {
            return context.getSharedPreferences("external_playback", 0);
        }
        AbstractC5444k.m9032l("appContext");
        throw null;
    }

    /* renamed from: c */
    public static void m6110c(MainActivity mainActivity) {
        f12386c = mainActivity.getApplicationContext();
        C1670H c1670h = new C1670H(3);
        C0061c c0061c = new C0061c(15);
        C6801k c6801k = mainActivity.f27276u;
        AbstractC5444k.m9028h(c6801k, "registry");
        String str = "activity_rq#" + mainActivity.f27275t.getAndIncrement();
        AbstractC5444k.m9028h(str, "key");
        C6232y c6232y = mainActivity.f37197m;
        if (c6232y.f24891d.compareTo(EnumC6223p.f24879p) >= 0) {
            throw new IllegalStateException(("LifecycleOwner " + mainActivity + " is attempting to register while current state is " + c6232y.f24891d + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        c6801k.m12127d(str);
        LinkedHashMap linkedHashMap = c6801k.f27255c;
        C7334e c7334e = (C7334e) linkedHashMap.get(str);
        if (c7334e == null) {
            c7334e = new C7334e(c6232y);
        }
        C7334e c7334e2 = c7334e;
        C7332c c7332c = new C7332c(c6801k, str, c0061c, c1670h, 0);
        c7334e2.f30111a.mo5282a(c7332c);
        c7334e2.f30112b.add(c7332c);
        linkedHashMap.put(str, c7334e2);
        f12385b = new C7336g(c6801k, str, c1670h);
    }
}
