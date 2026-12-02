package p293h7;

/* renamed from: h7.J0 */
/* loaded from: classes.dex */
public abstract class AbstractC7644J0 {

    /* renamed from: a */
    public static final ThreadLocal f31461a = new ThreadLocal();

    /* renamed from: a */
    public static AbstractC7670a0 m13255a() {
        ThreadLocal threadLocal = f31461a;
        AbstractC7670a0 abstractC7670a0 = (AbstractC7670a0) threadLocal.get();
        if (abstractC7670a0 != null) {
            return abstractC7670a0;
        }
        C7681g c7681g = new C7681g(Thread.currentThread());
        threadLocal.set(c7681g);
        return c7681g;
    }
}
