package p109M4;

import java.util.concurrent.atomic.AtomicLong;
import p042E7.C0937j;
import p449z7.AbstractC12500u;
import p449z7.InterfaceC12499t;

/* renamed from: M4.W */
/* loaded from: classes.dex */
public final class C3026W implements InterfaceC12499t {

    /* renamed from: m */
    public static final C3026W f10909m = new C3026W();

    /* renamed from: n */
    public static final AtomicLong f10910n = new AtomicLong(0);

    @Override // p449z7.InterfaceC12499t
    /* renamed from: b */
    public final AbstractC12500u mo927b(C0937j c0937j) {
        return new C3028Y(f10910n.incrementAndGet());
    }
}
