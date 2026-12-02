package p279g2;

import android.content.Context;
import java.util.HashMap;
import p003A2.C0097u;
import p029D2.C0580u;
import p037E2.C0725g;
import p072I2.C1741m;
import p181V1.AbstractC4881d;
import p292h6.InterfaceC7622h;
import p301i6.C8354n0;

/* renamed from: g2.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7430d implements InterfaceC7622h {

    /* renamed from: m */
    public final /* synthetic */ int f30559m;

    /* renamed from: n */
    public final /* synthetic */ Context f30560n;

    public /* synthetic */ C7430d(Context context, int i8) {
        this.f30559m = i8;
        this.f30560n = context;
    }

    @Override // p292h6.InterfaceC7622h
    public final Object get() {
        C0725g c0725g;
        switch (this.f30559m) {
            case 0:
                return AbstractC4881d.m8115u(this.f30560n);
            case 1:
                Context context = this.f30560n;
                C8354n0 c8354n0 = C0725g.f2526p;
                synchronized (C0725g.class) {
                    try {
                        if (C0725g.f2532v == null) {
                            Context applicationContext = context == null ? null : context.getApplicationContext();
                            HashMap hashMap = new HashMap(8);
                            hashMap.put(0, 1000000L);
                            hashMap.put(2, -9223372036854775807L);
                            hashMap.put(3, -9223372036854775807L);
                            hashMap.put(4, -9223372036854775807L);
                            hashMap.put(5, -9223372036854775807L);
                            hashMap.put(10, -9223372036854775807L);
                            hashMap.put(9, -9223372036854775807L);
                            hashMap.put(7, -9223372036854775807L);
                            C0725g.f2532v = new C0725g(applicationContext, hashMap);
                        }
                        c0725g = C0725g.f2532v;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return c0725g;
            case 2:
                return new C0097u(this.f30560n, new C1741m());
            default:
                return new C0580u(this.f30560n);
        }
    }
}
