package p279g2;

import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: g2.l0 */
/* loaded from: classes3.dex */
public final class C7447l0 {

    /* renamed from: d */
    public static final AtomicInteger f30668d = new AtomicInteger(5);

    /* renamed from: a */
    public final ArrayDeque f30669a = new ArrayDeque();

    /* renamed from: b */
    public HandlerThread f30670b;

    /* renamed from: c */
    public int f30671c;

    /* renamed from: a */
    public final void m12943a() {
        ArrayDeque arrayDeque = this.f30669a;
        if (!arrayDeque.isEmpty() && this.f30671c - arrayDeque.size() < f30668d.get()) {
            C7445k0 c7445k0 = (C7445k0) arrayDeque.removeFirst();
            c7445k0.f30664c.m9243c(1, c7445k0.f30663b).m9239b();
        }
    }
}
