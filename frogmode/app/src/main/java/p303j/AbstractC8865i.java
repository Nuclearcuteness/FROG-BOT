package p303j;

import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import p384s.C10821a;
import p384s.C10826f;

/* renamed from: j.i */
/* loaded from: classes3.dex */
public abstract class AbstractC8865i {

    /* renamed from: m */
    public static final int f37070m;

    /* renamed from: n */
    public static final C10826f f37071n;

    /* renamed from: o */
    public static final Object f37072o;

    static {
        new ArrayDeque();
        f37070m = -100;
        f37071n = new C10826f(0);
        f37072o = new Object();
    }

    /* renamed from: b */
    public static void m14701b(LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u) {
        synchronized (f37072o) {
            try {
                C10826f c10826f = f37071n;
                c10826f.getClass();
                C10821a c10821a = new C10821a(c10826f);
                while (c10821a.hasNext()) {
                    AbstractC8865i abstractC8865i = (AbstractC8865i) ((WeakReference) c10821a.next()).get();
                    if (abstractC8865i == layoutInflaterFactory2C8877u || abstractC8865i == null) {
                        c10821a.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public abstract void mo14702a();

    /* renamed from: c */
    public abstract boolean mo14703c(int i8);
}
