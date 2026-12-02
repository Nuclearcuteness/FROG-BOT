package p108M3;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.frogmode.skeleton.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p041E6.C0899A;
import p213Y6.AbstractC5779a;

/* renamed from: M3.a */
/* loaded from: classes.dex */
public final class C3000a {

    /* renamed from: d */
    public static volatile C3000a f10829d;

    /* renamed from: e */
    public static final Object f10830e = new Object();

    /* renamed from: c */
    public final Context f10833c;

    /* renamed from: b */
    public final HashSet f10832b = new HashSet();

    /* renamed from: a */
    public final HashMap f10831a = new HashMap();

    public C3000a(Context context) {
        this.f10833c = context.getApplicationContext();
    }

    /* renamed from: c */
    public static C3000a m5292c(Context context) {
        if (f10829d == null) {
            synchronized (f10830e) {
                try {
                    if (f10829d == null) {
                        f10829d = new C3000a(context);
                    }
                } finally {
                }
            }
        }
        return f10829d;
    }

    /* renamed from: a */
    public final void m5293a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f10833c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f10832b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC3001b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    m5294b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e3) {
                throw new C0899A(e3);
            }
        }
    }

    /* renamed from: b */
    public final Object m5294b(Class cls, HashSet hashSet) {
        Object obj;
        if (AbstractC5779a.m9563D()) {
            try {
                Trace.beginSection(AbstractC5779a.m9581Y(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap hashMap = this.f10831a;
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC3001b interfaceC3001b = (InterfaceC3001b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> mo5295a = interfaceC3001b.mo5295a();
                if (!mo5295a.isEmpty()) {
                    for (Class cls2 : mo5295a) {
                        if (!hashMap.containsKey(cls2)) {
                            m5294b(cls2, hashSet);
                        }
                    }
                }
                obj = interfaceC3001b.mo5296b(this.f10833c);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th2) {
                throw new C0899A(th2);
            }
        }
        Trace.endSection();
        return obj;
    }
}
