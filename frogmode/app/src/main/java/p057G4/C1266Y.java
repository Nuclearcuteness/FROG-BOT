package p057G4;

import java.io.Closeable;
import java.net.ServerSocket;
import p015B6.C0367e;
import p174U3.AbstractC4759u;

/* renamed from: G4.Y */
/* loaded from: classes3.dex */
public final class C1266Y implements Closeable, AutoCloseable {

    /* renamed from: m */
    public final String f4372m;

    /* renamed from: n */
    public final C0367e f4373n;

    /* renamed from: o */
    public final ServerSocket f4374o = new ServerSocket();

    public C1266Y(String str, C0367e c0367e) {
        this.f4372m = str;
        this.f4373n = c0367e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f4374o.close();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
    }
}
