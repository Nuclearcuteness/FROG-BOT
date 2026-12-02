package p339m6;

import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* renamed from: m6.s */
/* loaded from: classes3.dex */
public abstract class AbstractC10194s extends AbstractC10183h {

    /* renamed from: v */
    public static final AbstractC6569A f43553v;

    /* renamed from: w */
    public static final C10166F f43554w = new C10166F(AbstractC10194s.class);

    /* renamed from: t */
    public volatile Set f43555t;

    /* renamed from: u */
    public volatile int f43556u;

    static {
        Throwable th;
        AbstractC6569A c10193r;
        try {
            c10193r = new C10192q(AtomicReferenceFieldUpdater.newUpdater(AbstractC10194s.class, Set.class, "t"), AtomicIntegerFieldUpdater.newUpdater(AbstractC10194s.class, "u"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            c10193r = new C10193r();
        }
        f43553v = c10193r;
        if (th != null) {
            f43554w.m16270a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
