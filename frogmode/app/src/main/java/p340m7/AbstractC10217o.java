package p340m7;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import p259d7.AbstractC6904o;
import p302i7.AbstractC8384f;
import p302i7.C8379a;
import p302i7.C8383e;

/* renamed from: m7.o */
/* loaded from: classes.dex */
public abstract class AbstractC10217o {

    /* renamed from: a */
    public static final C8383e f43607a;

    static {
        String str;
        int i8 = AbstractC10226x.f43615a;
        Object obj = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        try {
            Iterator it = AbstractC6904o.m12199B0(AbstractC6904o.m12202o0(Arrays.asList(new C8379a()).iterator())).iterator();
            if (it.hasNext()) {
                obj = it.next();
                if (it.hasNext()) {
                    ((C8379a) obj).getClass();
                    do {
                        ((C8379a) it.next()).getClass();
                    } while (it.hasNext());
                }
            }
            if (((C8379a) obj) == null) {
                throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == null) {
                throw new IllegalStateException("The main looper is not available");
            }
            f43607a = new C8383e(AbstractC8384f.m14013b(mainLooper));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
